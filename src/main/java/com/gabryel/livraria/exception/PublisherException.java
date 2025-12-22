package com.gabryel.livraria.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PublisherException extends RuntimeException{
    private final int httpStatus;
    private final String error;
    public PublisherException(String message, int httpStatus, String error) {
        super(message);
        this.httpStatus = httpStatus;
        this.error = error;
    }
}
