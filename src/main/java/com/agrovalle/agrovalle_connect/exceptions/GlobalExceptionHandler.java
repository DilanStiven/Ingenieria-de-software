package com.agrovalle.agrovalle_connect.exceptions;

import jakarta.validation.ConstraintViolationException;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Manejador global de excepciones de la API.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja errores de negocio con estado HTTP explícito en la excepción.
     *
     * @param ex excepción de reseña inválida
     * @return respuesta con el estado HTTP correspondiente
     */
    @ExceptionHandler(ResenaInvalidaException.class)
    public ResponseEntity<Map<String, String>> manejarResenaInvalida(
            final ResenaInvalidaException ex) {
        return respuestaDeError(ex.getMessage(), ex.getStatus());
    }

    /**
     * Maneja errores de operación logística con estado HTTP explícito.
     *
     * @param ex excepción de operación de ruta
     * @return respuesta con el estado HTTP correspondiente
     */
    @ExceptionHandler(OperacionRutaException.class)
    public ResponseEntity<Map<String, String>> manejarOperacionRuta(
            final OperacionRutaException ex) {
        return respuestaDeError(ex.getMessage(), ex.getStatus());
    }

    /**
     * Maneja errores al registrar una calificación de transporte.
     *
     * @param ex excepción de calificación de transporte
     * @return respuesta con el estado HTTP correspondiente
     */
    @ExceptionHandler(CalificacionTransporteException.class)
    public ResponseEntity<Map<String, String>> manejarCalificacionTransporte(
            final CalificacionTransporteException ex) {
        return respuestaDeError(ex.getMessage(), ex.getStatus());
    }

    /**
     * Maneja credenciales inválidas de inicio de sesión.
     *
     * @param ex excepción de credenciales inválidas
     * @return respuesta HTTP 401
     */
    @ExceptionHandler(CredencialesInvalidasException.class)
    public ResponseEntity<Map<String, String>> manejarNoAutorizado(
            final CredencialesInvalidasException ex) {
        return respuestaDeError(ex.getMessage(), HttpStatus.UNAUTHORIZED);
    }

    /**
     * Maneja conflictos de unicidad, inventario o estado de pago (HTTP 409).
     *
     * @param ex excepción de conflicto de negocio
     * @return respuesta HTTP 409 con el mensaje de error
     */
    @ExceptionHandler({
        CedulaDuplicadaException.class,
        CorreoDuplicadoException.class,
        PlacaVehiculoDuplicadaException.class,
        CantidadNoDisponibleException.class,
        PagoInvalidoException.class
    })
    public ResponseEntity<Map<String, String>> manejarConflicto(
            final RuntimeException ex) {
        return respuestaDeError(ex.getMessage(), HttpStatus.CONFLICT);
    }

    /**
     * Maneja recursos no encontrados o sin datos disponibles (HTTP 404).
     *
     * @param ex excepción de recurso no encontrado
     * @return respuesta HTTP 404 con el mensaje de error
     */
    @ExceptionHandler({
        OfertaNoDisponibleException.class,
        PropietarioNoEncontradoException.class,
        AgricultorNoEncontradoException.class,
        PrecioNoDisponibleException.class,
        OrdenNoEncontradaException.class,
        VehiculoNoEncontradoException.class,
        PedidoNoEncontradoException.class
    })
    public ResponseEntity<Map<String, String>> manejarNoEncontrado(
            final RuntimeException ex) {
        return respuestaDeError(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    /**
     * Maneja reglas de solicitud inválidas de negocio (HTTP 400).
     *
     * @param ex excepción de argumento o regla de dominio inválida
     * @return respuesta HTTP 400 con el mensaje de error
     */
    @ExceptionHandler({
        FechaCosechaInvalidaException.class,
        MunicipioNoValidoException.class
    })
    public ResponseEntity<Map<String, String>> manejarSolicitudInvalida(
            final RuntimeException ex) {
        return respuestaDeError(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    /**
     * Maneja parámetros de solicitud inválidos.
     *
     * @param ex excepción de validación
     * @return respuesta HTTP 400 con el detalle
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String, String>> manejarRestriccionDeParametro(
            final ConstraintViolationException ex) {
        String mensaje = ex.getConstraintViolations().stream()
                .findFirst()
                .map(violation -> violation.getMessage())
                .orElse("Parámetro de solicitud inválido");
        return respuestaDeError(mensaje, HttpStatus.BAD_REQUEST);
    }

    /**
     * Maneja errores de validación de campos (Bean Validation).
     *
     * @param ex excepción con los errores de validación
     * @return respuesta HTTP 400 con el detalle de cada campo y la clave "error"
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> manejarValidacion(
            final MethodArgumentNotValidException ex) {
        Map<String, String> errores = new HashMap<>();

        String primerMensaje = ex.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(e -> e.getDefaultMessage())
                .orElse("Error de validación en los campos");
        errores.put("error", primerMensaje);

        ex.getBindingResult().getFieldErrors()
                .forEach(e -> errores.put(e.getField(), e.getDefaultMessage()));

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errores);
    }

    private ResponseEntity<Map<String, String>> respuestaDeError(
            final String mensaje, final HttpStatus status) {
        Map<String, String> error = new HashMap<>();
        error.put("error", mensaje);
        return ResponseEntity.status(status).body(error);
    }
}
