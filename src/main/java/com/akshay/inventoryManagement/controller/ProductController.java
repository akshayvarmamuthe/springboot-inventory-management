package com.akshay.inventoryManagement.controller;

import com.akshay.inventoryManagement.dto.request.ProductRequestDTO;
import com.akshay.inventoryManagement.dto.request.ProductUpdateRequestDTO;
import com.akshay.inventoryManagement.dto.response.ProductResponseDTO;
import com.akshay.inventoryManagement.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
@Validated
@Tag(name = "Products",description = "Operations related to Product Management")
public class ProductController {

    private final ProductService service;

    @PostMapping
    @Operation(summary = "Create New Product",description = "Create a New Product with following Details")
    @ApiResponses ({
        @ApiResponse(responseCode = "201", description = "Product Created Successfully."),
        @ApiResponse(responseCode = "409", description = "Product Code Already Exists."),
        @ApiResponse(responseCode = "400", description = "Invalid Request Data"),
        @ApiResponse(responseCode = "404", description = "Category or Supplier NOT FOUND")
    })
    public ResponseEntity<ProductResponseDTO> createProduct(@Valid @RequestBody ProductRequestDTO dto){

        return ResponseEntity.status(HttpStatus.CREATED)
                            .body(service.createProduct(dto));

    }

    @GetMapping("/{productCode}")
    @Operation(summary = "Retrieve a Product",description = "Use Product-Code to fetch required Product")
    public ResponseEntity<ProductResponseDTO> getByProductCode(@NotBlank @PathVariable String productCode){

        return ResponseEntity.status(HttpStatus.OK)
                .body(service.getByProductCode(productCode));

    }

    @GetMapping
    @Operation(summary = "Retrieve ALL Products",description = "Get All Products In Pages")
    public ResponseEntity<Page<ProductResponseDTO>> getProductPages(@RequestParam(defaultValue = "0") int page,
                                                                    @RequestParam(defaultValue = "10") int size,
                                                                    @RequestParam(defaultValue = "name") String sort,
                                                                    @RequestParam(defaultValue = "asc") String direction){

        return ResponseEntity.status(HttpStatus.OK)
                .body(service.getProductsByPage(page, size,sort,direction));

    }

    @GetMapping("/search")
    @Operation(summary = "Search for Product",description = "Search using a keyword of Product-Name or Category")
    public ResponseEntity<Page<ProductResponseDTO>> getProductsByKeyword(@RequestParam String keyword,
                                                                         @RequestParam(defaultValue = "0") int page,
                                                                         @RequestParam(defaultValue = "5") int size){

        return ResponseEntity.status(HttpStatus.OK)
                .body(service.getProductsByKeyword(keyword,page,size));

    }


    @PutMapping("/{productCode}")
    @Operation(summary = "Update Product Details",description = "Use Product-Code to Update Product Details")
    public ResponseEntity<ProductResponseDTO> updateProduct(@NotBlank @PathVariable String productCode,
                                                            @Valid @RequestBody ProductUpdateRequestDTO dto){

        return ResponseEntity.status(HttpStatus.OK)
                .body(service.updateProduct(productCode,dto));
    }

    @DeleteMapping("/{productCode}")
    @Operation(summary = "Delete a Product",description = "Use Product-Code to DISCONTINUE the Product")
    public ResponseEntity<String> deleteProduct(@NotBlank @PathVariable String productCode){

        service.deleteProduct(productCode);
        return ResponseEntity.status(HttpStatus.OK)
                .body("Product has been Discontinued Successfully.");
    }

}
