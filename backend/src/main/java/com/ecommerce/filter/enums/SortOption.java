package com.ecommerce.filter.enums;

import com.ecommerce.filter.exception.InvalidFilterException;

import java.util.Arrays;

/**
 * Enumerates the supported "Sort By" options for the product inventory grid.
 * The frontend only ever sends the {@code code} value; all interpretation of
 * what the sort actually means (which field, which direction) stays on the backend.
 */
public enum SortOption {

    PRICE_LOW_TO_HIGH("price_asc"),
    PRICE_HIGH_TO_LOW("price_desc"),
    TOP_RATED_FIRST("top_rated"),
    DEFAULT("default");

    private final String code;

    SortOption(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    /**
     * Resolves a raw sortBy query parameter into a strongly typed {@link SortOption}.
     * Falls back to {@link #DEFAULT} when the parameter is null or blank, and throws
     * a validation error for any unrecognized value so bad input never silently
     * falls through to an arbitrary ordering.
     */
    public static SortOption fromCode(String code) {
        if (code == null || code.isBlank()) {
            return DEFAULT;
        }
        return Arrays.stream(values())
                .filter(option -> option.code.equalsIgnoreCase(code.trim()))
                .findFirst()
                .orElseThrow(() -> new InvalidFilterException(
                        "Invalid sortBy value: '" + code + "'. Allowed values are: price_asc, price_desc, top_rated, default"));
    }
}
