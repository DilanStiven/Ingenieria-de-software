package com.agrovalle.agrovalle_connect.services;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.never;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.agrovalle.agrovalle_connect.exceptions.MunicipioNoValidoException;
import com.agrovalle.agrovalle_connect.exceptions.OfertaNoDisponibleException;
import com.agrovalle.agrovalle_connect.exceptions.PropietarioNoEncontradoException;
import com.agrovalle.agrovalle_connect.models.Agricultor;
import com.agrovalle.agrovalle_connect.models.Producto;
import com.agrovalle.agrovalle_connect.repositories.ProductoRepository;

/**
 * Pruebas unitarias del filtrado de productos.
 */
@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository productoRepository;

    @Mock
    private org.springframework.context.ApplicationEventPublisher eventPublisher;

    @InjectMocks
    private ProductoService productoService;

    /**
     * Verifica la combinación de filtros informados y la normalización de espacios.
     */
    @Test
    @DisplayName("Debe filtrar por municipio, categoría y estado")
    void debeFiltrarPorMunicipioCategoriaYEstado() {
        Producto producto = new Producto();
        List<Producto> esperados = List.of(producto);
        when(productoRepository.buscarPorFiltros("Palmira", "Tomate", "activo")).thenReturn(esperados);

        List<Producto> resultado = productoService.filtrar(" Palmira ", "Tomate", "activo");

        assertSame(esperados, resultado);
        verify(productoRepository).buscarPorFiltros("Palmira", "Tomate", "activo");
    }

    /**
     * Verifica que los filtros vacíos no restrinjan la búsqueda.
     */
    @Test
    @DisplayName("Debe ignorar filtros vacíos")
    void debeIgnorarFiltrosVacios() {
        List<Producto> esperados = List.of();
        when(productoRepository.buscarPorFiltros(null, null, "activo")).thenReturn(esperados);

        List<Producto> resultado = productoService.filtrar(" ", null, "activo");

        assertSame(esperados, resultado);
        verify(productoRepository).buscarPorFiltros(null, null, "activo");
    }

    /**
     * Verifica que municipios fuera del catálogo sean rechazados antes de consultar
     * el repositorio.
     */
    @Test
    @DisplayName("Debe rechazar municipios no válidos")
    void debeRechazarMunicipioNoValido() {
        MunicipioNoValidoException excepcion = assertThrows(
                MunicipioNoValidoException.class,
                () -> productoService.filtrar("Otro", null, null));

        assertEquals("Municipio no válido: Otro", excepcion.getMessage());
    }

    @Test
    @DisplayName("Debe despublicar únicamente un producto activo del propietario")
    void debeDespublicarProductoPropio() {
        Agricultor agricultor = new Agricultor();
        agricultor.setId(3L);
        Producto producto = new Producto();
        producto.setEstado("ACTIVO");
        producto.setAgricultor(agricultor);
        when(productoRepository.findById(1L)).thenReturn(java.util.Optional.of(producto));

        productoService.despublicar(1L, 3L);

        assertEquals("INACTIVO", producto.getEstado());
        verify(productoRepository).save(producto);
    }

    @Test
    @DisplayName("Debe rechazar despublicar producto ajeno")
    void debeRechazarProductoAjeno() {
        Agricultor agricultor = new Agricultor();
        agricultor.setId(8L);
        Producto producto = new Producto();
        producto.setEstado("ACTIVO");
        producto.setAgricultor(agricultor);
        when(productoRepository.findById(1L)).thenReturn(java.util.Optional.of(producto));

        assertThrows(
                PropietarioNoEncontradoException.class,
                () -> productoService.despublicar(1L, 3L));
        verify(productoRepository, never()).save(producto);
    }

    @Test
    @DisplayName("Debe rechazar despublicar producto inexistente")
    void debeRechazarProductoInexistente() {
        when(productoRepository.findById(99L)).thenReturn(java.util.Optional.empty());

        assertThrows(
                OfertaNoDisponibleException.class,
                () -> productoService.despublicar(99L, 3L));
        verify(productoRepository, never()).save(org.mockito.ArgumentMatchers.any());
    }
}
