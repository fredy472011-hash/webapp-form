package org.aguzman.apiservlet.webapp.form;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBd {
    private static final String URL = "jdbc:mysql://localhost:3306/cursojava?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "root";
    private ConexionBd(){

    }
    public static Connection obtenerConexion() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
