package org.example.util;

import org.example.customException.InvalidCredentialException;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {

    private DbConnection(){

    }

    private static Connection connection=null;

    public static Connection getConnection() throws InvalidCredentialException {
        if (connection == null) {
            try {

                connection = DriverManager.getConnection(
                        "jdbc:postgresql://localhost:5432/emp",
                        "postgres",
                        "root"
                );

            } catch (Exception e) {
                throw new InvalidCredentialException("Unable to connect to DB");
            }
        }
        return connection;
    }
}
