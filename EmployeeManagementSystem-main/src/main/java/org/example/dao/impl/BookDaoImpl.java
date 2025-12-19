package org.example.dao.impl;

import org.example.customException.InvalidCredentialException;
import org.example.dao.BookDao;
import org.example.model.Book;
import org.example.model.BookStatus;
import org.example.util.DbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookDaoImpl implements BookDao {

    @Override
    public void addBook(Book book) throws SQLException, InvalidCredentialException {
        String sql = "INSERT INTO Book(isbn, title, author, publishYear, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, book.getIsbn());
            ps.setString(2, book.getTitle());
            ps.setString(3, book.getAuthor());
            ps.setInt(4, book.getPublishYear());
            ps.setString(5, book.getStatus().name());
            ps.executeUpdate();
        }
    }

    @Override
    public Book getByIsbn(int isbn) throws SQLException, InvalidCredentialException {
        String sql = "SELECT * FROM Book WHERE isbn=?";
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, isbn);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Book book = new Book();
                book.setIsbn(rs.getInt("isbn"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setPublishYear(rs.getInt("publishYear"));
                book.setStatus(BookStatus.valueOf(rs.getString("status")));
                return book;
            }
        }
        return null;
    }

    @Override
    public void updateBookAvailability(int isbn, BookStatus status) throws SQLException, InvalidCredentialException {
        String sql = "UPDATE Book SET status=? WHERE isbn=?";
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status.name());
            ps.setInt(2, isbn);
            ps.executeUpdate();
        }
    }

    @Override
    public void deleteBook(int isbn) throws SQLException {
        String sql = "DELETE FROM Book WHERE isbn=?";
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, isbn);
            ps.executeUpdate();
        } catch (InvalidCredentialException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Book> getAllBooks() throws SQLException {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM Book";
        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Book b = new Book();
                b.setIsbn(rs.getInt("isbn"));
                b.setTitle(rs.getString("title"));
                b.setAuthor(rs.getString("author"));
                b.setPublishYear(rs.getInt("publishYear"));
                b.setStatus(BookStatus.valueOf(rs.getString("status")));
                books.add(b);
            }
        } catch (InvalidCredentialException e) {
            throw new RuntimeException(e);
        }
        return books;
    }
}
