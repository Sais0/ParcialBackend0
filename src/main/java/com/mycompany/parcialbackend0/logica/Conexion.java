package com.mycompany.parcialbackend0.logica;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Crear Metodo para la Conexion con la base de datos.
public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/reservas";
    private static final String USER = "root"; 
    private static final String PASS = "";     

    public static Connection getConexion() {
        Connection con = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(URL, USER, PASS);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
        return con;
    }
}