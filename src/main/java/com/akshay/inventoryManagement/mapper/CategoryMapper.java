package com.akshay.inventoryManagement.mapper;

import com.akshay.inventoryManagement.dto.request.CategoryRequestDTO;
import com.akshay.inventoryManagement.dto.response.CategoryResponseDTO;
import com.akshay.inventoryManagement.entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryRequestDTO dto){

        return Category.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .build();

    }

    public CategoryResponseDTO toResponseDTO(Category category){

        return CategoryResponseDTO.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .build();

    }

    public void toUpdatedEntity(Category category,CategoryRequestDTO dto){

         category.setName(dto.getName());
         category.setDescription(dto.getDescription());
    }

}
