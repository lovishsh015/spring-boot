package com.venom.http_request_demo.exception;

public class ContentNotFoundException extends RuntimeException {
    public ContentNotFoundException(String message){
        super(message);
    }
}
