package com.ecommerce.filter.exception;

/**
 * Thrown when a client supplies filter/sort parameters that fail business validation,
 * e.g. minPrice greater than maxPrice, or a rating outside the 1-5 range.
 */
public class InvalidFilterException extends RuntimeException {

    public InvalidFilterException(String message) {
        super(message);
    }
}
