package com.ecommerce.filter.service.impl;

import com.ecommerce.filter.dto.ProductFilterRequest;
import com.ecommerce.filter.dto.ProductListResponse;
import com.ecommerce.filter.dto.ProductResponse;
import com.ecommerce.filter.entity.Product;
import com.ecommerce.filter.enums.SortOption;
import com.ecommerce.filter.exception.InvalidFilterException;
import com.ecommerce.filter.repository.ProductRepository;
import com.ecommerce.filter.service.ProductService;
import com.ecommerce.filter.service.ProductSpecificationBuilder;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Core business logic for the product catalog: validates incoming filter
 * criteria, builds a combinatorial (AND-ed / "intersect") specification,
 * queries the repository, and applies the requested sort order.
 *
 * <p>Pipeline order is strict and intentional: filter the dataset first,
 * then arrange the presentation order of whatever survives - never the
 * other way around.</p>
 */
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductSpecificationBuilder specificationBuilder;

    /** Constructor injection - no field injection, per project convention. */
    public ProductServiceImpl(ProductRepository productRepository,
                               ProductSpecificationBuilder specificationBuilder) {
        this.productRepository = productRepository;
        this.specificationBuilder = specificationBuilder;
    }

    @Override
    public ProductListResponse getFilteredAndSortedProducts(ProductFilterRequest filterRequest) {
        validateFilterRequest(filterRequest);

        SortOption sortOption = SortOption.fromCode(filterRequest.getSortBy());
        Sort sort = resolveSort(sortOption);

        Specification<Product> specification = specificationBuilder.build(filterRequest);

        List<Product> matchedProducts = productRepository.findAll(specification, sort);

        List<ProductResponse> responses = matchedProducts.stream()
                .map(ProductResponse::fromEntity)
                .collect(Collectors.toList());

        return new ProductListResponse(responses, responses.size());
    }

    @Override
    public List<String> getAllCategories() {
        return productRepository.findDistinctCategories();
    }

    /**
     * Validates cross-field business rules that a simple annotation cannot express,
     * e.g. minPrice must not exceed maxPrice, and rating must be within 1-5.
     */
    private void validateFilterRequest(ProductFilterRequest filterRequest) {
        BigDecimal min = filterRequest.getMinPrice();
        BigDecimal max = filterRequest.getMaxPrice();

        if (min != null && min.compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidFilterException("minPrice cannot be negative");
        }
        if (max != null && max.compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidFilterException("maxPrice cannot be negative");
        }
        if (min != null && max != null && min.compareTo(max) > 0) {
            throw new InvalidFilterException("minPrice cannot be greater than maxPrice");
        }
        if (filterRequest.getMinRating() != null
                && (filterRequest.getMinRating() < 1 || filterRequest.getMinRating() > 5)) {
            throw new InvalidFilterException("minRating must be between 1 and 5");
        }
    }

    /**
     * Translates the strongly typed {@link SortOption} into a JPA {@link Sort}.
     * "Top Rated First" sorts by rating descending; ties are broken by id
     * ascending so pagination-free responses remain stable across requests.
     */
    private Sort resolveSort(SortOption sortOption) {
        return switch (sortOption) {
            case PRICE_LOW_TO_HIGH -> Sort.by(Sort.Direction.ASC, "price").and(Sort.by(Sort.Direction.ASC, "id"));
            case PRICE_HIGH_TO_LOW -> Sort.by(Sort.Direction.DESC, "price").and(Sort.by(Sort.Direction.ASC, "id"));
            case TOP_RATED_FIRST -> Sort.by(Sort.Direction.DESC, "rating").and(Sort.by(Sort.Direction.ASC, "id"));
            case DEFAULT -> Sort.by(Sort.Direction.ASC, "id");
        };
    }
}
