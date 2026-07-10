package com.akshay.inventoryManagement.service;

import com.akshay.inventoryManagement.dto.request.ProductRequestDTO;
import com.akshay.inventoryManagement.dto.request.ProductUpdateRequestDTO;
import com.akshay.inventoryManagement.dto.response.ProductResponseDTO;
import com.akshay.inventoryManagement.entity.Category;
import com.akshay.inventoryManagement.entity.Product;
import com.akshay.inventoryManagement.entity.StockMovement;
import com.akshay.inventoryManagement.entity.Supplier;
import com.akshay.inventoryManagement.enums.MovementType;
import com.akshay.inventoryManagement.enums.ProductStatus;
import com.akshay.inventoryManagement.mapper.ProductMapper;
import com.akshay.inventoryManagement.repo.CategoryRepository;
import com.akshay.inventoryManagement.repo.ProductRepository;
import com.akshay.inventoryManagement.repo.StockMovementRepository;
import com.akshay.inventoryManagement.repo.SupplierRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.akshay.inventoryManagement.exceptions.*;
import java.time.LocalDateTime;
import java.util.*;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductService {

    private static final Set<String> allowedFields=new HashSet<>(Arrays.asList("name","price","productcode"));

    private final ProductRepository prodRepo;

    private final StockMovementRepository stockRepo;

    private final CategoryRepository catRepo;

    private final SupplierRepository supRepo;

    private final ProductMapper mapper;




    @Transactional
    public ProductResponseDTO createProduct(ProductRequestDTO dto){

        log.info("Product Creation Started  for product-code={}", dto.getProductCode());

        if(prodRepo.existsByProductCode(dto.getProductCode())){
            log.warn("Existing Product Code Found.");
             throw new ProductCodeAlreadyExistsException("Product Code Already Exists!");
        }

        Category category=catRepo.findById(dto.getCategoryId()).orElseThrow(()->
                new CategoryNotFoundException("No Such Category Found!"));

        Supplier supplier=supRepo.findById(dto.getSupplierId()).orElseThrow(()->
                new SupplierNotFoundException("Mentioned Supplier Not Found!"));

        Product product=mapper.toEntity(dto,category,supplier);

        Product savedProduct=prodRepo.save(product);
        log.info("Product Saved. product-code={} product-name={}", savedProduct.getProductCode(), savedProduct.getName());

        StockMovement movement=StockMovement.builder()
                .product(savedProduct)
                .type(MovementType.PURCHASE)
                .quantity(product.getQuantity())
                .createdAt(LocalDateTime.now())
                .build();
        stockRepo.save(movement);
        log.info("Stock Movement Created for product-code={} as type={} with quantity={}",savedProduct.getProductCode(), movement.getType(), movement.getQuantity());
        log.info("Product Creation Completed for product-code={}",savedProduct.getProductCode());
        return mapper.toResponseDTO(savedProduct);

    }

    public ProductResponseDTO getByProductCode(String productCode){

        Product receivedProduct=prodRepo.findByProductCodeAndStatus(productCode, ProductStatus.ACTIVE).orElseThrow(()->
                new ProductNotFoundException("Product Does Not Exist."));

        return mapper.toResponseDTO(receivedProduct);

    }

    public Page<ProductResponseDTO> getProductsByPage(int page, int size, String sort, String direction){
        Sort.Direction dir;
        sort=sort.toLowerCase(Locale.ROOT);
        if(!allowedFields.contains(sort)){
            throw new InvalidSortFieldException("Invalid Sort Field. Use One of These: "+allowedFields);
        }
        try {
            dir=Sort.Direction.fromString(direction);
        }
        catch (IllegalArgumentException ie) {
            throw new InvalidDirectionException("Invalid Direction to Sort. Use \"asc\" or \"desc\".");
        }
        Pageable pageable=PageRequest.of(page, size,Sort.by(dir,sort));
        Page<Product> products= prodRepo.findByStatus(ProductStatus.ACTIVE,pageable);
        return products.map(mapper::toResponseDTO);
    }

    public Page<ProductResponseDTO> getProductsByKeyword(String keyword,int page,int size){

        Pageable pageable=PageRequest.of(page,size);
        Page<Product> products=prodRepo.findAllByKeyword(keyword,pageable);
        return products.map(mapper::toResponseDTO);
    }


    public ProductResponseDTO updateProduct(String productCode,ProductUpdateRequestDTO dto){

        Product exProduct=prodRepo.findByProductCodeAndStatus(productCode,ProductStatus.ACTIVE).orElseThrow(()->
                new ProductNotFoundException("Product Does Not Exist."));

        Category category=catRepo.findById(dto.getCategoryId()).orElseThrow(()->
                new CategoryNotFoundException("No Such Category Found!"));
        Supplier supplier=supRepo.findById(dto.getSupplierId()).orElseThrow(()->
                new SupplierNotFoundException("Mentioned Supplier Not Found!"));

        mapper.toUpdatedEntity(exProduct,dto,category,supplier);

        Product uppdatedProduct= prodRepo.save(exProduct);

        return mapper.toResponseDTO(uppdatedProduct);

    }

    public void deleteProduct(String productCode){

        Product product=prodRepo.findByProductCodeAndStatus(productCode,ProductStatus.ACTIVE).orElseThrow(()->
                new ProductNotFoundException("This Product Does not Exist."));

        product.setStatus(ProductStatus.DISCONTINUED);

        prodRepo.save(product);

    }

}
