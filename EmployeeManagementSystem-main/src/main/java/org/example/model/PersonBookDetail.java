package org.example.model;

import java.time.LocalDate;

public class PersonBookDetail {
    private Integer personId;
    private int isbn;
    private LocalDate borrowedDate;
    private LocalDate returnedDate;

    private Person person; //  Person
    private Book book;     // Book

    public PersonBookDetail() { }

    public PersonBookDetail(Integer personId, int isbn, LocalDate borrowedDate, LocalDate returnedDate) {
        this.personId = personId;
        this.isbn = isbn;
        this.borrowedDate = borrowedDate;
        this.returnedDate = returnedDate;
    }

    public Integer getPersonId() { return personId; }
    public void setPersonId(Integer personId) { this.personId = personId; }

    public int getIsbn() { return isbn; }
    public void setIsbn(int isbn) { this.isbn = isbn; }

    public LocalDate getBorrowedDate() { return borrowedDate; }
    public void setBorrowedDate(LocalDate borrowedDate) { this.borrowedDate = borrowedDate; }

    public LocalDate getReturnedDate() { return returnedDate; }
    public void setReturnedDate(LocalDate returnedDate) { this.returnedDate = returnedDate; }

    public Person getPerson() { return person; }
    public void setPerson(Person person) { this.person = person; }

    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }

    @Override
    public String toString() {
        return "PersonBookDetail{" +
                "personId=" + personId +
                ", isbn=" + isbn +
                ", borrowedDate=" + borrowedDate +
                ", returnedDate=" + returnedDate +
                '}';
    }
}
