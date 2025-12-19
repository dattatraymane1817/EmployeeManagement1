package org.example.model;

import java.util.List;

public class Person {
    private Integer person_id;
    private String name;
    private String email;
    private String role;

    private List<PersonBookDetail> borrowedBooks;


    public List<PersonBookDetail> getBorrowedBooks() {
        return borrowedBooks;
    }
    public void setBorrowedBooks(List<PersonBookDetail> borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }

    public Person(Integer person_id, String name, String email,String role) {
        this.person_id = person_id;
        this.name = name;
        this.email = email;
        this.role=role;
    }
    public Person(){

    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public Integer getPerson_id() {
        return person_id;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPerson_id(Integer person_id) {
        this.person_id = person_id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "Person{" +
                "person_id=" + person_id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
};

