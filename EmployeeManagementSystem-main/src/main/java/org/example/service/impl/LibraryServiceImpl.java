package org.example.service.impl;

import org.example.customException.InvalidCredentialException;
import org.example.dao.BookDao;
import org.example.dao.PersonBookDetailDao;
import org.example.dao.PersonDao;
import org.example.dao.impl.BookDaoImpl;
import org.example.dao.impl.PersonBookDetailDaoImpl;
import org.example.dao.impl.PersonDaoImpl;
import org.example.customException.IdDoesNotFoundException;
import org.example.model.BookStatus;
import org.example.service.LibraryService;

import java.sql.SQLException;

public class LibraryServiceImpl implements LibraryService {

    private BookDao bookDao = new BookDaoImpl();
    private PersonDao personDao = new PersonDaoImpl();
    private PersonBookDetailDao personBookDetailDao = new PersonBookDetailDaoImpl();
    @Override
    public void borrowBook(int personId, int bookId) throws SQLException, IdDoesNotFoundException, InvalidCredentialException {
        if (personDao.getById(personId) == null) {
            throw new IdDoesNotFoundException("Person not found!");
        }
        if (bookDao.getByIsbn(bookId) == null) {
            throw new IdDoesNotFoundException("Book not found!");
        }

        personBookDetailDao.borrowBook(new org.example.model.PersonBookDetail(personId, bookId, null, java.time.LocalDate.now()));
        bookDao.updateBookAvailability(bookId, BookStatus.BORROWED);

        System.out.println("Book issued successfully!");
    }

    @Override
    public void returnBook(int personId, int bookId) throws SQLException, IdDoesNotFoundException, InvalidCredentialException {
        if (personDao.getById(personId) == null) {
            throw new IdDoesNotFoundException("Person not found!");
        }
        if (bookDao.getByIsbn(bookId) == null) {
            throw new IdDoesNotFoundException("Book not found!");
        }

        personBookDetailDao.returnBook(personId, bookId);
        bookDao.updateBookAvailability(bookId, BookStatus.AVAILABLE);

        System.out.println("Book returned successfully!");
    }

    @Override
    public void showIssuedBooks(int personId, int bookId) throws SQLException, IdDoesNotFoundException, InvalidCredentialException {
        System.out.println("=== Issued Books Of Person ID " + personId + " ===");
        personBookDetailDao.isBookBorrowed(personId);
    }
}
