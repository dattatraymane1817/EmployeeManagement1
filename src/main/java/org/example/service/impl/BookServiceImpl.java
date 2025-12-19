package org.example.service.impl;

import org.example.customException.*;
import org.example.dao.BookDao;
import org.example.dao.impl.BookDaoImpl;
import org.example.model.Book;
import org.example.model.BookStatus;
import org.example.service.BookService;

import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class BookServiceImpl implements BookService {

    private final BookDao bookDao;

    public BookServiceImpl(BookDao bookDao) {
        this.bookDao = bookDao;
    }

    @Override
    public void addBook(Book book) throws SQLException, InvalidCredentialException, FailedToSaveException {
        if (book == null || book.getTitle() == null || book.getTitle().isEmpty() || book.getAuthor() == null || book.getAuthor().isEmpty() || book.getPublishYear() <= 0) {
            throw new InvalidCredentialException("Invalid book details");
        }

        bookDao.save(book);
    }

    @Override
    public Optional<Book> getBookById(int id) throws SQLException, IdDoesNotFoundException {
        Optional<Book> book = bookDao.findById(id);

        if (book.isEmpty())
            throw new IdDoesNotFoundException("Book with ID " + id + " not found");

        return book;
    }

    @Override
    public void updateBookStatus(int id, String status)
            throws SQLException, BookNotAvailableException, IdDoesNotFoundException {

        Optional<Book> bookOpt = bookDao.findById(id);

        if (bookOpt.isEmpty())
            throw new IdDoesNotFoundException("Book not found");

        BookStatus newStatus;
        try {
            newStatus = BookStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new BookNotAvailableException("Invalid book status");
        }

        bookDao.updateBookStatus(id, newStatus.name());
    }

    @Override
    public void deleteBook(int id)
            throws SQLException, IdDoesNotFoundException, BookAllreadyBorrowedException {

        Optional<Book> bookOpt = bookDao.findById(id);

        if (bookOpt.isEmpty())
            throw new IdDoesNotFoundException("Book not found");

        if (bookOpt.get().getStatus() == BookStatus.BORROWED)
            throw new BookAllreadyBorrowedException("Book is borrowed, cannot delete");

        bookDao.delete(id);
    }

    @Override
    public List<Book> getAllBooks() throws SQLException {
        List<Book> allBooks = bookDao.getAll();

        allBooks.sort(
                Comparator.comparing(Book::getAuthor)
                        .thenComparing(Book::getPublishYear)
                        .thenComparing(Book::getTitle)
                        .thenComparing(Book::getStatus)
        );

        return allBooks;
    }

    @Override
    public List<Book> findByTitle(String title) throws SQLException, BookNotAvailableException {
        List<Book> books = bookDao.findByTitle(title);

        if (books.isEmpty())
            throw new BookNotAvailableException("No books found with title: " + title);

        return books.stream()
                .filter(book -> book.getStatus() == BookStatus.AVAILABLE)
                .toList();
    }
}
