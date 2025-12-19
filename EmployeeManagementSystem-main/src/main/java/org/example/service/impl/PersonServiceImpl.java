package org.example.service.impl;

import org.example.customException.IdDoesNotFoundException;
import org.example.model.Person;
import org.example.dao.PersonDao;
import org.example.dao.impl.PersonDaoImpl;
import org.example.service.PersonService;

import java.sql.SQLException;
import java.util.List;

public class PersonServiceImpl implements PersonService {

    private final PersonDao personDao = new PersonDaoImpl();


    @Override
    public void addPerson(Person person) throws SQLException {
        personDao.addPerson(person);
    }

    @Override
    public Person getById(int id) throws SQLException, IdDoesNotFoundException {
        Person person = personDao.getById(id);
        if (person == null) throw new IdDoesNotFoundException("Person with ID " + id + " not found.");
        return person;
    }

    @Override
    public List<Person> getAll() throws SQLException {
        return List.of();
    }

    @Override
    public List<Person> getAllPersons() throws SQLException {
        return personDao.getAll();
    }
}
