package com.akshay.inventoryManagement.dto.response;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class SupplierResponseDTO {

    private Long id;

    private String name;

    private String email;

    private String phone;

    private String address;

}
