package com.akshay.inventoryManagement.exceptions;

public class CategoryAlreadyExistsException extends RuntimeException{

    public CategoryAlreadyExistsException(String msg){
        super(msg);
    }

}
