package com.morotech.bookreview.exception;

public class ExternalApiException extends RuntimeException {

    /**
     * Thrown when an external API call fails.
     */
    public ExternalApiException(String message) {
        super(message);
    }
}
