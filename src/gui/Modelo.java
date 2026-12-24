package gui;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Modelo {
    private String ip;
    private String user;
    private String password;
    private Connection conexion;

    public Modelo() {
        ip = "localhost";
        user = "root";
        password = "1234";
    }

    boolean conectar() {
        try {
            conexion = DriverManager.getConnection("jdbc:mysql://" + ip + ":3306/?useSSL=false", user, password);
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            conexion = null;
            return false;
        }
    }
}
