package org.example.comparator;

import org.example.model.Book;

import java.util.Comparator;

public class BookYearComparator implements Comparator<Book> {
    @Override
    public int compare(Book b1,Book b2){
        return Integer.compare(b1.getPublishYear(), b2.getPublishYear());
    }

}
