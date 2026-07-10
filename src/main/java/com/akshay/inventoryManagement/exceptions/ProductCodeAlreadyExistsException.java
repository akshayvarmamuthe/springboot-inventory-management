package com.akshay.inventoryManagement.exceptions;


public class ProductCodeAlreadyExistsException extends RuntimeException{

    public ProductCodeAlreadyExistsException(String msg){
        super(msg);
    }

}

