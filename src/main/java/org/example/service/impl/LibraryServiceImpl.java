package org.example.service.impl;

import org.example.customException.BookAllreadyBorrowedException;
import org.example.customException.BookNotAvailableException;
import org.example.customException.IdDoesNotFoundException;
import org.example.dao.BookDao;
import org.example.dao.PersonBookDetailDao;
import org.example.dao.PersonDao;
import org.example.model.Book;
import org.example.model.BookStatus;
import org.example.model.Person;
import org.example.model.PersonBookDetail;
import org.example.service.LibraryService;

import java.sql.SQLException;

public class LibraryServiceImpl implements LibraryService {

    private final BookDao bookDao;
    private final PersonDao personDao;
    private final PersonBookDetailDao personBookDetailDao;

    public LibraryServiceImpl(BookDao bookDao, PersonDao personDao, PersonBookDetailDao personBookDetailDao) {
        this.bookDao = bookDao;
        this.personDao = personDao;
        this.personBookDetailDao = personBookDetailDao;
    }

    @Override
    public void borrowBook(int personId, int bookId)
            throws SQLException, IdDoesNotFoundException,
            BookAllreadyBorrowedException, BookNotAvailableException {

        //  Validate person
        Person person = personDao.findById(personId)
                .orElseThrow(() ->
                        new IdDoesNotFoundException("Person with ID " + personId + " not found"));

        // Validate book
        Book book = bookDao.findById(bookId)
                .orElseThrow(() ->
                        new IdDoesNotFoundException("Book with ID " + bookId + " not found"));

        //
        if (book.getStatus() == BookStatus.BORROWED) {
            throw new BookAllreadyBorrowedException("Book is already borrowed");
        }

        // Update book status
        bookDao.updateBookStatus(bookId, BookStatus.BORROWED.name());

        // Insert borrow record
        personBookDetailDao.borrowBook(
                new PersonBookDetail(personId, bookId)
        );
    }

    @Override
    public void returnBook(int personId, int bookId)
            throws SQLException, IdDoesNotFoundException {

        // ensure book exists
        bookDao.findById(bookId)
                .orElseThrow(() ->
                        new IdDoesNotFoundException("Book with ID " + bookId + " not found"));

        // update book status
        bookDao.updateBookStatus(bookId, BookStatus.AVAILABLE.name());

        // delete / update mapping
        personBookDetailDao.returnBook(personId, bookId);
    }
}
