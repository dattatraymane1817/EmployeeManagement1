package org.example.comparator;

import org.example.model.Book;

import java.util.Comparator;

public class BookSortFactory {
    public static Comparator<Book> getSort(String type) {
        return switch (type) {
            case "author" -> Comparator.comparing(Book::getAuthor);
            case "year" -> Comparator.comparing(Book::getPublishYear);
            default -> Comparator.comparing(Book::getTitle);
        };
    }


}
