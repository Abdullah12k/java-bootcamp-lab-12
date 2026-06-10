package com.example.springseclab12.Api;

public class ApiException extends RuntimeException{
    public ApiException (String message){
        super(message);
    }
}
