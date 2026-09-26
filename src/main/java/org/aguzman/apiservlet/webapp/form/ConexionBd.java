package org.aguzman.apiservlet.webapp.form;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBd {
    // Las credenciales se leen de variables de entorno.
    // Si la variable no existe, se usa el valor por defecto (desarrollo local).
    private static final String URL = System.getenv().getOrDefault(
            "DB_URL", "jdbc:mysql://localhost:3306/cursojava?useSSL=false&serverTimezone=UTC");
    private static final String USER = System.getenv().getOrDefault("DB_USER", "root");
    private static final String PASS = System.getenv().getOrDefault("DB_PASSWORD", "root");
    private ConexionBd(){

    }
    public static Connection obtenerConexion() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASS);
    }
} // comentario
