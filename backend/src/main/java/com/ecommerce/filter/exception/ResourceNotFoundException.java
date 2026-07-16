package com.ecommerce.filter.exception;

/**
 * Thrown when a requested resource (e.g. a product by id) cannot be located.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
