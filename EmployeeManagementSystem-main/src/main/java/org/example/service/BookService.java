package org.example.service;

import org.example.customException.BookNotAvailableException;
import org.example.customException.DatabaseConnectionException;
import org.example.customException.IdDoesNotFoundException;
import org.example.customException.InvalidCredentialException;
import org.example.model.Book;
import org.example.model.BookStatus;

import java.sql.SQLException;
import java.util.List;

public interface BookService {
    void addBook(Book book) throws SQLException, DatabaseConnectionException, InvalidCredentialException;
    Book getBookById(int id) throws SQLException, IdDoesNotFoundException, DatabaseConnectionException, BookNotAvailableException, InvalidCredentialException;
    List<Book> getAllBooks() throws SQLException, DatabaseConnectionException, InvalidCredentialException;
    void deleteBook(int id) throws SQLException, IdDoesNotFoundException, DatabaseConnectionException, BookNotAvailableException;
    public void updateBookStatus(int id, BookStatus status) throws SQLException, DatabaseConnectionException, BookNotAvailableException, InvalidCredentialException;
}
