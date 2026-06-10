package com.empresa.personas.service;

import java.sql.Connection;
import java.sql.DriverManager;

public class BaseService {

    private static final String URL = "jdbc:oracle:thin:@localhost:1521:XE";
    private static final String USER = "usuario";
    private static final String PASSWORD = "clave";

    protected Connection getConnection() throws Exception {
        Class.forName("oracle.jdbc.driver.OracleDriver");
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
