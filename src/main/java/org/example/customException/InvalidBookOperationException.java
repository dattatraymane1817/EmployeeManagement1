package org.example.customException;

public class InvalidBookOperationException extends Exception {
    public InvalidBookOperationException(String message){
        super(message);
    }
}
