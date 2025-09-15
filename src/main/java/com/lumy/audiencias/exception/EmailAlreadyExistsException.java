package com.lumy.audiencias.exception;

public class EmailAlreadyExistsException extends RuntimeException {

    public EmailAlreadyExistsException(String message) {
      super(message);
    }
  }
