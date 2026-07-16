package com.ecommerce.filter.repository;

import com.ecommerce.filter.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Data access layer for {@link Product}.
 * Extends {@link JpaSpecificationExecutor} so the service layer can compose
 * dynamic, combinatorial filter predicates (category / price / rating)
 * without hand-rolling native queries.
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {

    /**
     * Returns the distinct set of category names currently present in the
     * inventory, used to populate the sidebar's category checklist.
     */
    @Query("SELECT DISTINCT p.category FROM Product p ORDER BY p.category ASC")
    List<String> findDistinctCategories();
}
