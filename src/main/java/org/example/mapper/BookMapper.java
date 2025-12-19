package org.example.mapper;

import org.example.model.Book;
import org.example.model.BookStatus;

import java.sql.ResultSet;
import java.sql.SQLException;
    public class BookMapper implements EntityMapper<Book> {

        @Override
        public Book map(ResultSet rs) throws SQLException {
            String title = rs.getString("title");
            String author = rs.getString("author");
            int publishYear = rs.getInt("publishyear");

            BookStatus status =BookStatus.valueOf(rs.getString("status"));

            return new Book(title, author, publishYear, status);
        }

        }



