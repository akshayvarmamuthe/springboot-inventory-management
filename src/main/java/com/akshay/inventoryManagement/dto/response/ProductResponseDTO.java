package com.akshay.inventoryManagement.dto.response;

import com.akshay.inventoryManagement.enums.ProductStatus;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Builder
@Getter
public class ProductResponseDTO {

    private String productCode;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer quantity;
    private Long categoryId;
    private String categoryName;
    private Long supplierId;
    private String supplierName;
    private ProductStatus status;
    //private String imagePath;

}
