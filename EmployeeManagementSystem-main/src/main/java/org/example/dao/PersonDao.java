package org.example.dao;

import org.example.customException.IdDoesNotFoundException;
import org.example.model.Person;

import java.sql.SQLException;
import java.util.List;

public interface PersonDao {
    void save(Person person) throws SQLException;
    void addPerson(Person person);
    Person getById(int personIdentity) throws SQLException, IdDoesNotFoundException;
    List<Person> getAll() throws SQLException;
}
