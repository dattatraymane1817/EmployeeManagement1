package org.example.customException;

public class DatabaseException extends Exception{
    public DatabaseException(String message){
        super(message);
    }
}
