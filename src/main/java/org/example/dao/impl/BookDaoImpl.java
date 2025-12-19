package org.example.dao.impl;


import org.example.dao.JDBCRepository;
import org.example.mapper.EntityMapper;
import org.example.model.Book;
import org.example.dao.BookDao;
import org.example.model.BookStatus;

import java.sql.Connection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;


public class BookDaoImpl extends JDBCRepository<Book, Integer> implements BookDao {

    public BookDaoImpl(Connection connection, EntityMapper<Book> mapper) {
        super(connection, mapper);
    }

    @Override
    public List<Book> getAll(){

        return List.of();
    }
    @Override
    public void updateBookStatus(int id, String status) {

    }

    @Override
    public List<Book> findByTitle(String title) {
        return List.of();
    }

    @Override
    public Optional<Book> findById(int bookId) {
        return Optional.empty();
    }

    @Override
    protected String getTableName() {
        return "book";
    }

    @Override
    protected String getPrimaryKeyColumn() {
        return "isbn";
    }

    @Override
    protected Map<String, Object> getColumnNames(Book book) {
        LinkedHashMap<String, Object> linkedHashMap= new LinkedHashMap<String, Object>();
        linkedHashMap.put("title",book.getTitle());
        linkedHashMap.put("author",book.getAuthor());
        linkedHashMap.put("publishyear",book.getPublishYear());
        linkedHashMap.put("status",book.getStatus().name());

        return linkedHashMap;
    }
}
