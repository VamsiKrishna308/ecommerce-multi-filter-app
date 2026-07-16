package com.ecommerce.filter.dto;

import java.math.BigDecimal;
import java.util.List;

/**
 * Encapsulates the full set of active filter + sort criteria coming from the
 * sidebar UI. Built by the controller from raw query parameters and passed
 * as a single cohesive object into the service layer.
 *
 * All fields are optional (nullable) by design: an unselected filter must be
 * safely bypassed rather than treated as "match nothing", per the
 * "Graceful Null Handling" requirement.
 */
public class ProductFilterRequest {

    /** Selected category names. Null or empty => no category restriction. */
    private List<String> categories;

    /** Lower bound of the price range slider. Null => no lower bound. */
    private BigDecimal minPrice;

    /** Upper bound of the price range slider. Null => no upper bound. */
    private BigDecimal maxPrice;

    /** Minimum star rating (1-5) selected via radio buttons. Null => no rating restriction. */
    private Integer minRating;

    /** Raw sortBy code from the client, e.g. "price_asc", "top_rated". */
    private String sortBy;

    public ProductFilterRequest() {
    }

    public ProductFilterRequest(List<String> categories, BigDecimal minPrice, BigDecimal maxPrice,
                                 Integer minRating, String sortBy) {
        this.categories = categories;
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.minRating = minRating;
        this.sortBy = sortBy;
    }

    public List<String> getCategories() {
        return categories;
    }

    public void setCategories(List<String> categories) {
        this.categories = categories;
    }

    public BigDecimal getMinPrice() {
        return minPrice;
    }

    public void setMinPrice(BigDecimal minPrice) {
        this.minPrice = minPrice;
    }

    public BigDecimal getMaxPrice() {
        return maxPrice;
    }

    public void setMaxPrice(BigDecimal maxPrice) {
        this.maxPrice = maxPrice;
    }

    public Integer getMinRating() {
        return minRating;
    }

    public void setMinRating(Integer minRating) {
        this.minRating = minRating;
    }

    public String getSortBy() {
        return sortBy;
    }

    public void setSortBy(String sortBy) {
        this.sortBy = sortBy;
    }
}
