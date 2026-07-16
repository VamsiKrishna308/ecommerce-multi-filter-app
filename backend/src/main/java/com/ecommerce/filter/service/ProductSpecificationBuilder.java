package com.ecommerce.filter.service;

import com.ecommerce.filter.dto.ProductFilterRequest;
import com.ecommerce.filter.entity.Product;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * Builds the combinatorial "intersect" filter predicate for products.
 *
 * <p>Each active criterion (category, price range, minimum rating) is added
 * as an independent AND-ed predicate. A product is only returned if it
 * satisfies every active criterion simultaneously - criteria that were left
 * unselected are simply never added to the predicate chain, which is what
 * gives us "graceful null handling" for free: no filters selected means the
 * specification resolves to an unrestricted "match everything" query.</p>
 */
@Component
public class ProductSpecificationBuilder {

    public Specification<Product> build(ProductFilterRequest filter) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            // 1) Category checklist: match if the product's category is any of the selected ones.
            if (!CollectionUtils.isEmpty(filter.getCategories())) {
                predicates.add(root.get("category").in(filter.getCategories()));
            }

            // 2) Price range slider: lower and upper bounds are independent so a user
            //    can set only a min, only a max, both, or neither.
            if (filter.getMinPrice() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("price"), filter.getMinPrice()));
            }
            if (filter.getMaxPrice() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("price"), filter.getMaxPrice()));
            }

            // 3) Minimum star rating: product rating must meet or exceed the selected threshold.
            if (filter.getMinRating() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("rating"), filter.getMinRating().doubleValue()));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
