package com.akshay.inventoryManagement.repo;

import com.akshay.inventoryManagement.entity.Product;
import com.akshay.inventoryManagement.entity.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StockMovementRepository extends JpaRepository<StockMovement,Long> {
    List<StockMovement> findByProductOrderByCreatedAtDesc(Product product);
}
