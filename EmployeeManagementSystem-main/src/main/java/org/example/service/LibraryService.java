package org.example.service;

import org.example.customException.IdDoesNotFoundException;
import org.example.customException.InvalidCredentialException;

import java.sql.SQLException;

public interface LibraryService {

    void borrowBook(int personId, int bookId) throws SQLException, IdDoesNotFoundException, InvalidCredentialException;

    void returnBook(int personId, int bookId) throws SQLException, IdDoesNotFoundException, InvalidCredentialException;

    public void showIssuedBooks(int personId, int issueBid) throws SQLException, IdDoesNotFoundException, InvalidCredentialException;
}
