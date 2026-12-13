package com.example.demo.exceptions;

public class DuplicateEmailException extends Exception {


    public DuplicateEmailException(String message) {
        super(message);
    }
}
