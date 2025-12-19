package org.example.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Person {
    private int personId;
    private String name;
    private String role;
    private Date b_borrowed;
    private List<Book> books = new ArrayList<>();

    public Person() {
        this.books = new ArrayList<>();
    }

    public Person(int personId, String name, String role) {
        this.personId = personId;
        this.name = name;
        this.role = role;
        this.books = new ArrayList<>();
    }

    public Person(int personId, String name, String role, Date b_borrowed) {
        this.personId = personId;
        this.name = name;
        this.role = role;
        this.b_borrowed = b_borrowed;
        this.books = new ArrayList<>();
    }

    public Person(String name, String role) {
        this.name=name;
        this.role=role;

    }

    public Date getB_borrowed() {
        return b_borrowed;
    }

    public void setB_borrowed(Date b_borrowed) {
        this.b_borrowed = b_borrowed;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public int getPersonId() {
        return personId;
    }
    public String getName() {
        return name;
    }
    public String getRole() {
        return role;
    }

    public void setPersonId(int personId){
        this.personId = personId;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setRole(String role){
        this.role = role;
    }

    @Override
    public String toString() {
        StringBuilder str = new StringBuilder(
                "personId=" + personId +
                        " name=" + name +
                        " role=" + role +
                        " borroweddate=" + b_borrowed +
                        " books=("
        );

        if (books != null) {
            books.forEach(book -> str.append(book).append(" "));
        }

        str.append(")");
        return str.toString();
    }
}
