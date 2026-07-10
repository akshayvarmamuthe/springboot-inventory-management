package com.akshay.inventoryManagement.exceptions;

public class EMailAlreadyUsedException extends RuntimeException{

    public EMailAlreadyUsedException(String msg){
        super(msg);
    }

}
