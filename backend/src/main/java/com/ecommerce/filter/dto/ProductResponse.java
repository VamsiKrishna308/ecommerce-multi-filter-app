package com.ecommerce.filter.dto;

import com.ecommerce.filter.entity.Product;

import java.math.BigDecimal;

/**
 * Read-only projection of {@link Product} returned to API clients.
 * Decouples the persistence model from the wire format.
 */
public class ProductResponse {

    private final Long id;
    private final String name;
    private final String category;
    private final BigDecimal price;
    private final Double rating;
    private final String imageUrl;
    private final String description;
    private final Integer stock;

    public ProductResponse(Long id, String name, String category, BigDecimal price,
                            Double rating, String imageUrl, String description, Integer stock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.rating = rating;
        this.imageUrl = imageUrl;
        this.description = description;
        this.stock = stock;
    }

    public static ProductResponse fromEntity(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getCategory(),
                product.getPrice(),
                product.getRating(),
                product.getImageUrl(),
                product.getDescription(),
                product.getStock()
        );
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Double getRating() {
        return rating;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public String getDescription() {
        return description;
    }

    public Integer getStock() {
        return stock;
    }
}
