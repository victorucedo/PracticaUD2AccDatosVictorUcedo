package gui;

import java.sql.*;
import java.time.LocalDate;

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
            conexion.setCatalog("neocity");
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            conexion = null;
            return false;
        }
    }

    void insertarFabricante(String nombre, String pais, LocalDate fechaFundacion, String tipo, String descripcion) {
        String sentenciaSql = "INSERT INTO fabricantes(nombre, pais, fecha_fundacion, tipo, descripcion) " +
                "VALUES (?,?,?,?,?)";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, pais);
            sentencia.setDate(3, Date.valueOf(fechaFundacion));
            sentencia.setString(4, tipo);
            sentencia.setString(5, descripcion);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void modificarFabricante(String nombre, String pais, LocalDate fechaFundacion, String tipo,
                             String descripcion, int idFabricante) {
        String sentenciaSql = "UPDATE fabricantes SET nombre = ?, pais = ?, fecha_fundacion = ?, " +
                "tipo = ?, descripcion = ? WHERE id_fabricante = ?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, pais);
            sentencia.setDate(3, Date.valueOf(fechaFundacion));
            sentencia.setString(4, tipo);
            sentencia.setString(5, descripcion);
            sentencia.setInt(6, idFabricante);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void borrarFabricante(int idFabricante) {
        String sentenciaSql = "DELETE FROM fabricantes WHERE id_fabricante = ?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, idFabricante);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    ResultSet consultarFabricantes() throws SQLException {
        String sentenciaSql = "SELECT id_fabricante as 'ID', " +
                "nombre as 'Nombre', " +
                "pais as 'País', " +
                "fecha_fundacion as 'Fundación', " +
                "tipo as 'Tipo', " +
                "descripcion as 'Descripción' " +
                "FROM fabricantes";
        PreparedStatement sentencia = conexion.prepareStatement(sentenciaSql);
        return sentencia.executeQuery();
    }

    void insertarCiudadano(String nombre, String apellidos, LocalDate fechaNacimiento, String dni, String email) {
        String sentenciaSql = "INSERT INTO ciudadanos(nombre, apellidos, fecha_nacimiento, dni, email) " +
                "VALUES (?,?,?,?,?)";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, apellidos);
            sentencia.setDate(3, Date.valueOf(fechaNacimiento));
            sentencia.setString(4, dni);
            sentencia.setString(5, email);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void modificarCiudadano(String nombre, String apellidos, LocalDate fechaNacimiento, String dni,
                            String email, int idCiudadano) {
        String sentenciaSql = "UPDATE ciudadanos SET nombre = ?, apellidos = ?, fecha_nacimiento = ?, " +
                "dni = ?, email = ? WHERE id_ciudadano = ?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, nombre);
            sentencia.setString(2, apellidos);
            sentencia.setDate(3, Date.valueOf(fechaNacimiento));
            sentencia.setString(4, dni);
            sentencia.setString(5, email);
            sentencia.setInt(6, idCiudadano);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    void borrarCiudadano(int idCiudadano) {
        String sentenciaSql = "DELETE FROM ciudadanos WHERE id_ciudadano = ?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, idCiudadano);
            sentencia.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            if (sentencia != null) {
                try {
                    sentencia.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    ResultSet consultarCiudadanos() throws SQLException {
        String sentenciaSql = "SELECT id_ciudadano as 'ID', " +
                "nombre as 'Nombre', " +
                "apellidos as 'Apellidos', " +
                "fecha_nacimiento as 'Nacimiento', " +
                "dni as 'DNI', " +
                "email as 'Email' " +
                "FROM ciudadanos";
        PreparedStatement sentencia = conexion.prepareStatement(sentenciaSql);
        return sentencia.executeQuery();
    }
}
