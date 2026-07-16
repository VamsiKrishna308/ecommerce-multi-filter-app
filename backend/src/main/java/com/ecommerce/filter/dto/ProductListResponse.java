package com.ecommerce.filter.dto;

import java.util.List;

/**
 * Wraps the filtered/sorted product list together with the total count,
 * so the frontend can render result counts without a second API call.
 */
public class ProductListResponse {

    private final List<ProductResponse> products;
    private final int totalCount;

    public ProductListResponse(List<ProductResponse> products, int totalCount) {
        this.products = products;
        this.totalCount = totalCount;
    }

    public List<ProductResponse> getProducts() {
        return products;
    }

    public int getTotalCount() {
        return totalCount;
    }
}
