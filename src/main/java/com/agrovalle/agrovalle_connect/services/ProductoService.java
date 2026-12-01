package com.agrovalle.agrovalle_connect.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.agrovalle.agrovalle_connect.dtos.ProductoDTO;
import com.agrovalle.agrovalle_connect.dtos.ProductoRequestDTO;
import com.agrovalle.agrovalle_connect.dtos.ProductoResponseDTO;
import com.agrovalle.agrovalle_connect.events.ProductoPublicadoEvent;
import com.agrovalle.agrovalle_connect.exceptions.FechaCosechaInvalidaException;
import com.agrovalle.agrovalle_connect.exceptions.MunicipioNoValidoException;
import com.agrovalle.agrovalle_connect.exceptions.OfertaNoDisponibleException;
import com.agrovalle.agrovalle_connect.exceptions.PropietarioNoEncontradoException;
import com.agrovalle.agrovalle_connect.models.Agricultor;
import com.agrovalle.agrovalle_connect.models.Producto;
import com.agrovalle.agrovalle_connect.repositories.AgricultorRepository;
import com.agrovalle.agrovalle_connect.repositories.ProductoRepository;

/**
 * Lógica de negocio para publicación y consulta de productos agrícolas (HU-02,
 * HU-04).
 */
@Service
public class ProductoService {

    /** Estado por defecto de un producto recién publicado. */
    private static final String ESTADO_ACTIVO = "ACTIVO";

    /** Municipios del Valle del Cauca soportados por la plataforma. */
    private static final Set<String> MUNICIPIOS_VALIDOS = Set.of("Dagua", "Palmira", "Buga", "Tulua", "Caicedonia",
            "Jamundi");

    private final ProductoRepository productoRepository;
    private final AgricultorRepository agricultorRepository;
    private final org.springframework.context.ApplicationEventPublisher eventPublisher;

    /**
     * Crea el servicio con sus dependencias.
     *
     * @param productoRepository   repositorio de productos
     * @param agricultorRepository repositorio de agricultores
     * @param eventPublisher       publicador de eventos de dominio (Observer)
     */
    public ProductoService(final ProductoRepository productoRepository,
            final AgricultorRepository agricultorRepository,
            final org.springframework.context.ApplicationEventPublisher eventPublisher) {
        this.productoRepository = productoRepository;
        this.agricultorRepository = agricultorRepository;
        this.eventPublisher = eventPublisher;
    }

    /**
     * Publica una cosecha del agricultor autenticado (HU-02).
     * Valida que la fecha de cosecha no sea anterior a hoy.
     *
     * @param dto          datos del producto a publicar
     * @param agricultorId ID del agricultor obtenido del token JWT
     * @return respuesta con el ID del producto creado
     */
    @Transactional
    public ProductoResponseDTO publicar(final ProductoRequestDTO dto,
            final Long agricultorId) {
        if (dto.getFechaCosecha().isBefore(LocalDate.now())) {
            throw new FechaCosechaInvalidaException(
                    "La fecha de cosecha no puede ser anterior a hoy");
        }
        Agricultor agricultor = agricultorRepository.findById(agricultorId)
                .orElseThrow(() -> new IllegalStateException("Agricultor no encontrado con ID: " + agricultorId));

        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setCategoria(dto.getCategoria());
        producto.setMunicipio(agricultor.getUbicacionValle());
        producto.setCantidad(dto.getCantidad());
        producto.setPrecioUnitario(dto.getPrecioUnitario());
        producto.setFechaCosecha(dto.getFechaCosecha());
        producto.setEstado(ESTADO_ACTIVO);
        producto.setAgricultor(agricultor);

        Producto guardado = productoRepository.save(producto);
        // Emitir evento de producto publicado
        // Disparo del patrón Observer (usando el import de la línea 18)
        eventPublisher.publishEvent(new ProductoPublicadoEvent(
                guardado.getId(),
                guardado.getNombre(),
                guardado.getMunicipio(),
                guardado.getCantidad()));

        return new ProductoResponseDTO(guardado.getId(), "Producto publicado exitosamente");
    }

    /**
     * Despublica manualmente una cosecha del agricultor autenticado.
     *
     * @param productoId identificador del producto
     * @param agricultorId identificador del propietario autenticado
     */
    @Transactional
    public void despublicar(final Long productoId, final Long agricultorId) {
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new OfertaNoDisponibleException(productoId));

        if (!ESTADO_ACTIVO.equals(producto.getEstado())) {
            throw new OfertaNoDisponibleException(productoId);
        }

        if (!Objects.equals(producto.getAgricultor().getId(), agricultorId)) {
            throw new PropietarioNoEncontradoException("producto", productoId);
        }

        producto.setEstado("INACTIVO");
        productoRepository.save(producto);
    }

    /**
     * Busca productos aplicando filtros opcionales por municipio, categoría y
     * estado (HU-04).
     * Los filtros nulos o en blanco se ignoran. Valida el municipio si se informa.
     *
     * @param municipio municipio de origen, opcional
     * @param categoria categoría del producto, opcional
     * @param estado    estado del producto, opcional
     * @return lista de productos que coinciden con los filtros
     */
    @Transactional(readOnly = true)
    public List<Producto> filtrar(final String municipio,
            final String categoria, final String estado) {
        String municipioNorm = normalizarFiltro(municipio);
        if (municipioNorm != null && !MUNICIPIOS_VALIDOS.contains(municipioNorm)) {
            // Cambio aplicado: Se pasa únicamente el nombre del municipio normalizado
            throw new MunicipioNoValidoException(municipioNorm);
        }
        return productoRepository.buscarPorFiltros(
                municipioNorm,
                normalizarFiltro(categoria),
                normalizarFiltro(estado));
    }

    /**
     * Obtiene la lista ordenada de municipios permitidos en los filtros.
     *
     * @return municipios disponibles
     */
    public List<String> listarMunicipios() {
        return List.copyOf(new TreeSet<>(MUNICIPIOS_VALIDOS));
    }

    /**
     * Filtra el catálogo de productos y los mapea a DTO para la capa REST (HU-04).
     *
     * @param municipio municipio de origen, opcional
     * @param categoria categoría del producto, opcional
     * @param estado    estado del producto, opcional
     * @return lista de DTOs de productos que coinciden con los filtros
     */
    @Transactional(readOnly = true)
    public List<ProductoDTO> filtrarCatalogo(final String municipio,
            final String categoria, final String estado) {
        return filtrar(municipio, categoria, estado).stream()
                .map(ProductoDTO::desde)
                .toList();
    }

    /**
     * Filtra el catálogo de productos activos por municipio y categoría (HU-04).
     * Ruta pública.
     *
     * @param municipio municipio de origen (obligatorio)
     * @param categoria categoría del producto (opcional)
     * @return lista de DTOs de productos que coinciden con los filtros
     */
    @Transactional(readOnly = true)
    public List<ProductoDTO> filtrarProductos(final String municipio,
            final String categoria) {
        return filtrarCatalogo(municipio, categoria, ESTADO_ACTIVO);
    }

    private String normalizarFiltro(final String filtro) {
        if (filtro == null || filtro.isBlank()) {
            return null;
        }
        return filtro.trim();
    }

}
