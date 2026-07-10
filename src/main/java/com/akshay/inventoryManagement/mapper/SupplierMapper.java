package com.akshay.inventoryManagement.mapper;

import com.akshay.inventoryManagement.dto.request.SupplierRequestDTO;
import com.akshay.inventoryManagement.dto.response.SupplierResponseDTO;
import com.akshay.inventoryManagement.entity.Supplier;
import org.springframework.stereotype.Component;

@Component
public class SupplierMapper {

    public Supplier toEntity(SupplierRequestDTO dto){

        return Supplier.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .phone(dto.getPhone())
                .address(dto.getAddress())
                .build();
    }

    public SupplierResponseDTO toResponseDTO(Supplier supplier){

        return SupplierResponseDTO.builder()
                .id(supplier.getId())
                .name(supplier.getName())
                .email(supplier.getEmail())
                .phone(supplier.getPhone())
                .address(supplier.getAddress())
                .build();
    }

    public void toUpdatedEntity(Supplier supplier, SupplierRequestDTO dto){

        supplier.setName(dto.getName());
        supplier.setEmail(dto.getEmail());
        supplier.setPhone(dto.getPhone());
        supplier.setAddress(dto.getAddress());

    }

}
