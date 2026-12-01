package com.agrovalle.agrovalle_connect.controllers;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.context.annotation.Import;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.agrovalle.agrovalle_connect.dtos.ProductoDTO;
import com.agrovalle.agrovalle_connect.exceptions.GlobalExceptionHandler;
import com.agrovalle.agrovalle_connect.exceptions.MunicipioNoValidoException;
import com.agrovalle.agrovalle_connect.services.ProductoService;

/**
 * Pruebas del endpoint de consulta pública de productos.
 */
@WebMvcTest(ProductoController.class)
@AutoConfigureMockMvc(addFilters = false)
@Import(GlobalExceptionHandler.class)
class ProductoControllerTest {

    private static final String URL = "/api/v1/productos";

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProductoService productoService;

    /**
     * Verifica que los filtros sean opcionales y la consulta pública responda 200.
     *
     * @throws Exception si falla la petición HTTP simulada
     */
    @Test
    @DisplayName("Sin filtros responde 200 con arreglo vacío")
    void sinFiltros() throws Exception {
        when(productoService.filtrarCatalogo(null, null, null)).thenReturn(List.of());

        mockMvc.perform(get(URL).accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isEmpty());

        verify(productoService).filtrarCatalogo(null, null, null);
    }

    /**
     * Verifica la respuesta exitosa y el paso de los filtros opcionales al servicio.
     *
     * @throws Exception si falla la petición HTTP simulada
     */
    @Test
    @DisplayName("Escenario 1: con resultados responde 200 con los productos")
    void conResultados() throws Exception {
        ProductoDTO mango = crearProductoDto(1L, "Mango", "Dagua", "Frutas", "50", "2500");
        ProductoDTO papaya = crearProductoDto(2L, "Papaya", "Dagua", "Frutas", "20", "1800");
        when(productoService.filtrarCatalogo("Dagua", "Frutas", null))
                .thenReturn(List.of(mango, papaya));

        mockMvc.perform(get(URL)
                        .param("municipio", "Dagua")
                        .param("categoria", "Frutas")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].municipio").value("Dagua"))
                .andExpect(jsonPath("$[0].categoria").value("Frutas"))
                .andExpect(jsonPath("$[1].nombre").value("Papaya"));

        verify(productoService).filtrarCatalogo("Dagua", "Frutas", null);
    }

    /**
     * Verifica que una búsqueda sin coincidencias responda con un arreglo vacío.
     *
     * @throws Exception si falla la petición HTTP simulada
     */
    @Test
    @DisplayName("Escenario 2: sin resultados responde 200 con arreglo vacío")
    void sinResultados() throws Exception {
        when(productoService.filtrarCatalogo("Buga", "Granos", null)).thenReturn(List.of());

        mockMvc.perform(get(URL)
                        .param("municipio", "Buga")
                        .param("categoria", "Granos")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isEmpty());

        verify(productoService).filtrarCatalogo("Buga", "Granos", null);
    }

    /**
     * Verifica que el municipio fuera del catálogo se traduzca a HTTP 400.
     *
     * @throws Exception si falla la petición HTTP simulada
     */
    @Test
    @DisplayName("Escenario 3: municipio no válido responde 400")
    void municipioNoValido() throws Exception {
        when(productoService.filtrarCatalogo("Otro", null, null))
                .thenThrow(new MunicipioNoValidoException("Otro"));

        mockMvc.perform(get(URL).param("municipio", "Otro"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("Municipio no válido: Otro"));

        verify(productoService).filtrarCatalogo("Otro", null, null);
    }

    @Test
    @DisplayName("Debe despublicar manualmente una cosecha propia")
    void despublicarProductoPropio() throws Exception {
        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(
                        "3", null, java.util.List.of(
                                new org.springframework.security.core.authority
                                        .SimpleGrantedAuthority("ROLE_AGRICULTOR")));

        mockMvc.perform(delete(URL + "/1").principal(authentication))
                .andExpect(status().isNoContent());

        verify(productoService).despublicar(1L, 3L);
    }

    private ProductoDTO crearProductoDto(
            final Long id,
            final String nombre,
            final String municipio,
            final String categoria,
            final String cantidad,
            final String precio) {
        return new ProductoDTO(
                id,
                nombre,
                municipio,
                categoria,
                new BigDecimal(cantidad),
                new BigDecimal(precio));
    }
}
