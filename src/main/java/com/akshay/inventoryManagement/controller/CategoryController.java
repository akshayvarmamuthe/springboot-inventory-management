package com.akshay.inventoryManagement.controller;


import com.akshay.inventoryManagement.dto.request.CategoryRequestDTO;
import com.akshay.inventoryManagement.dto.response.CategoryResponseDTO;
import com.akshay.inventoryManagement.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
@RequiredArgsConstructor
@Tag(name = "Categories",description = "Operations related to Category Management")
public class CategoryController {

    private final CategoryService service;

    @PostMapping
    @Operation(summary = "Create New Category",description = "Create a New Category with following Details")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Category Created Successfully."),
            @ApiResponse(responseCode = "409", description = "Category Already Exists"),
            @ApiResponse(responseCode = "400", description = "Invalid Request Data")
    })
    public ResponseEntity<CategoryResponseDTO> createCategory(@Valid @RequestBody CategoryRequestDTO dto){

        return ResponseEntity.status(HttpStatus.CREATED)
                    .body(service.createCategory(dto));

    }

    @GetMapping
    @Operation(summary = "Retrieve ALL Categories", description = "Get a List of Categories with Details")
    public ResponseEntity<List<CategoryResponseDTO>> getCategories(){

        return ResponseEntity.ok(service.getCategories());

    }

    @GetMapping("/{categoryId}")
    @Operation(summary = "Retrieve a Category",description = "Use Category-ID to fetch required Category")
    public ResponseEntity<CategoryResponseDTO> getCategoryById(@PathVariable Long categoryId){

        return ResponseEntity.ok(service.getCategoryById(categoryId));

    }

    @PutMapping("/{categoryId}")
    @Operation(summary = "Update Category Details",description = "Use Category-ID to Update Category Details")
    public ResponseEntity<CategoryResponseDTO> updateCategory(@PathVariable Long categoryId,@Valid @RequestBody CategoryRequestDTO dto){

        return ResponseEntity.ok(service.updateCategory(categoryId,dto));

    }

    @DeleteMapping("/{categoryId}")
    @Operation(summary = "Remove a Category",description = "Use Category-ID to Remove the Category")
    public ResponseEntity<String> deleteCategory(@PathVariable Long categoryId){

        service.deleteCategory(categoryId);
        return ResponseEntity.ok("Category with ID "+categoryId+" DELETED Successfully.");
    }

}
