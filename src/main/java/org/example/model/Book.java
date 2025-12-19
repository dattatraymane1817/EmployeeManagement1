package org.example.model;

public class Book implements Comparable<Book> {

    private int isbn;
    private String title;
    private String author;
    private int publishYear;
    private BookStatus status = BookStatus.AVAILABLE;


    public Book(String title, String author, int publishYear, BookStatus status) {
        this.title = title;
        this.author = author;
        this.publishYear = publishYear;
        this.status = status;
    }

    public Book() {

    }


    //    public int getIsbn() {
//        return isbn;
//    }
    public String getTitle() {
        return title;
    }
    public String getAuthor() {
        return author;
    }
    public int getPublishYear() {
        return publishYear;
    }
    public BookStatus getStatus() {
        return status;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public void setAuthor(String author) {
        this.author = author;
    }
    public void setPublishYear(int publishYear) {
        this.publishYear = publishYear;
    }
    public void setStatus(BookStatus status) {
        this.status = status;
    }


    public boolean isAvailable() {
        return this.status == BookStatus.AVAILABLE;
    }

    @Override
    public int compareTo(Book other) {
        return this.title.compareToIgnoreCase(other.title);
    }

    @Override
    public String toString() {
        return "Book { " +
                ", Title = '" + title + '\'' +
                ", Author = '" + author + '\'' +
                ", PublishYear = " + publishYear +
                ", Status = " + status +
                " }";
    }

}
