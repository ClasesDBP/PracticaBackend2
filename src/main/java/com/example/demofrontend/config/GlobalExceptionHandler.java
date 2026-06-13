package com.example.demofrontend.config;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleValidation(MethodArgumentNotValidException exception) {
        List<String> details = exception.getBindingResult()
            .getAllErrors()
            .stream()
            .map(error -> error instanceof FieldError fieldError
                ? fieldError.getField() + ": " + error.getDefaultMessage()
                : error.getDefaultMessage())
            .toList();

        return buildResponse(HttpStatus.BAD_REQUEST, "Validacion fallida", details);
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiErrorResponse> handleResponseStatus(ResponseStatusException exception) {
        HttpStatus status = HttpStatus.valueOf(exception.getStatusCode().value());
        return buildResponse(status, exception.getReason(), List.of(exception.getReason()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleGeneric(Exception exception) {
        return buildResponse(
            HttpStatus.INTERNAL_SERVER_ERROR,
            "Error interno del servidor",
            List.of(exception.getMessage() == null ? "Ocurrio un error inesperado" : exception.getMessage())
        );
    }

    private ResponseEntity<ApiErrorResponse> buildResponse(HttpStatus status, String error, List<String> details) {
        ApiErrorResponse response = new ApiErrorResponse(LocalDateTime.now(), status.value(), error, details);
        return ResponseEntity.status(status).body(response);
    }
}
