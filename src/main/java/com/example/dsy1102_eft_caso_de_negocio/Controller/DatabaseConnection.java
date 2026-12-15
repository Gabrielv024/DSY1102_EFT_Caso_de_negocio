package com.example.dsy1102_eft_caso_de_negocio.Controller;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/hoopstraining_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Informatica.26"; // Cambia por tu clave de Workbench si es distinta

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
