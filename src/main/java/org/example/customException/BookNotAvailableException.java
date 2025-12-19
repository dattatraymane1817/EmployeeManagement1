package org.example.customException;

public class BookNotAvailableException extends  Exception{
     public BookNotAvailableException(String message){
        super(message);
    }
}
