package org.example.service;

import org.example.customException.BookAllreadyBorrowedException;
import org.example.customException.BookNotAvailableException;
import org.example.customException.IdDoesNotFoundException;

import java.sql.SQLException;

public interface LibraryService {
    void borrowBook(int personId, int bookId) throws SQLException, IdDoesNotFoundException, BookAllreadyBorrowedException, BookNotAvailableException;
    void returnBook(int personId, int bookId) throws SQLException, IdDoesNotFoundException;
}
