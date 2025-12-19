package org.example.dao;

import org.example.model.PersonBookDetail;

import java.sql.SQLException;
import java.util.List;

public interface PersonBookDetailDao {
    void borrowBook(PersonBookDetail detail) throws SQLException;
    void returnBook(int personId, int bookId) throws SQLException;
    boolean isBookBorrowed(int isbn) throws SQLException;
    PersonBookDetail getRecord(int personId, int isbn) throws SQLException;
    List<PersonBookDetail> getAllRecords() throws SQLException;
    void deleteRecord(int personId, int isbn) throws SQLException;
}
