package com.ecommerce.filter.service;

import com.ecommerce.filter.dto.ProductFilterRequest;
import com.ecommerce.filter.dto.ProductListResponse;

import java.util.List;

/**
 * Business layer contract for product catalog operations:
 * combinatorial filtering, sorting, and category lookup.
 */
public interface ProductService {

    /**
     * Filters the master product inventory by the given criteria (category,
     * price range, minimum rating - all optional/nullable) and then arranges
     * the surviving results according to the requested sort option.
     */
    ProductListResponse getFilteredAndSortedProducts(ProductFilterRequest filterRequest);

    /**
     * Returns the distinct list of category names present in the inventory,
     * used to populate the sidebar checklist.
     */
    List<String> getAllCategories();
}
