package org.example.dao;

import org.example.customException.InvalidCredentialException;
import org.example.model.Book;
import org.example.model.BookStatus;
import java.sql.SQLException;
import java.util.List;

public interface BookDao {
    void addBook(Book book) throws SQLException, InvalidCredentialException;
    Book getByIsbn(int isbn) throws SQLException, InvalidCredentialException;
    void updateBookAvailability(int isbn, BookStatus status) throws SQLException, InvalidCredentialException;
    void deleteBook(int isbn) throws SQLException;
    List<Book> getAllBooks() throws SQLException, InvalidCredentialException;
}
