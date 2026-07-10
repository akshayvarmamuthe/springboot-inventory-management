package com.akshay.inventoryManagement.dto.response;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class CategoryResponseDTO {

    private Long id;
    private String name;
    private String description;

}
