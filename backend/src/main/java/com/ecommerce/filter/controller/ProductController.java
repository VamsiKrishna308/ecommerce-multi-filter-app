package com.ecommerce.filter.controller;

import com.ecommerce.filter.dto.ProductFilterRequest;
import com.ecommerce.filter.dto.ProductListResponse;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.filter.service.ProductService;

import java.math.BigDecimal;
import java.util.List;

/**
 * REST API surface for the product catalog. Thin by design - all filtering,
 * sorting, and validation logic lives in the service layer; this controller
 * only translates HTTP query parameters into a {@link ProductFilterRequest}
 * and delegates.
 */
@RestController
@RequestMapping("/api/products")
@Validated
public class ProductController {

    private final ProductService productService;

    /** Constructor injection. */
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    /**
     * Returns products matching the active sidebar filter combination,
     * arranged according to the selected sort option.
     *
     * Example: GET /api/products?categories=Electronics,Footwear&minPrice=20&maxPrice=200&minRating=3&sortBy=price_asc
     */
    @GetMapping
    public ResponseEntity<ProductListResponse> getProducts(
            @RequestParam(required = false) List<String> categories,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) @Min(1) @Max(5) Integer minRating,
            @RequestParam(required = false) String sortBy
    ) {
        ProductFilterRequest filterRequest = new ProductFilterRequest(categories, minPrice, maxPrice, minRating, sortBy);
        ProductListResponse response = productService.getFilteredAndSortedProducts(filterRequest);
        return ResponseEntity.ok(response);
    }

    /**
     * Returns the distinct list of categories available in the inventory,
     * used to render the sidebar's category checklist dynamically.
     */
    @GetMapping("/categories")
    public ResponseEntity<List<String>> getCategories() {
        return ResponseEntity.ok(productService.getAllCategories());
    }
}
