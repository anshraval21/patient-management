package com.pm.patient_service.exception;

public class EmailAlreadyExistsException extends RuntimeException{

    public EmailAlreadyExistsException(String email){
        super("A patient with this email already exists: " + email);
    }
}
