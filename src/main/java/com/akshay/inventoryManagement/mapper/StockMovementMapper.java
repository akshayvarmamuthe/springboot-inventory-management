package com.akshay.inventoryManagement.mapper;


import com.akshay.inventoryManagement.dto.response.StockMovementResponseDTO;
import com.akshay.inventoryManagement.entity.Product;
import com.akshay.inventoryManagement.entity.StockMovement;
import com.akshay.inventoryManagement.enums.MovementType;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;


@Component
public class StockMovementMapper {

    public StockMovement toStockMovement(Product product, MovementType type,int quantity){

        return StockMovement.builder()
                .product(product)
                .type(type)
                .createdAt(LocalDateTime.now())
                .quantity(quantity)
                .build();

    }

    public StockMovementResponseDTO toResponseDTO(StockMovement movement){

        return StockMovementResponseDTO.builder()
                .type(movement.getType())
                .quantity(movement.getQuantity())
                .createdAt(movement.getCreatedAt())
                .build();
    }

}
