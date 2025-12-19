package org.example.service;

import org.example.customException.BookNotAvailableException;
import org.example.customException.FailedToSaveException;
import org.example.customException.IdDoesNotFoundException;
import org.example.model.Person;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface PersonService {
    void addPerson(Person person) throws SQLException, FailedToSaveException;
    Optional<Person> getById(int id) throws SQLException, IdDoesNotFoundException, BookNotAvailableException;
    List<Person> getAllPersons() throws SQLException;
    Person getAllBooks(int id) throws SQLException;
}
