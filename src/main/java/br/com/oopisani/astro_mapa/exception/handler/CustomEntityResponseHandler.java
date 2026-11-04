package br.com.oopisani.astro_mapa.exception.handler;

import br.com.oopisani.astro_mapa.exception.ExceptionResponse;
import br.com.oopisani.astro_mapa.exception.RequiredObjectIsNullException;
import br.com.oopisani.astro_mapa.exception.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Date;

 @ControllerAdvice
 @RestController
    public class CustomEntityResponseHandler extends ResponseEntityExceptionHandler {

        @ExceptionHandler(Exception.class)
        public final ResponseEntity<ExceptionResponse> handleAllException(Exception ex, WebRequest request) {

                logger.error("Internal server error: ", ex);

                ExceptionResponse response = new ExceptionResponse(
                        new Date(),
                        "An unexpected internal server error occurred.",
                        request.getDescription(false));
                return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
            }

        @ExceptionHandler(ResourceNotFoundException.class)
        public final ResponseEntity<ExceptionResponse> handleNotFoundExceptions(ResourceNotFoundException ex, WebRequest request) {
            ExceptionResponse response = new ExceptionResponse(
                    new Date(),
                    ex.getMessage(),
                    request.getDescription(false));
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        @ExceptionHandler(RequiredObjectIsNullException.class)
        public final ResponseEntity<ExceptionResponse> handleBadRequestExceptions(RequiredObjectIsNullException ex, WebRequest request) {
            ExceptionResponse response = new ExceptionResponse(
                    new Date(),
                    ex.getMessage(),
                    request.getDescription(false));
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }



}
