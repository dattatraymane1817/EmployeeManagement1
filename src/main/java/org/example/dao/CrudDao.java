package org.example.dao;

import org.example.customException.FailedToSaveException;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CrudDao<T, ID> {

    List<T> getAll() throws SQLException;

    Void save(T entity) throws FailedToSaveException;

    Optional<T> findById(ID id) throws SQLException;

    T update(T entity);

    Boolean delete(ID id);
}
