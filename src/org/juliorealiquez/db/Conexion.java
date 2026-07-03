package org.juliorealiquez.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static Conexion instancia;
    private Connection conexion;

    private Conexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = "jdbc:mysql://localhost:3306/DBVeterinaria2025?useSSL=false&allowPublicKeyRetrieval=true";
            String user = "root";
            String password = "admin";
            conexion = DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException error) {
            StackTraceElement elemento = error.getStackTrace()[0];
            System.out.println("Error en: " + elemento.getClassName() + " linea " + elemento.getLineNumber());
            System.out.println("Mensaje: " + error.getMessage());
            error.printStackTrace();
        } catch (SQLException error) {
            StackTraceElement elemento = error.getStackTrace()[0];
            System.out.println("Error en: " + elemento.getClassName() + " linea " + elemento.getLineNumber());
            System.out.println("Mensaje: " + error.getMessage());
            error.printStackTrace();
        }
    }

    public static synchronized Conexion getInstancia() {
        if (instancia == null) {
            instancia = new Conexion();
        }
        return instancia;
    }

    public Connection getConexion() {
        return conexion;
    }

    public void setConexion(Connection conexion) {
        this.conexion = conexion;
    }
}