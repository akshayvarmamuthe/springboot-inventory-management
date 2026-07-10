package com.akshay.inventoryManagement.mapper;

import com.akshay.inventoryManagement.dto.request.ProductRequestDTO;
import com.akshay.inventoryManagement.dto.request.ProductUpdateRequestDTO;
import com.akshay.inventoryManagement.dto.response.ProductResponseDTO;
import com.akshay.inventoryManagement.entity.Category;
import com.akshay.inventoryManagement.entity.Product;
import com.akshay.inventoryManagement.entity.Supplier;
import com.akshay.inventoryManagement.enums.ProductStatus;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public Product toEntity(ProductRequestDTO dto, Category category, Supplier supplier){

        return Product.builder()
                .productCode(dto.getProductCode())
                .name(dto.getName())
                .description(dto.getDescription())
                .price(dto.getPrice())
                .category(category)
                .supplier(supplier)
                .quantity(dto.getQuantity())
                .status(ProductStatus.ACTIVE)
                .build();
    }

    public ProductResponseDTO toResponseDTO(Product product){

        Category category=product.getCategory();
        Supplier supplier=product.getSupplier();

        return ProductResponseDTO.builder()
                .productCode(product.getProductCode())
                .name(product.getName())
                .price(product.getPrice())
                .description(product.getDescription())
                .categoryId(category.getId())
                .categoryName(category.getName())
                .supplierId(supplier.getId())
                .supplierName(supplier.getName())
                .quantity(product.getQuantity())
                .status(product.getStatus())
                .build();
    }

    public void toUpdatedEntity(Product exProduct,ProductUpdateRequestDTO dto,Category category,Supplier supplier){

       exProduct.setName(dto.getName());
       exProduct.setDescription(dto.getDescription());
       exProduct.setPrice(dto.getPrice());
       exProduct.setCategory(category);
       exProduct.setSupplier(supplier);
       exProduct.setStatus(dto.getStatus());
    }

}
