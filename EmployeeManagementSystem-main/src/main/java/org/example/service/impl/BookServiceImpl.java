package org.example.service.impl;

import org.example.customException.BookNotAvailableException;
import org.example.customException.DatabaseConnectionException;
import org.example.customException.IdDoesNotFoundException;
import org.example.customException.InvalidCredentialException;
import org.example.model.Book;
import org.example.model.BookStatus;
import org.example.dao.BookDao;
import org.example.dao.impl.BookDaoImpl;
import org.example.service.BookService;

import java.sql.SQLException;
import java.util.List;

public class BookServiceImpl implements BookService {

    private final BookDao bookDao = new BookDaoImpl();

    @Override
    public void addBook(Book book) throws SQLException, DatabaseConnectionException, InvalidCredentialException {
        bookDao.addBook(book);
    }

    @Override
    public Book getBookById(int id) throws SQLException, IdDoesNotFoundException, DatabaseConnectionException, BookNotAvailableException, InvalidCredentialException {
        Book book = bookDao.getByIsbn(id);
        if (book == null) throw new IdDoesNotFoundException("Book with ID " + id + " not found.");
        return book;
    }

    @Override
    public void updateBookStatus(int id, BookStatus status) throws SQLException, DatabaseConnectionException, BookNotAvailableException, InvalidCredentialException {
        bookDao.updateBookAvailability(id, status);
    }

    @Override
    public void deleteBook(int id) throws SQLException, IdDoesNotFoundException, DatabaseConnectionException, BookNotAvailableException {
        bookDao.deleteBook(id);
    }

    @Override
    public List<Book> getAllBooks() throws SQLException, DatabaseConnectionException, InvalidCredentialException {
        return bookDao.getAllBooks();
    }
}
