package com.utp.edu.reservas_hotel.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static final String URL = "jdbc:mysql://localhost:3306/db_reserva_hotel?useSSL=false&serverTimezone=America/Lima";
    private static final String USUARIO = "root";
    private static final String CONTRASENA = "root";

    public static Connection getConexion() {
        Connection conexion = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(URL, USUARIO, CONTRASENA);
        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontró el driver de MySQL -> " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos -> " + e.getMessage());
        }
        return conexion;
    }
}