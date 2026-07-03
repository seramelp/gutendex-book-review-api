package com.morotech.bookreview.exception;

public class ResourceNotFoundException extends RuntimeException {

    /**
     * Thrown when a requested resource cannot be found.
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
