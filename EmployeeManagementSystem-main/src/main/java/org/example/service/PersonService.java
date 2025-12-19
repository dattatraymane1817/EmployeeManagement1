package org.example.service;

import org.example.customException.IdDoesNotFoundException;
import org.example.model.Person;

import java.sql.SQLException;
import java.util.List;

public interface PersonService {
    void addPerson(Person person) throws SQLException;
    Person getById(int id) throws SQLException, IdDoesNotFoundException;
    List<Person> getAll() throws SQLException;

    List<Person> getAllPersons() throws SQLException;
}
