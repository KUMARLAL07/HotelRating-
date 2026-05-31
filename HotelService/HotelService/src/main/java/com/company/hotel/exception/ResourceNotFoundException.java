package com.company.hotel.exception;

public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(){
        super("Resource Not Found !! ");
    }

    public ResourceNotFoundException(String masaage){
        super(masaage);
    }
}
