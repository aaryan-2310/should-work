package com.example.myapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

  @ExceptionHandler(jakarta.persistence.EntityNotFoundException.class)
  ProblemDetail handleNotFound(jakarta.persistence.EntityNotFoundException ex) {
    var detail = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    detail.setProperty("timestamp", Instant.now());
    return detail;
  }

  @ExceptionHandler(Exception.class)
  ProblemDetail handleAll(Exception ex) {
    var detail = ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected error");
    detail.setProperty("timestamp", Instant.now());
    return detail;
  }
}
