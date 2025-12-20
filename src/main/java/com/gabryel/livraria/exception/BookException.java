package com.gabryel.livraria.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookException extends RuntimeException {
    private final int httpStatus;
    private final String error;

    public BookException(String message, int httpStatus, String error) {
        super(message);
        this.httpStatus = httpStatus;
        this.error = error;
    }
}
