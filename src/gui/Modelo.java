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

    void insertarImplante(String codigo, String fabricante, String ciudadano, float precio,
                          LocalDate fechaFabricacion, String descripcion, String tipo, int nivel) {
        String sentenciaSql = "INSERT INTO implantes(codigo, id_fabricante, id_ciudadano, precio, " +
                "fecha_fabricacion, descripcion, tipo, nivel) VALUES (?,?,?,?,?,?,?,?)";
        PreparedStatement sentencia = null;

        int idFabricante = Integer.valueOf(fabricante.split(" ")[0]);
        int idCiudadano = Integer.valueOf(ciudadano.split(" ")[0]);

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, codigo);
            sentencia.setInt(2, idFabricante);
            sentencia.setInt(3, idCiudadano);
            sentencia.setFloat(4, precio);
            sentencia.setDate(5, Date.valueOf(fechaFabricacion));
            sentencia.setString(6, descripcion);
            sentencia.setString(7, tipo);
            sentencia.setInt(8, nivel);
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

    void modificarImplante(String codigo, String fabricante, String ciudadano, float precio,
                           LocalDate fechaFabricacion, String descripcion, String tipo, int nivel, int idImplante) {
        String sentenciaSql = "UPDATE implantes SET codigo = ?, id_fabricante = ?, id_ciudadano = ?, precio = ?, " +
                "fecha_fabricacion = ?, descripcion = ?, tipo = ?, nivel = ? WHERE id_implante = ?";
        PreparedStatement sentencia = null;

        int idFabricante = Integer.valueOf(fabricante.split(" ")[0]);
        int idCiudadano = Integer.valueOf(ciudadano.split(" ")[0]);

        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setString(1, codigo);
            sentencia.setInt(2, idFabricante);
            sentencia.setInt(3, idCiudadano);
            sentencia.setFloat(4, precio);
            sentencia.setDate(5, Date.valueOf(fechaFabricacion));
            sentencia.setString(6, descripcion);
            sentencia.setString(7, tipo);
            sentencia.setInt(8, nivel);
            sentencia.setInt(9, idImplante);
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

    void borrarImplante(int idImplante) {
        String sentenciaSql = "DELETE FROM implantes WHERE id_implante = ?";
        PreparedStatement sentencia = null;
        try {
            sentencia = conexion.prepareStatement(sentenciaSql);
            sentencia.setInt(1, idImplante);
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

    ResultSet consultarImplantes() throws SQLException {
        String sentenciaSql = "SELECT i.id_implante as 'ID', " +
                "i.codigo as 'Código', " +
                "concat(f.id_fabricante, ' - ', f.nombre) as 'Fabricante', " +
                "concat(c.id_ciudadano, ' - ', c.apellidos, ', ', c.nombre) as 'Ciudadano', " +
                "i.precio as 'Precio (€$)', " +
                "i.fecha_fabricacion as 'Fabricación', " +
                "i.tipo as 'Tipo', " +
                "i.nivel as 'Nivel', " +
                "i.descripcion as 'Descripción' " +
                "FROM implantes as i " +
                "inner join fabricantes as f on f.id_fabricante = i.id_fabricante " +
                "inner join ciudadanos as c on c.id_ciudadano = i.id_ciudadano";
        PreparedStatement sentencia = conexion.prepareStatement(sentenciaSql);
        return sentencia.executeQuery();
    }
}
