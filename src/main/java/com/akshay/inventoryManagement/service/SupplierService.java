package com.akshay.inventoryManagement.service;

import com.akshay.inventoryManagement.dto.request.SupplierRequestDTO;
import com.akshay.inventoryManagement.dto.response.SupplierResponseDTO;
import com.akshay.inventoryManagement.entity.Supplier;
import com.akshay.inventoryManagement.exceptions.EMailAlreadyUsedException;
import com.akshay.inventoryManagement.exceptions.InvalidDeletionException;
import com.akshay.inventoryManagement.exceptions.PhoneAlreadyUsedException;
import com.akshay.inventoryManagement.exceptions.SupplierNotFoundException;
import com.akshay.inventoryManagement.mapper.SupplierMapper;
import com.akshay.inventoryManagement.repo.ProductRepository;
import com.akshay.inventoryManagement.repo.SupplierRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SupplierService {

    private final SupplierRepository repo;
    private final SupplierMapper mapper;
    private final ProductRepository prodRepo;

    public SupplierResponseDTO createSupplier(SupplierRequestDTO dto){

        if(repo.existsByEmail(dto.getEmail())){
            throw new EMailAlreadyUsedException("This Email Is Already Used.");
        }
        if(repo.existsByPhone(dto.getPhone())){
            throw new PhoneAlreadyUsedException("This Phone Number Already Used.");
        }
        Supplier supplier= mapper.toEntity(dto);
        Supplier savedSupplier = repo.save(supplier);
        return mapper.toResponseDTO(savedSupplier);
    }


    public List<SupplierResponseDTO> getSuppliers(){

        List<Supplier> suppliers=repo.findAll();
        return suppliers.stream()
                .map(mapper::toResponseDTO)
                .toList();

    }

    public SupplierResponseDTO getSupplierById(Long supplierId){

        Supplier supplier=repo.findById(supplierId).orElseThrow(()->
                new SupplierNotFoundException("Supplier Not Found with ID "+supplierId));

        return mapper.toResponseDTO(supplier);

    }

    @Transactional
    public SupplierResponseDTO updateSupplier(Long supplierId,SupplierRequestDTO dto){

        Supplier supplier=repo.findById(supplierId).orElseThrow(()->
                new SupplierNotFoundException("Supplier Not Found with ID "+supplierId));

        mapper.toUpdatedEntity(supplier,dto);

        return mapper.toResponseDTO(supplier);

    }

    public void deleteSupplier(Long supplierId){

        Supplier supplier=repo.findById(supplierId).orElseThrow(()->
                new SupplierNotFoundException("Supplier Not Found with ID "+supplierId));

       if(prodRepo.existsBySupplierId(supplierId)){
           throw new InvalidDeletionException("Cannot delete Supplier with ID "+supplierId+" because it is still associated with products.");
       }

        repo.delete(supplier);

    }

}
