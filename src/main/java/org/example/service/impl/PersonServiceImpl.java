package org.example.service.impl;

import org.example.customException.BookNotAvailableException;
import org.example.customException.FailedToSaveException;
import org.example.customException.IdDoesNotFoundException;
import org.example.dao.PersonDao;
import org.example.dao.impl.PersonDaoImpl;
import org.example.model.Person;
import org.example.service.PersonService;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class PersonServiceImpl implements PersonService {

    private final PersonDao personDao;

    public PersonServiceImpl(PersonDao personDao) {
        this.personDao = personDao;
    }

    @Override
    public void addPerson(Person person) throws SQLException, FailedToSaveException {
        if (person == null)
            throw new IllegalArgumentException("Person cannot be null");

        if (person.getName() == null || person.getName().isEmpty())
            throw new IllegalArgumentException("Person name cannot be empty");

        personDao.save(person);
    }

    @Override
    public Optional<Person> getById(int id) throws IdDoesNotFoundException, SQLException {

        Optional<Person> person = personDao.findById(id);

        if (person.isEmpty())
            throw new IdDoesNotFoundException("Person with ID " + id + " not found");

        return person;
    }

    @Override
    public List<Person> getAllPersons() throws SQLException {
        return personDao.getAll();
    }

    @Override
    public Person getAllBooks(int id) throws SQLException {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
