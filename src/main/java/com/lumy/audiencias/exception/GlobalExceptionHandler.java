package com.lumy.audiencias.exception;

import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(BadRequestException.class)
  public ResponseEntity<Map<String, Object>> handleBadRequestException(
    BadRequestException e
  ) {
    Map<String, Object> response = new HashMap<>();
    response.put("errorMessage", e.getMessage());
    response.put("errorType", "BadRequest");
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
  }

  @ExceptionHandler(UnsupportedBodyTypeException.class)
  public ResponseEntity<Map<String, Object>> handleUnsupportedBodyTypeException(
    UnsupportedBodyTypeException e
  ) {
    Map<String, Object> response = new HashMap<>();
    response.put("errorMessage", e.getMessage());
    response.put("errorType", "UnsupportedBodyType");
    return ResponseEntity
      .status(HttpStatus.UNSUPPORTED_MEDIA_TYPE)
      .body(response);
  }

  @ExceptionHandler(PreconditionFailedException.class)
  public ResponseEntity<Map<String, Object>> handleNoPreconditionFailedException(
    PreconditionFailedException e
  ) {
    Map<String, Object> response = new HashMap<>();
    response.put("errorMessage", e.getMessage());
    response.put("errorType", "PreconditionFailedException");
    return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(response);
  }

  @ExceptionHandler(UserNotFoundException.class)
  public ResponseEntity<Map<String, Object>> handleUserNotFoundException(
    UserNotFoundException e
  ) {
    Map<String, Object> response = new HashMap<>();
    response.put("errorMessage", e.getMessage());
    response.put("errorType", "UserNotFoundException");
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
  }

  @ExceptionHandler(EmailAlreadyExistsException.class)
  public ResponseEntity<Map<String, Object>> handleEmailAlreadyExistsException(
    UserNotFoundException e
  ) {
    Map<String, Object> response = new HashMap<>();
    response.put("errorMessage", e.getMessage());
    response.put("errorType", "EmailAlreadyExistsException");
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
  }

  @ExceptionHandler(ConflictException.class)
  public ResponseEntity<Map<String, Object>> handleConflictException(
    ConflictException e
  ) {
    Map<String, Object> response = new HashMap<>();
    response.put("errorMessage", e.getMessage());
    response.put("errorType", "EmailConflictException");
    return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
  }

  @ExceptionHandler(UnauthorizedException.class)
  public ResponseEntity<Map<String, Object>> handleConflictException(
    UnauthorizedException e
  ) {
    Map<String, Object> response = new HashMap<>();
    response.put("errorMessage", e.getMessage());
    response.put("errorType", "UnauthorizedException");
    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
  }

   @ExceptionHandler(UnauthorizedException.class)
  public ResponseEntity<Map<String, Object>> NoContentFoundException(
    NoContentFoundException e
  ) {
    Map<String, Object> response = new HashMap<>();
    response.put("errorMessage", e.getMessage());
    response.put("errorType", "NoContentFoundException");
    return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
  }
}
