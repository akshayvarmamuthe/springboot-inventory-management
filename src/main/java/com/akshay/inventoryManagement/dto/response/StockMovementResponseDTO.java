package com.akshay.inventoryManagement.dto.response;

import com.akshay.inventoryManagement.enums.MovementType;
import lombok.Builder;
import lombok.Getter;
import java.time.LocalDateTime;

@Getter
@Builder
public class StockMovementResponseDTO {

    private MovementType type;
    private int quantity;
    private LocalDateTime createdAt;

}
