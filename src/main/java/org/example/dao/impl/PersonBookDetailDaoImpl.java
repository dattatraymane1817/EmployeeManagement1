package org.example.dao.impl;

import org.example.dao.PersonBookDetailDao;
import org.example.model.PersonBookDetail;
import org.example.util.DbConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class PersonBookDetailDaoImpl implements PersonBookDetailDao {
    Logger logger;
    public PersonBookDetailDaoImpl(Connection connection) {
        logger = LoggerFactory.getLogger(PersonBookDetailDaoImpl.class);
    }

    @Override
    public void borrowBook(PersonBookDetail detail) throws SQLException {
        String sql = "INSERT INTO person_book_detail(personid, isbn, borroweddate) VALUES (?, ?, ?)";

        Connection con = DbConnection.getConnection();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, detail.getPersonId());
            ps.setInt(2, detail.getIsbn());
            ps.setDate(3, Date.valueOf(detail.getBorrowedDate()));
            ps.executeUpdate();

        }
    }

    @Override
    public void returnBook(int personId, int isbn) throws SQLException {

        String selectSql = "SELECT borroweddate FROM person_book_detail WHERE personId = ? AND isbn = ?";
        String updateSql = "UPDATE person_book_detail SET returneddate = ?, fine = ? WHERE personId = ? AND isbn = ?";

        Connection con = DbConnection.getConnection();

        LocalDate borrowed;

        //  FETCH BORROWED DATE
        try (PreparedStatement ps = con.prepareStatement(selectSql)) {
            ps.setInt(1, personId);
            ps.setInt(2, isbn);

            ResultSet rs = ps.executeQuery();
            if (!rs.next()) {
                logger.error("No record found.");
                return;
            }

            borrowed = rs.getDate("borroweddate").toLocalDate();
        }

        // SET RETURNED DATE
        LocalDate returned = LocalDate.now();

        //  CALCULATE FINE
        long days = ChronoUnit.DAYS.between(borrowed, returned);

        int fine = 0;
        if (days > 30) {
            fine = (int) ((days - 30) * 10); // 10 per extra day will be fined
        }

        //  UPDATE RETURNED DATE and FINE
        try (PreparedStatement ps = con.prepareStatement(updateSql)) {
            ps.setDate(1, Date.valueOf(returned));
            ps.setInt(2, fine);
            ps.setInt(3, personId);
            ps.setInt(4, isbn);
            ps.executeUpdate();
        }

        System.out.println("Book returned. Fine: " + fine);
    }

    @Override
    public boolean isBookBorrowed(int isbn) throws SQLException {
        String sql = "SELECT * FROM person_book_detail WHERE isbn = ? AND returneddate IS NULL";

        Connection con = DbConnection.getConnection();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, isbn);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        }
    }

    @Override
    public PersonBookDetail getRecord(int personId, int isbn) throws SQLException {
        String sql = "SELECT * FROM person_book_detail WHERE personId = ? AND isbn = ?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, personId);
            ps.setInt(2, isbn);

            ResultSet rs = ps.executeQuery();
            if (!rs.next()) return null;

            Date returnedDate = rs.getDate("returneddate");

            return new PersonBookDetail(
                    rs.getInt("id"),
                    rs.getInt("personId"),
                    rs.getInt("isbn"),
                    rs.getDate("borroweddate").toLocalDate(),
                    returnedDate != null ? returnedDate.toLocalDate() : null,
                    rs.getDouble("fine")
            );
        }
    }

    @Override
    public List<PersonBookDetail> getAllRecords() throws SQLException {
        String sql = "SELECT * FROM person_book_detail";
        List<PersonBookDetail> list = new ArrayList<>();

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Date returnedDate = rs.getDate("returneddate");

                PersonBookDetail d = new PersonBookDetail(
                        rs.getInt("id"),
                        rs.getInt("personId"),
                        rs.getInt("isbn"),
                        rs.getDate("borroweddate").toLocalDate(),
                        returnedDate != null ? returnedDate.toLocalDate() : null,
                        rs.getDouble("fine")
                );

                list.add(d);
            }
        }
        return list;
    }

    @Override
    public void deleteRecord(int personId, int isbn) throws SQLException {
        String sql = "DELETE FROM person_book_detail WHERE personId = ? AND isbn = ?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, personId);
            ps.setInt(2, isbn);
            ps.executeUpdate();
        }
    }
}
