package com.akshay.inventoryManagement.exceptions;

public class PhoneAlreadyUsedException extends RuntimeException{

    public PhoneAlreadyUsedException(String msg){
        super(msg);
    }

}
