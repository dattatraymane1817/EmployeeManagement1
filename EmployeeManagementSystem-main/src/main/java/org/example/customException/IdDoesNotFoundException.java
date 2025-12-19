package org.example.customException;

public class IdDoesNotFoundException extends Exception{
    public IdDoesNotFoundException(String message){
        super(message);
    }
}
