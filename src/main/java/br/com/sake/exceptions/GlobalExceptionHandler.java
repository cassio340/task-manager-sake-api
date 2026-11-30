package br.com.sake.exceptions;

import br.com.sake.exceptions.custom.NotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<StandardError> notFoundException(NotFoundException e , HttpServletRequest request){
       String error = "Resource not found";
       HttpStatus status = HttpStatus.NOT_FOUND;

       StandardError standardError = new StandardError(Instant.now(),status.value(),error,
               e.getMessage(),request.getRequestURI());
       return ResponseEntity.status(status).body(standardError) ;
    }
}
