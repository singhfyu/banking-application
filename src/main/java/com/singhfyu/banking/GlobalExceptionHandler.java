package com.singhfyu.banking;

import com.singhfyu.banking.exception.InvalidCredentialsException;
import com.singhfyu.banking.service.impl.AccountServiceImpl;
import lombok.extern.slf4j.Slf4j;
import com.singhfyu.banking.dto.response.ErrorResponse;
import com.singhfyu.banking.exception.InsufficientBalanceException;
import com.singhfyu.banking.exception.ResourceNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

//@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {
    private final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex){
        log.warn("Resource not found: {}",ex.getMessage());
        ErrorResponse errorResponse = new ErrorResponse( LocalDateTime.now(), ex.getMessage(), HttpStatus.NOT_FOUND.value());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    @ExceptionHandler({InsufficientBalanceException.class, IllegalArgumentException.class})
    public ResponseEntity<ErrorResponse> handleBadRequest(Exception ex){
        log.warn("Bad request: {}",ex.getMessage());
        ErrorResponse errorResponse = new ErrorResponse( LocalDateTime.now(), ex.getMessage(), HttpStatus.BAD_REQUEST.value());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex){
        log.error("unexpected error occured: {}", ex);
        ErrorResponse errorResponse = new ErrorResponse( LocalDateTime.now(), "Something went wrong", HttpStatus.INTERNAL_SERVER_ERROR.value());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
    //for- when @valid arguments goes invalid
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex){
        log.warn("Validation failed: {}",ex.getMessage());
        List<FieldError> errors = ex.getBindingResult().getFieldErrors();
        String message=errors.stream().map(error -> error.getField() +":"+error.getDefaultMessage()).findFirst().orElse("Validation error!");
        ErrorResponse errorResponse = new ErrorResponse(LocalDateTime.now(), message, HttpStatus.BAD_REQUEST.value());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(InvalidCredentialsException ex){
        log.warn("Login failed: {}",ex.getMessage());
        ErrorResponse errorResponse = new ErrorResponse( LocalDateTime.now(), ex.getMessage(), HttpStatus.UNAUTHORIZED.value());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
    }

}
