package io.github.samaz74.approval.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class GlobalExceptionHandler  {
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ExceptionFormat> handleAccessDeniedException(AccessDeniedException e, WebRequest request) {
        ExceptionFormat error = new ExceptionFormat(
                e.getMessage(),
                HttpStatus.FORBIDDEN.value(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(error, HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ExceptionFormat> handleDuplicateResourceException(DuplicateResourceException e, WebRequest request) {
        ExceptionFormat error = new ExceptionFormat(
                e.getMessage(),
                HttpStatus.CONFLICT.value(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }
    @ExceptionHandler(InvalidOperationException.class)
    public ResponseEntity<ExceptionFormat> handleInvalidOperationException(InvalidOperationException e, WebRequest request) {
        ExceptionFormat error = new ExceptionFormat(
                e.getMessage(),
                HttpStatus.BAD_REQUEST.value(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ExceptionFormat> handleResourceNotFoundException(ResourceNotFoundException e, WebRequest request) {
        ExceptionFormat error = new ExceptionFormat(
                e.getMessage(),
                HttpStatus.NOT_FOUND.value(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

}
