package com.akshay.inventoryManagement.repo;

import com.akshay.inventoryManagement.entity.Product;
import com.akshay.inventoryManagement.enums.ProductStatus;
import jakarta.validation.constraints.NotBlank;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;


public interface ProductRepository extends JpaRepository<Product,Long> {


    boolean existsByProductCode(@NotBlank String productCode);

    @Query(
            "select p from Product p where p.status='ACTIVE' and (lower(p.name) like concat('%',lower(:keyword),'%') " +
                    "or lower(p.category.name) like concat('%',lower(:keyword),'%') " +
                    "or lower(p.description) like concat('%',lower(:keyword),'%'))")
    Page<Product> findAllByKeyword(@Param("keyword") String keyword, Pageable pageable);

    Optional<Product> findByProductCodeAndStatus(String productCode, ProductStatus productStatus);

    Page<Product> findByStatus(ProductStatus productStatus, Pageable pageable);

    boolean existsBySupplierId(Long supplierId);

    boolean existsByCategoryId(Long categoryId);
}
