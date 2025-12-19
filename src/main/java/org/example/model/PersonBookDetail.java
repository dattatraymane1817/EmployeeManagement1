package org.example.model;

import java.time.LocalDate;

public class PersonBookDetail {

    private int id;
    private int personId;
    private int isbn;
    private LocalDate borrowedDate;
    private LocalDate returnDate;
    private double fine;

    // Constructor used when reading from DB
    public PersonBookDetail(int id, int personId, int isbn, LocalDate borrowedDate, LocalDate returnDate, double fine) {
        this.id = id;
        this.personId = personId;
        this.isbn = isbn;
        this.borrowedDate = borrowedDate;
        this.returnDate = returnDate;
        this.fine = fine;
    }

    // Constructor used when BORROWING a book
    public PersonBookDetail(int personId, int bookId) {
        this.personId = personId;
        this.isbn = bookId;
        this.borrowedDate = LocalDate.now();   // set borrowed date
        this.returnDate = null;                // book not returned yet
        this.fine = 0.0;                       // initial fine
    }

    public double getFine() {
        return fine;
    }
    public void setFine(double fine) {
        this.fine = fine;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setBorrowedDate(LocalDate borrowedDate) {
        this.borrowedDate = borrowedDate;
    }

    public int getPersonId() {
        return personId;
    }

    public int getIsbn() {
        return isbn;
    }

    public LocalDate getBorrowedDate() {
        return borrowedDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDate returnDate) {
        this.returnDate = returnDate;
    }

    @Override
    public String toString() {
        return "PersonBookDetail{" +
                "borrowedDate=" + borrowedDate +
                ", id=" + id +
                ", personId=" + personId +
                ", isbn=" + isbn +
                ", returnDate=" + returnDate +
                ", fine=" + fine +
                '}';
    }
}
