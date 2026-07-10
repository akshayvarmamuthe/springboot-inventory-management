package com.akshay.inventoryManagement.service;


import com.akshay.inventoryManagement.dto.response.ProductResponseDTO;
import com.akshay.inventoryManagement.dto.response.StockMovementResponseDTO;
import com.akshay.inventoryManagement.entity.Product;
import com.akshay.inventoryManagement.entity.StockMovement;
import com.akshay.inventoryManagement.enums.MovementType;
import com.akshay.inventoryManagement.enums.ProductStatus;
import com.akshay.inventoryManagement.exceptions.InvalidQuantityException;
import com.akshay.inventoryManagement.exceptions.ProductNotFoundException;
import com.akshay.inventoryManagement.exceptions.StockInsufficientException;
import com.akshay.inventoryManagement.mapper.ProductMapper;
import com.akshay.inventoryManagement.mapper.StockMovementMapper;
import com.akshay.inventoryManagement.repo.ProductRepository;
import com.akshay.inventoryManagement.repo.StockMovementRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StockMovementService {

    private final ProductRepository prodRepo;
    private final StockMovementRepository stockRepo;
    private final ProductMapper productMapper;
    private final StockMovementMapper movementMapper;

    public List<StockMovementResponseDTO> getStockMovements(String productCode){

        Product product=prodRepo.findByProductCodeAndStatus(productCode,ProductStatus.ACTIVE).orElseThrow(()->
                new ProductNotFoundException("This Product Does not Exist"));

        List<StockMovement> movements=stockRepo.findByProductOrderByCreatedAtDesc(product);

        return movements.stream()
                    .map(movementMapper::toResponseDTO)
                    .toList();

    }

    @Transactional
    public ProductResponseDTO purchaseStock(String productCode,int purchasedQuantity){

        if(purchasedQuantity<=0) throw new InvalidQuantityException("Quantity must be greater than 0");

        Product product=prodRepo.findByProductCodeAndStatus(productCode, ProductStatus.ACTIVE).orElseThrow(()->
                new ProductNotFoundException("This Product Does Not Exist"));

        product.setQuantity(product.getQuantity()+purchasedQuantity);
        StockMovement movement=movementMapper.toStockMovement(product,MovementType.PURCHASE,purchasedQuantity);
        stockRepo.save(movement);

        return productMapper.toResponseDTO(product);

    }

    @Transactional
    public ProductResponseDTO saleStock(String productCode,int saleQuantity){


        Product product=prodRepo.findByProductCodeAndStatus(productCode,ProductStatus.ACTIVE).orElseThrow(()->
                new ProductNotFoundException("This Product Does not Exist!"));

        if(saleQuantity<=0) throw new InvalidQuantityException("Quantity must be greater than 0");

        if(saleQuantity>product.getQuantity()){
            throw new StockInsufficientException("Insufficient Stock. Only "+product.getQuantity()+" Available.");
        }

        product.setQuantity(product.getQuantity()-saleQuantity);

        StockMovement movement=movementMapper.toStockMovement(product,MovementType.SALE,saleQuantity);

        stockRepo.save(movement);

        return productMapper.toResponseDTO(product);

    }

    @Transactional
    public ProductResponseDTO returnStock(String productCode,int returnQuantity){

        if(returnQuantity<=0) throw new InvalidQuantityException("Quantity must be greater than 0");

        Product product=prodRepo.findByProductCodeAndStatus(productCode,ProductStatus.ACTIVE).orElseThrow(()->
                new ProductNotFoundException("This Product Does Not Exist."));

        product.setQuantity(product.getQuantity()+returnQuantity);

        StockMovement movement=movementMapper.toStockMovement(product,MovementType.RETURN,returnQuantity);
        stockRepo.save(movement);

        return productMapper.toResponseDTO(product);
    }


    @Transactional
    public ProductResponseDTO damagedStock(String productCode,int damagedQuantity){


        Product product=prodRepo.findByProductCodeAndStatus(productCode,ProductStatus.ACTIVE).orElseThrow(()->
                new ProductNotFoundException("This Product Does not Exist!"));

        if(damagedQuantity<=0) throw new InvalidQuantityException("Quantity must be greater than 0");

        if(damagedQuantity>product.getQuantity()){
            throw new StockInsufficientException("Insufficient Stock. Only "+product.getQuantity()+" Available.");
        }

        product.setQuantity(product.getQuantity()-damagedQuantity);

        StockMovement movement=movementMapper.toStockMovement(product,MovementType.DAMAGED,damagedQuantity);

        stockRepo.save(movement);

        return productMapper.toResponseDTO(product);

    }

    @Transactional
    public ProductResponseDTO increaseStock(String productCode,int increaseBy){

        if(increaseBy<=0) throw new InvalidQuantityException("Quantity must be greater than 0");

        Product product=prodRepo.findByProductCodeAndStatus(productCode,ProductStatus.ACTIVE).orElseThrow(()->
                new ProductNotFoundException("This Product Does not Exist!"));

        product.setQuantity(product.getQuantity()+increaseBy);

        StockMovement movement=movementMapper.toStockMovement(product,MovementType.ADJUSTMENT_INCREASE,increaseBy);
        stockRepo.save(movement);

        return productMapper.toResponseDTO(product);

    }

    @Transactional
    public ProductResponseDTO decreaseStock(String productCode,int decreaseBy){

        if(decreaseBy<=0) throw new InvalidQuantityException("Quantity must be greater than 0");

        Product product=prodRepo.findByProductCodeAndStatus(productCode,ProductStatus.ACTIVE).orElseThrow(()->
                new ProductNotFoundException("This Product Does not Exist!"));
        if(decreaseBy>product.getQuantity()){
            throw new StockInsufficientException("Insufficient Stock. Only "+product.getQuantity()+" Available.");
        }

        product.setQuantity(product.getQuantity()-decreaseBy);

        StockMovement movement=movementMapper.toStockMovement(product,MovementType.ADJUSTMENT_DECREASE,decreaseBy);
        stockRepo.save(movement);

        return productMapper.toResponseDTO(product);

    }

}
