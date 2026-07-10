package com.akshay.inventoryManagement.controller;

import com.akshay.inventoryManagement.dto.response.ProductResponseDTO;
import com.akshay.inventoryManagement.dto.response.StockMovementResponseDTO;
import com.akshay.inventoryManagement.service.StockMovementService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products/{productCode}")
@RequiredArgsConstructor
@Validated
@Tag(name = "Products",description = "Operations related to Inventory Stock Movements")
public class    StockMovementController {

    private final StockMovementService service;


    @GetMapping("/movements")
    @Operation(summary = "View Stock Movements",description = "See History of Stock in the Inventory")
    public ResponseEntity<List<StockMovementResponseDTO>> getStockMovements(@NotBlank @PathVariable String productCode){

        return ResponseEntity.status(HttpStatus.OK)
                .body(service.getStockMovements(productCode));

    }


    @PostMapping("/purchase")
    @Operation(summary = "Purchased Stock Entry",description = "Update Stock after Purchase")
    public ResponseEntity<ProductResponseDTO> purchaseStock(@NotBlank @PathVariable String productCode,@RequestParam int purchasedQuantity){

        return ResponseEntity.status(HttpStatus.OK)
                .body(service.purchaseStock(productCode,purchasedQuantity));

    }

    @PostMapping("/sale")
    @Operation(summary = "Sale Stock Entry",description = "Update Stock after Sale")
    public ResponseEntity<ProductResponseDTO> saleStock(@NotBlank @PathVariable String productCode, @RequestParam int saleQuantity){

        return ResponseEntity.status(HttpStatus.OK)
        .body(service.saleStock(productCode,saleQuantity));

    }

    @PostMapping("/return")
    @Operation(summary = "Return Stock Entry",description = "Update Stock after Return")
    public ResponseEntity<ProductResponseDTO> returnStock(@NotBlank @PathVariable String productCode,@RequestParam int returnQuantity){

        return ResponseEntity.status(HttpStatus.OK)
                .body(service.returnStock(productCode,returnQuantity));

    }

    @PostMapping("/damage")
    @Operation(summary = "Damage Stock Entry",description = "Update Stock after Damage")
    public ResponseEntity<ProductResponseDTO> damagedStock(@NotBlank @PathVariable String productCode,@RequestParam int damagedQuantity){

        return ResponseEntity.status(HttpStatus.OK)
                .body(service.damagedStock(productCode,damagedQuantity));

    }

    @PostMapping("/adjustment/increase")
    @Operation(summary = "Adjust Increase Stock Entry",description = "Update Stock after Adjustment")
    public ResponseEntity<ProductResponseDTO> increaseStock(@NotBlank @PathVariable String productCode,@RequestParam int increaseBy){

        return ResponseEntity.status(HttpStatus.OK)
                .body(service.increaseStock(productCode,increaseBy));

    }

    @PostMapping("/adjustment/decrease")
    @ApiResponse()
    @Operation(summary = "Adjust Decrease Stock Entry",description = "Update Stock after Adjustment")
    public ResponseEntity<ProductResponseDTO> decreaseStock(@NotBlank @PathVariable String productCode,@RequestParam int decreaseBy){

        return ResponseEntity.status(HttpStatus.OK)
                .body(service.decreaseStock(productCode,decreaseBy));

    }

}
