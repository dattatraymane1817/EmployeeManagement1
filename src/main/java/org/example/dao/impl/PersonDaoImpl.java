package org.example.dao.impl;

import org.example.dao.JDBCRepository;
import org.example.dao.PersonDao;
import org.example.mapper.EntityMapper;
import org.example.model.Person;

import java.sql.Connection;
import java.util.LinkedHashMap;
import java.util.Map;


public class PersonDaoImpl extends JDBCRepository<Person, Integer> implements PersonDao {

    public PersonDaoImpl(Connection connection, EntityMapper<Person> mapper) {
        super(connection, mapper);
    }

    @Override
    protected String getTableName() {
        return "person";
    }

    @Override
    protected String getPrimaryKeyColumn() {
        return "personid";
    }

    @Override
    protected Map<String, Object> getColumnNames(Person person) {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("name", person.getName());
        map.put("role", person.getRole());

        return map;
    }

}
