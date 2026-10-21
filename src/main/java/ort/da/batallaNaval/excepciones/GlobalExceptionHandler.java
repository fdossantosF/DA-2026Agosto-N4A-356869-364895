package ort.da.batallaNaval.excepciones;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice

public class GlobalExceptionHandler {
    private final int errorCodeStatus = 299; //lo conoce el command dispatcher  cambiar si se quiere otro codigo para indicar excepcion de

    @ExceptionHandler(BatallaNavalException.class)
    public ResponseEntity<String> manejarException(BatallaNavalException ex) {
        // Usamos un código de estado no estándar (299) para indicar una excepción de
        // aplicación
        return ResponseEntity.status(errorCodeStatus).body(ex.getMessage());
    }
    
}
