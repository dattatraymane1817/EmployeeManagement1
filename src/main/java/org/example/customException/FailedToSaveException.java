package org.example.customException;

public class FailedToSaveException extends Exception{
    public FailedToSaveException(String message){
        super(message);
    }
}
