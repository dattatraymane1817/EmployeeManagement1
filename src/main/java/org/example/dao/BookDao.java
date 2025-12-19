package org.example.dao;


import org.example.model.Book;

import java.util.List;
import java.util.Optional;

public interface BookDao extends CrudDao<Book,Integer> {
    public void updateBookStatus(int id, String status);
    List<Book> findByTitle(String title);
    Optional<Book> findById(int bookId);
}
