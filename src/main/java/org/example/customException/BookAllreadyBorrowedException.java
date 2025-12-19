package org.example.customException;

public class BookAllreadyBorrowedException extends Exception{
    public BookAllreadyBorrowedException(String message){
        super(message);
    }
}
