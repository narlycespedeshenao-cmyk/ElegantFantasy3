package com.elegantfantasy.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    public static Connection conectar() {

        Connection conexion = null;

        try {
            conexion = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/elegantfantasy",
                "root",
                "123456"
            );

            System.out.println("Conectado a la base de datos");

        } catch (SQLException e) {

            System.out.println("Error de conexión: " + e.getMessage());

        }

        return conexion;
    }
}