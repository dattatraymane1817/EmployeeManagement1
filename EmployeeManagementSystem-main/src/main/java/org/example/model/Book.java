package org.example.model;

import java.util.List;

public class Book {

    private int isbn;
    private String title;
    private String author;
    private int publishYear;
    private BookStatus status = BookStatus.AVAILABLE;
    private List<PersonBookDetail> borrowedBy;

    public List<PersonBookDetail> getBorrowedBy() {
        return borrowedBy;
    }
    public void setBorrowedBy(List<PersonBookDetail> borrowedBy) {
        this.borrowedBy = borrowedBy;
    }

    public Book() { }

    public Book( String title, String author, int publishYear, BookStatus status) {
        this.title = title;
        this.author = author;
        this.publishYear = publishYear;
        this.status = status;
    }

//    public int getIsbn() { return isbn; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getPublishYear() { return publishYear; }
    public void setPublishYear(int publishYear) { this.publishYear = publishYear; }

    public BookStatus getStatus() { return status; }
    public void setStatus(BookStatus status) { this.status = status; }

    @Override
    public String toString() {
        return "\nBook{" +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", publishYear=" + publishYear +
                ", status=" + status +
                '}';
    }
}
