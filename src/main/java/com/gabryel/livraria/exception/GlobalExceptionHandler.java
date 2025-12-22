package com.gabryel.livraria.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(PublisherException.class)
    public ResponseEntity<ErrorMessage> hundlePublisherException(PublisherException ex, HttpServletRequest request){
        ErrorMessage error = new ErrorMessage(
                LocalDateTime.now(),
                ex.getHttpStatus(),
                ex.getError(),
                ex.getMessage(),
                request.getPathInfo()
        );
        return ResponseEntity.status(ex.getHttpStatus()).body(error);
    }

    @ExceptionHandler(CommentException.class)
    public ResponseEntity<ErrorMessage> hundleCommentException(CommentException ex, HttpServletRequest request){
        ErrorMessage error = new ErrorMessage(
                LocalDateTime.now(),
                ex.getHttpStatus(),
                ex.getError(),
                ex.getMessage(),
                request.getPathInfo()
        );
        return ResponseEntity.status(ex.getHttpStatus()).body(error);
    }

    @ExceptionHandler(BookException.class)
    public ResponseEntity<ErrorMessage> hundleBookException(BookException ex, HttpServletRequest request){
        ErrorMessage error = new ErrorMessage(
                LocalDateTime.now(),
                ex.getHttpStatus(),
                ex.getError(),
                ex.getMessage(),
                request.getPathInfo()
        );
        return ResponseEntity.status(ex.getHttpStatus()).body(error);
    }

    @ExceptionHandler(AuthorException.class)
    public ResponseEntity<ErrorMessage> hundleAuthorException(AuthorException ex, HttpServletRequest request){
        ErrorMessage error = new ErrorMessage(
                LocalDateTime.now(),
                ex.getHttpStatus(),
                ex.getError(),
                ex.getMessage(),
                request.getPathInfo()
        );
        return ResponseEntity.status(ex.getHttpStatus()).body(error);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorMessage> handleRuntimeException(RuntimeException ex, HttpServletRequest request){
        ErrorMessage error = new ErrorMessage(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",
                ex.getMessage(),
                request.getPathInfo());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}
