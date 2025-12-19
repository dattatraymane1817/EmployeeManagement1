package org.example.service;

import org.example.customException.*;
import org.example.model.Book;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface BookService {
    void addBook(Book book) throws SQLException, InvalidCredentialException, FailedToSaveException;
    Optional<Book> getBookById(int id)          throws  SQLException, IdDoesNotFoundException;
    void updateBookStatus(int id, String status)throws  SQLException, BookNotAvailableException, IdDoesNotFoundException;
    void deleteBook(int id) throws                      SQLException, IdDoesNotFoundException, BookAllreadyBorrowedException;
    List<Book> getAllBooks() throws                     SQLException;
    List<Book> findByTitle(String title) throws         SQLException, BookNotAvailableException;
}
