package com.akshay.inventoryManagement.repo;

import com.akshay.inventoryManagement.entity.Supplier;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepository extends JpaRepository<Supplier,Long> {
    boolean existsByEmail(@Email @NotBlank String email);

    boolean existsByPhone(@Pattern(regexp = "^[6-9]\\d{9}$") @NotBlank String phone);
}
