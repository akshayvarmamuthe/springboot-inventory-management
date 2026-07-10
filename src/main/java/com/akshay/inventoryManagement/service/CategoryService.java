package com.akshay.inventoryManagement.service;


import com.akshay.inventoryManagement.dto.request.CategoryRequestDTO;
import com.akshay.inventoryManagement.dto.response.CategoryResponseDTO;
import com.akshay.inventoryManagement.entity.Category;
import com.akshay.inventoryManagement.exceptions.CategoryAlreadyExistsException;
import com.akshay.inventoryManagement.exceptions.CategoryNotFoundException;
import com.akshay.inventoryManagement.exceptions.InvalidDeletionException;
import com.akshay.inventoryManagement.mapper.CategoryMapper;
import com.akshay.inventoryManagement.repo.CategoryRepository;
import com.akshay.inventoryManagement.repo.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository repo;
    private final CategoryMapper mapper;
    private final ProductRepository prodRepo;

    public CategoryResponseDTO createCategory(CategoryRequestDTO dto){

        if(repo.existsByName(dto.getName())){
            throw new CategoryAlreadyExistsException("This Category is Already Available.");
        }
        Category category= mapper.toEntity(dto);
        Category savedCategory=repo.save(category);
        return mapper.toResponseDTO(savedCategory);
    }

    public List<CategoryResponseDTO> getCategories(){

        List<Category> categories= repo.findAll();
        return categories.stream()
                .map(mapper::toResponseDTO)
                .toList();

    }

    public CategoryResponseDTO getCategoryById(Long categoryId){

        Category category=repo.findById(categoryId).orElseThrow(()->
                new CategoryNotFoundException("Category not found for ID "+categoryId));

        return mapper.toResponseDTO(category);

    }

    @Transactional
    public CategoryResponseDTO updateCategory(Long categoryId,CategoryRequestDTO dto){

        Category category=repo.findById(categoryId).orElseThrow(()->
                new CategoryNotFoundException("Category not found for ID "+categoryId));

        mapper.toUpdatedEntity(category,dto);

        return mapper.toResponseDTO(category);
    }


    public void deleteCategory(Long categoryId){

        Category category=repo.findById(categoryId).orElseThrow(()->
                new CategoryNotFoundException("Category not found for ID "+categoryId));

        if(prodRepo.existsByCategoryId(categoryId)){
                throw new InvalidDeletionException("Cannot delete Category with ID "+categoryId+" because it is still associated with products.");
        }

        repo.delete(category);

    }

}
