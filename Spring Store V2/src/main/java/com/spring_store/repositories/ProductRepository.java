package com.spring_store.repositories;

import com.spring_store.entities.Product;
import jakarta.persistence.Entity;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {
    @Modifying
    @Query("update Product p set p.price = :price where p.category.id = :categoryId")
    int updatePriceByCategory(@Param("price") BigDecimal price, @Param("categoryId") byte categoryId);

    @Query("select p from Product p where lower(p.name) like lower(concat('%', :name, '%')) " +
            "and (:minPrice is null or p.price >= :minPrice) " +
            "and (:maxPrice is null or p.price <= :maxPrice)")
    List<Product> findProductsByCriteria(@Param("name") String name,
                                         @Param("minPrice") BigDecimal minPrice,
                                         @Param("maxPrice") BigDecimal maxPrice);
    @EntityGraph(attributePaths = "category")
    List<Product> findByCategory_Id(byte categoryId);

    @EntityGraph(attributePaths = "category")
    @Query("SELECT p FROM Product p ")
    List<Product> findAllWithCategory();
}
