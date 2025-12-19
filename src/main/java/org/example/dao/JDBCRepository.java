package org.example.dao;

import org.example.customException.FailedToSaveException;
import org.example.mapper.EntityMapper;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public abstract class JDBCRepository<T, ID> implements CrudDao<T, ID> {

    protected final Connection connection;
    protected final EntityMapper<T> mapper;
    public JDBCRepository(Connection connection, EntityMapper<T> mapper) {
        this.connection = connection;
        this.mapper = mapper;
    }

    protected abstract String getTableName();
    protected abstract String getPrimaryKeyColumn();
    protected abstract Map<String, Object> getColumnNames(T entity);

 //get all

    @Override
    public List<T> getAll() {
        String sql = "SELECT * FROM " + getTableName();
        List<T> result = new ArrayList<>();

        try (PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet resultSet = ps.executeQuery()) {

            while (resultSet.next()) {
                result.add(mapper.map(resultSet));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Fetch failed", e);
        }

        return result;
    }

 //save

    @Override
    public Void save(T entity) throws FailedToSaveException {

        Map<String, Object> columns = getColumnNames(entity);

        String columnNames = String.join(", ", columns.keySet());

        String placeholders = columns.keySet()
                .stream()
                .map(k -> k.equals("book_status") ? "?::book_status" : "?")
                .reduce((a, b) -> a + ", " + b)
                .orElse("");

        String sql = "INSERT INTO " + getTableName() +
                " (" + columnNames + ") VALUES (" + placeholders + ")";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            int index = 1;
            for (Object value : columns.values()) {
                ps.setObject(index++, value);
            }

            if (ps.executeUpdate() == 0) {
                throw new FailedToSaveException("No rows inserted");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
      throw new FailedToSaveException("Insert failed");
    }


    // find by id

    @Override
    public Optional<T> findById(ID id) throws SQLException{

        String sql = "SELECT * FROM " + getTableName()
                + " WHERE " + getPrimaryKeyColumn() + " = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                T entity = mapper.map(rs);
                return Optional.of(entity);
            }
        }

        return Optional.empty();
    }


    //update

    @Override
    public T update(T entity) {

        Map<String, Object> columns = getColumnNames(entity);
        columns.remove(getPrimaryKeyColumn());

        String setkey = columns.keySet()
                .stream()
                .map(c -> c + " = ?")
                .reduce((a, b) -> a + ", " + b)
                .orElse("");


        String sql = "UPDATE " + getTableName() + " SET " + setkey + " WHERE " + getPrimaryKeyColumn() + " = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.executeUpdate(sql);
        } catch (SQLException e) {
            throw new RuntimeException("Update failed", e);
        }
        return entity;
    }

    //delete

    @Override
    public Boolean delete(ID id) {

        String sql = "DELETE FROM " + getTableName() +
                " WHERE " + getPrimaryKeyColumn() + " = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setObject(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Delete failed", e);
        }
    }
}
