package com.tcc.monolito.handler;

import java.nio.file.AccessDeniedException;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.tcc.monolito.exception.EmailUniqueValidationException;
import com.tcc.monolito.exception.ErrorMessage;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // A exceção AccessDeniedException é lançada em aplicações Spring Security quando um usuário autenticado tenta acessar um recurso para o qual não tem permissão.
    @ExceptionHandler(AccessDeniedException.class) 
    public ResponseEntity<ErrorMessage> accessDeniedException(AccessDeniedException ex, HttpServletRequest request) {
        return ResponseEntity
               .status(HttpStatus.FORBIDDEN)
               .contentType(MediaType.APPLICATION_JSON)
               .body(new ErrorMessage(request, HttpStatus.FORBIDDEN, ex.getMessage()));                                                                                                                 
    }
    
    @ExceptionHandler(MethodArgumentNotValidException.class) 
    public ResponseEntity<ErrorMessage> methodArgumentNotValidException(MethodArgumentNotValidException exception, HttpServletRequest request, BindingResult result) {
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .contentType(MediaType.APPLICATION_JSON)
            .body(new ErrorMessage(request, HttpStatus.BAD_REQUEST, exception.getMessage(), result));
    }
    
    @ExceptionHandler(EmailUniqueValidationException.class) 
    public ResponseEntity<ErrorMessage> emailUniqueValidationException(EmailUniqueValidationException exception, HttpServletRequest request) {
        return ResponseEntity
            .status(HttpStatus.CONFLICT)
            .contentType(MediaType.APPLICATION_JSON)
            .body(new ErrorMessage(request, HttpStatus.CONFLICT, exception.getMessage()));
    }
    
    // @ExceptionHandler(EntityNotFoundException.class) 
    // public ResponseEntity<ErrorMessage> entityNotFoundException(EntityNotFoundException ex, HttpServletRequest request) {
    //     return ResponseEntity
    //         .status(HttpStatus.NOT_FOUND)
    //         .contentType(MediaType.APPLICATION_JSON)
    //         .body(new ErrorMessage(request, HttpStatus.NOT_FOUND, ex.getMessage()));
    // }

}

