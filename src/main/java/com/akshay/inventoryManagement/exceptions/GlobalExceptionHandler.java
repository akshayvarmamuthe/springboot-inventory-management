package com.akshay.inventoryManagement.exceptions;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleInvalidException(MethodArgumentNotValidException me){
        Map<String,String> response=new LinkedHashMap<>();
        List<FieldError> errorList=me.getBindingResult().getFieldErrors();
        for(FieldError error:errorList){
            response.put(error.getField(),error.getDefaultMessage());
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(response);
    }



    @ExceptionHandler(ProductCodeAlreadyExistsException.class)
    public ResponseEntity<String> handleCodeException(ProductCodeAlreadyExistsException pe){
        return ResponseEntity.status(HttpStatus.CONFLICT)
                            .body(pe.getMessage());
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<String> handleProductException(ProductNotFoundException pe){

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(pe.getMessage());

    }


    @ExceptionHandler(InvalidSortFieldException.class)
    public ResponseEntity<String> handleSortFieldException(InvalidSortFieldException fe){

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(fe.getMessage());

    }


    @ExceptionHandler(InvalidDirectionException.class)
    public ResponseEntity<String> handleSortingException(InvalidDirectionException de){

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(de.getMessage());

    }



    @ExceptionHandler(CategoryNotFoundException.class)
    public ResponseEntity<String> handleCategoryException(CategoryNotFoundException ce){
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ce.getMessage());
    }

    @ExceptionHandler(CategoryAlreadyExistsException.class)
    public ResponseEntity<String> handleCategoryException(CategoryAlreadyExistsException ce){
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ce.getMessage());
    }



    @ExceptionHandler(SupplierNotFoundException.class)
    public ResponseEntity<String> handleSupplierException(SupplierNotFoundException se){
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(se.getMessage());
    }

    @ExceptionHandler(EMailAlreadyUsedException.class)
    public ResponseEntity<String> handleSupplierException(EMailAlreadyUsedException ee){
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ee.getMessage());
    }

    @ExceptionHandler(PhoneAlreadyUsedException.class)
    public ResponseEntity<String> handleSupplierException(PhoneAlreadyUsedException pe){

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(pe.getMessage());
    }


    @ExceptionHandler(InvalidQuantityException.class)
    public ResponseEntity<String> handleStockException(InvalidQuantityException ie){

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ie.getMessage());
    }

    @ExceptionHandler(StockInsufficientException.class)
    public ResponseEntity<String> handleStockException(StockInsufficientException se){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(se.getMessage());
    }

    @ExceptionHandler(InvalidDeletionException.class)
    public ResponseEntity<String> handleDeletionException(InvalidDeletionException de){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(de.getMessage());

    }

}
