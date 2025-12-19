package org.example.dao.impl;

import org.example.customException.InvalidCredentialException;
import org.example.dao.PersonBookDetailDao;
import org.example.model.PersonBookDetail;
import org.example.util.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class PersonBookDetailDaoImpl implements PersonBookDetailDao {

    @Override
    public void borrowBook(PersonBookDetail detail) throws SQLException, InvalidCredentialException {
        String sql = "INSERT INTO PersonBookDetail(personIdentity, isbn, borrowedDate) VALUES (?, ?, ?)";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, detail.getPersonId());
            ps.setInt(2, detail.getIsbn());
            ps.setDate(3, java.sql.Date.valueOf(LocalDate.now())); // borrow date = today
            ps.executeUpdate();
        }
    }

    @Override
    public void returnBook(int personId, int isbn) throws SQLException {
        String sql = "UPDATE PersonBookDetail SET returnedDate=? WHERE personIdentity=? AND isbn=? AND returnedDate IS NULL";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, java.sql.Date.valueOf(LocalDate.now())); // returned date = today
            ps.setInt(2, personId);
            ps.setInt(3, isbn);
            ps.executeUpdate();
        } catch (InvalidCredentialException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean isBookBorrowed(int isbn) throws SQLException, InvalidCredentialException {
        String sql = "SELECT * FROM PersonBookDetail WHERE isbn=? AND returnedDate IS NULL";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, isbn);
            ResultSet rs = ps.executeQuery();
            return rs.next(); // if record exists and returnedDate is NULL => book is borrowed
        }
    }
}
