package com.huybla.blog.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.huybla.blog.domain.dto.ApiErrorResponse;

import lombok.extern.slf4j.Slf4j;

/**
 * ErrorController
 */
@RestControllerAdvice
@RestController
@Slf4j
public class ErrorController {
  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiErrorResponse> handleException(Exception ex) {
    log.error("Caught exception");

    ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
        .status(HttpStatus.INTERNAL_SERVER_ERROR.value()) // error by server not by user
        .message("An unexpected error occurred")
        .build();

    return new ResponseEntity<>(apiErrorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
  }

  public ResponseEntity<ApiErrorResponse> handleIllegalArgumentException(IllegalArgumentException exception) {
    ApiErrorResponse apiErrorResponse = ApiErrorResponse.builder()
        .status(HttpStatus.BAD_REQUEST.value())
        .message(exception.getMessage())
        .build();
    return new ResponseEntity<>(apiErrorResponse, HttpStatus.BAD_REQUEST);
  }
}
