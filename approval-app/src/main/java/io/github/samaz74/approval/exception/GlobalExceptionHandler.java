package io.github.samaz74.approval.exception;


import io.github.samaz74.approval.common.exception.AccessDeniedException;
import io.github.samaz74.approval.common.exception.DuplicateResourceException;
import io.github.samaz74.approval.common.exception.InvalidOperationException;
import io.github.samaz74.approval.common.exception.ResourceNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

import javax.security.sasl.AuthenticationException;
import java.util.Objects;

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
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ExceptionFormat> handleDataIntegrityViolationException(DataIntegrityViolationException e , WebRequest request){
        HttpStatus status;
        ExceptionFormat error = new ExceptionFormat();
        error.setPath(request.getDescription(false));
        if(Objects.nonNull(e.getMostSpecificCause().getMessage()) && e.getMostSpecificCause().getMessage().contains("ORA-00001")) {
            status = HttpStatus.CONFLICT;
            error.setMessage("A resource with the same unique value already exists.");
        }else {
            status = HttpStatus.INTERNAL_SERVER_ERROR;
            error.setMessage("An unexpected database error occurred.");
        }
        error.setCode(status.value());
        return new ResponseEntity<>(error, status);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ExceptionFormat> handleAuthenticationException(AuthenticationException e, WebRequest request){
        ExceptionFormat error = new ExceptionFormat(
                "Invalid email or password",
                HttpStatus.UNAUTHORIZED.value(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(error,HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(AuthenticationServiceException.class)
    public ResponseEntity<ExceptionFormat> handleAuthenticationServiceException(AuthenticationServiceException e, WebRequest request){
        ExceptionFormat error = new ExceptionFormat(
                e.getMessage(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                request.getDescription(false)
        );
        return new ResponseEntity<>(error,HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
