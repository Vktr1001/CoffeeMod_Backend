package org.generation.coffeemod.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

// Convierte los errores de los services en respuestas HTTP claras (en lugar de un 500)
@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> manejarIllegalArgument(IllegalArgumentException e) {
        String mensaje = e.getMessage() != null ? e.getMessage() : "Petición inválida";
        // "No existe..." = el registro no se encontró (404); lo demás = datos incorrectos (400)
        HttpStatus status = mensaje.startsWith("No existe") ? HttpStatus.NOT_FOUND : HttpStatus.BAD_REQUEST;
        return ResponseEntity.status(status).body(Map.of("error", mensaje));
    }
}
