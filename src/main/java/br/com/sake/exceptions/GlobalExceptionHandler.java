package br.com.sake.exceptions;

import br.com.sake.exceptions.custom.NotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import br.com.sake.exceptions.custom.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {


    private ResponseEntity<StandardError> buildErrorResponse(HttpStatus status,String error,String message,
                                                            HttpServletRequest request){
        StandardError standardError = new StandardError(Instant.now(),status.value(),error,message,
                request.getRequestURI());

        return ResponseEntity.status(status).body(standardError);
    }
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<StandardError> notFoundException(NotFoundException e ,HttpServletRequest request){

       return buildErrorResponse(HttpStatus.NOT_FOUND,"Resource not found",e.getMessage(),request) ;
    }
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<StandardError> badRequestException (BadRequestException e,HttpServletRequest request){

        return buildErrorResponse(HttpStatus.BAD_REQUEST,"Bad Request",e.getMessage(),request) ;
    }
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<StandardError> MethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException e,
                                                                             HttpServletRequest request){
        String error = String.format("Invalid value '%s' for parameter '%s'", e.getValue(), e.getName());
        return buildErrorResponse(HttpStatus.BAD_REQUEST,error,e.getMessage(),request);
    }
}
