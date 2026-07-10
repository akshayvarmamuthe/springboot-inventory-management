package com.akshay.inventoryManagement.controller;

import com.akshay.inventoryManagement.dto.request.SupplierRequestDTO;
import com.akshay.inventoryManagement.dto.response.SupplierResponseDTO;
import com.akshay.inventoryManagement.service.SupplierService;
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
@RequestMapping("/suppliers")
@RequiredArgsConstructor
@Tag(name = "Suppliers",description = "Operations related to Supplier Management")
public class SupplierController {

    private final SupplierService service;

    @PostMapping
    @Operation(summary = "Create New Supplier",description = "Create a New Supplier with following Details")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Category Created Successfully."),
            @ApiResponse(responseCode = "409", description = "Category Already Exists"),
            @ApiResponse(responseCode = "400", description = "Invalid Request Data")
    })
    public ResponseEntity<SupplierResponseDTO> createSupplier(@Valid @RequestBody SupplierRequestDTO dto){

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.createSupplier(dto));

    }

    @GetMapping
    @Operation(summary = "Retrieve ALL Suppliers", description = "Get a List of Suppliers with Details")
    public ResponseEntity<List<SupplierResponseDTO>> getSuppliers(){

        return ResponseEntity.ok(service.getSuppliers());

    }

    @GetMapping("/{supplierId}")
    @Operation(summary = "Retrieve a Supplier",description = "Use Supplier-ID to fetch required Supplier")
    public ResponseEntity<SupplierResponseDTO> getSupplierById(@PathVariable Long supplierId){

        return ResponseEntity.ok(service.getSupplierById(supplierId));

    }

    @PutMapping("/{supplierId}")
    @Operation(summary = "Update Supplier Details",description = "Use Supplier-ID to Update Supplier Details")
    public ResponseEntity<SupplierResponseDTO> updateSupplier(@PathVariable Long supplierId,@Valid @RequestBody SupplierRequestDTO dto){

        return ResponseEntity.ok(service.updateSupplier(supplierId,dto));
    }

    @DeleteMapping("/{supplierId}")
    @Operation(summary = "Remove a Supplier",description = "Use Supplier-ID to Remove the Supplier")
    public ResponseEntity<String> deleteSupplier(@PathVariable  Long supplierId){

        service.deleteSupplier(supplierId);
        return ResponseEntity.ok("Supplier with ID "+supplierId+" DELETED Successfully.");
    }

}
