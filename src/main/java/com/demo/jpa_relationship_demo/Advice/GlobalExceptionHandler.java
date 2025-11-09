package com.demo.jpa_relationship_demo.Advice;

import com.demo.jpa_relationship_demo.Exception.ResourceNotFoundException;
import com.demo.jpa_relationship_demo.PayLoad.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
  ResponseEntity<ApiResponse> resourceNotFoundException(ResourceNotFoundException e) {
      String message = e.getMessage();
      return new ResponseEntity<>(new ApiResponse(message, false), HttpStatus.NOT_FOUND);
  }
}
