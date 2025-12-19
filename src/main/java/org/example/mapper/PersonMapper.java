package org.example.mapper;

import org.example.model.Person;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PersonMapper implements EntityMapper<Person>{
    @Override
    public Person map(ResultSet rs) throws SQLException {
        int id= rs.getInt("personid");
        String name = rs.getString("name");
        String role = rs.getString("role");

        return new Person(id, name, role);
    }
}
