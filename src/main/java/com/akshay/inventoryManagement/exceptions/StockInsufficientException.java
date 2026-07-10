package com.akshay.inventoryManagement.exceptions;

import com.akshay.inventoryManagement.repo.StockMovementRepository;

public class StockInsufficientException extends RuntimeException{

    public StockInsufficientException(String msg){
        super(msg);
    }
}
