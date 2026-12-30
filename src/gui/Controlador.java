package gui;

import util.Util;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.Vector;

public class Controlador implements ActionListener, ListSelectionListener {
    private Modelo modelo;
    private Vista vista;

    public Controlador(Modelo modelo, Vista vista) {
        this.modelo = modelo;
        this.vista = vista;
        addActionListeners(this);
        addListSelectionListeners(this);
        if (modelo.conectar()) {
            refrescarFabricantes();
            refrescarCiudadanos();
            refrescarImplantes();
        } else {
            Util.showErrorAlert("No se ha podido conectar con MySQL.\nComprueba que el servidor está encendido, " +
                    "que el usuario y la contraseña son correctos y que existe la base de datos neocity.");
        }
    }

    private void addActionListeners(ActionListener listener) {
        vista.btnFabricantesAnadir.addActionListener(listener);
        vista.btnFabricantesModificar.addActionListener(listener);
        vista.btnFabricantesEliminar.addActionListener(listener);
        vista.btnCiudadanosAnadir.addActionListener(listener);
        vista.btnCiudadanosModificar.addActionListener(listener);
        vista.btnCiudadanosEliminar.addActionListener(listener);
        vista.btnImplantesAnadir.addActionListener(listener);
        vista.btnImplantesModificar.addActionListener(listener);
        vista.btnImplantesEliminar.addActionListener(listener);
    }

    private void addListSelectionListeners(ListSelectionListener listener) {
        vista.fabricantesTabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        vista.fabricantesTabla.getSelectionModel().addListSelectionListener(listener);
        vista.ciudadanosTabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        vista.ciudadanosTabla.getSelectionModel().addListSelectionListener(listener);
        vista.implantesTabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        vista.implantesTabla.getSelectionModel().addListSelectionListener(listener);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand();
        switch (comando) {
            case "anadirFabricante":
                if (comprobarFabricanteVacio()) {
                    Util.showErrorAlert("Rellena todos los campos (la descripción es opcional)");
                } else {
                    modelo.insertarFabricante(
                            vista.txtNombreFabricante.getText(),
                            vista.txtPaisFabricante.getText(),
                            vista.fechaFundacion.getDate(),
                            String.valueOf(vista.comboTipoFabricante.getSelectedItem()),
                            vista.txtDescripcionFabricante.getText());
                    borrarCamposFabricantes();
                    refrescarFabricantes();
                }
                break;
            case "modificarFabricante":
                if (vista.fabricantesTabla.getSelectedRow() == -1) {
                    Util.showErrorAlert("Selecciona en la tabla el fabricante que quieres modificar");
                } else if (comprobarFabricanteVacio()) {
                    Util.showErrorAlert("Rellena todos los campos (la descripción es opcional)");
                } else {
                    modelo.modificarFabricante(
                            vista.txtNombreFabricante.getText(),
                            vista.txtPaisFabricante.getText(),
                            vista.fechaFundacion.getDate(),
                            String.valueOf(vista.comboTipoFabricante.getSelectedItem()),
                            vista.txtDescripcionFabricante.getText(),
                            idSeleccionado(vista.fabricantesTabla));
                    borrarCamposFabricantes();
                    refrescarFabricantes();
                    refrescarImplantes();
                }
                break;
            case "eliminarFabricante":
                if (vista.fabricantesTabla.getSelectedRow() == -1) {
                    Util.showErrorAlert("Selecciona en la tabla el fabricante que quieres eliminar");
                } else {
                    modelo.borrarFabricante(idSeleccionado(vista.fabricantesTabla));
                    borrarCamposFabricantes();
                    refrescarFabricantes();
                    refrescarImplantes();
                }
                break;
            case "anadirCiudadano":
                if (comprobarCiudadanoVacio()) {
                    Util.showErrorAlert("Rellena todos los campos (el email es opcional)");
                } else {
                    modelo.insertarCiudadano(
                            vista.txtNombreCiudadano.getText(),
                            vista.txtApellidosCiudadano.getText(),
                            vista.fechaNacimiento.getDate(),
                            vista.txtDniCiudadano.getText(),
                            vista.txtEmailCiudadano.getText());
                    borrarCamposCiudadanos();
                    refrescarCiudadanos();
                }
                break;
            case "modificarCiudadano":
                if (vista.ciudadanosTabla.getSelectedRow() == -1) {
                    Util.showErrorAlert("Selecciona en la tabla el ciudadano que quieres modificar");
                } else if (comprobarCiudadanoVacio()) {
                    Util.showErrorAlert("Rellena todos los campos (el email es opcional)");
                } else {
                    modelo.modificarCiudadano(
                            vista.txtNombreCiudadano.getText(),
                            vista.txtApellidosCiudadano.getText(),
                            vista.fechaNacimiento.getDate(),
                            vista.txtDniCiudadano.getText(),
                            vista.txtEmailCiudadano.getText(),
                            idSeleccionado(vista.ciudadanosTabla));
                    borrarCamposCiudadanos();
                    refrescarCiudadanos();
                    refrescarImplantes();
                }
                break;
            case "eliminarCiudadano":
                if (vista.ciudadanosTabla.getSelectedRow() == -1) {
                    Util.showErrorAlert("Selecciona en la tabla el ciudadano que quieres eliminar");
                } else {
                    modelo.borrarCiudadano(idSeleccionado(vista.ciudadanosTabla));
                    borrarCamposCiudadanos();
                    refrescarCiudadanos();
                    refrescarImplantes();
                }
                break;
            case "anadirImplante":
                if (comprobarImplanteVacio()) {
                    Util.showErrorAlert("Rellena todos los campos (la descripción es opcional)");
                } else {
                    try {
                        modelo.insertarImplante(
                                vista.txtCodigoImplante.getText(),
                                String.valueOf(vista.comboFabricante.getSelectedItem()),
                                String.valueOf(vista.comboCiudadano.getSelectedItem()),
                                Float.parseFloat(vista.txtPrecioImplante.getText()),
                                vista.fechaFabricacion.getDate(),
                                vista.txtDescripcionImplante.getText(),
                                String.valueOf(vista.comboTipoImplante.getSelectedItem()),
                                Integer.parseInt(vista.txtNivelImplante.getText()));
                        borrarCamposImplantes();
                        refrescarImplantes();
                    } catch (NumberFormatException nfe) {
                        Util.showErrorAlert("El precio y el nivel deben ser números (el precio con punto, por ejemplo 1500.50)");
                    }
                }
                break;
            case "modificarImplante":
                if (vista.implantesTabla.getSelectedRow() == -1) {
                    Util.showErrorAlert("Selecciona en la tabla el implante que quieres modificar");
                } else if (comprobarImplanteVacio()) {
                    Util.showErrorAlert("Rellena todos los campos (la descripción es opcional)");
                } else {
                    try {
                        modelo.modificarImplante(
                                vista.txtCodigoImplante.getText(),
                                String.valueOf(vista.comboFabricante.getSelectedItem()),
                                String.valueOf(vista.comboCiudadano.getSelectedItem()),
                                Float.parseFloat(vista.txtPrecioImplante.getText()),
                                vista.fechaFabricacion.getDate(),
                                vista.txtDescripcionImplante.getText(),
                                String.valueOf(vista.comboTipoImplante.getSelectedItem()),
                                Integer.parseInt(vista.txtNivelImplante.getText()),
                                idSeleccionado(vista.implantesTabla));
                        borrarCamposImplantes();
                        refrescarImplantes();
                    } catch (NumberFormatException nfe) {
                        Util.showErrorAlert("El precio y el nivel deben ser números (el precio con punto, por ejemplo 1500.50)");
                    }
                }
                break;
            case "eliminarImplante":
                if (vista.implantesTabla.getSelectedRow() == -1) {
                    Util.showErrorAlert("Selecciona en la tabla el implante que quieres eliminar");
                } else {
                    modelo.borrarImplante(idSeleccionado(vista.implantesTabla));
                    borrarCamposImplantes();
                    refrescarImplantes();
                }
                break;
        }
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (!e.getValueIsAdjusting()) {
            if (e.getSource() == vista.fabricantesTabla.getSelectionModel()) {
                int fila = vista.fabricantesTabla.getSelectedRow();
                if (fila != -1) {
                    vista.txtNombreFabricante.setText(textoCelda(vista.fabricantesTabla, fila, 1));
                    vista.txtPaisFabricante.setText(textoCelda(vista.fabricantesTabla, fila, 2));
                    vista.fechaFundacion.setDate(Date.valueOf(textoCelda(vista.fabricantesTabla, fila, 3)).toLocalDate());
                    vista.comboTipoFabricante.setSelectedItem(textoCelda(vista.fabricantesTabla, fila, 4));
                    vista.txtDescripcionFabricante.setText(textoCelda(vista.fabricantesTabla, fila, 5));
                }
            } else if (e.getSource() == vista.ciudadanosTabla.getSelectionModel()) {
                int fila = vista.ciudadanosTabla.getSelectedRow();
                if (fila != -1) {
                    vista.txtNombreCiudadano.setText(textoCelda(vista.ciudadanosTabla, fila, 1));
                    vista.txtApellidosCiudadano.setText(textoCelda(vista.ciudadanosTabla, fila, 2));
                    vista.fechaNacimiento.setDate(Date.valueOf(textoCelda(vista.ciudadanosTabla, fila, 3)).toLocalDate());
                    vista.txtDniCiudadano.setText(textoCelda(vista.ciudadanosTabla, fila, 4));
                    vista.txtEmailCiudadano.setText(textoCelda(vista.ciudadanosTabla, fila, 5));
                }
            } else if (e.getSource() == vista.implantesTabla.getSelectionModel()) {
                int fila = vista.implantesTabla.getSelectedRow();
                if (fila != -1) {
                    vista.txtCodigoImplante.setText(textoCelda(vista.implantesTabla, fila, 1));
                    vista.comboFabricante.setSelectedItem(textoCelda(vista.implantesTabla, fila, 2));
                    vista.comboCiudadano.setSelectedItem(textoCelda(vista.implantesTabla, fila, 3));
                    vista.txtPrecioImplante.setText(textoCelda(vista.implantesTabla, fila, 4));
                    vista.fechaFabricacion.setDate(Date.valueOf(textoCelda(vista.implantesTabla, fila, 5)).toLocalDate());
                    vista.comboTipoImplante.setSelectedItem(textoCelda(vista.implantesTabla, fila, 6));
                    vista.txtNivelImplante.setText(textoCelda(vista.implantesTabla, fila, 7));
                    vista.txtDescripcionImplante.setText(textoCelda(vista.implantesTabla, fila, 8));
                }
            }
        }
    }

    private String textoCelda(JTable tabla, int fila, int columna) {
        Object valor = tabla.getValueAt(fila, columna);
        if (valor == null) {
            return "";
        }
        return String.valueOf(valor);
    }

    private int idSeleccionado(JTable tabla) {
        int fila = tabla.getSelectedRow();
        return Integer.parseInt(textoCelda(tabla, fila, 0));
    }

    private boolean comprobarFabricanteVacio() {
        return vista.txtNombreFabricante.getText().isEmpty() ||
                vista.txtPaisFabricante.getText().isEmpty() ||
                vista.fechaFundacion.getText().isEmpty() ||
                vista.comboTipoFabricante.getSelectedIndex() == -1;
    }

    private boolean comprobarCiudadanoVacio() {
        return vista.txtNombreCiudadano.getText().isEmpty() ||
                vista.txtApellidosCiudadano.getText().isEmpty() ||
                vista.fechaNacimiento.getText().isEmpty() ||
                vista.txtDniCiudadano.getText().isEmpty();
    }

    private boolean comprobarImplanteVacio() {
        return vista.txtCodigoImplante.getText().isEmpty() ||
                vista.comboFabricante.getSelectedIndex() == -1 ||
                vista.comboCiudadano.getSelectedIndex() == -1 ||
                vista.txtPrecioImplante.getText().isEmpty() ||
                vista.fechaFabricacion.getText().isEmpty() ||
                vista.comboTipoImplante.getSelectedIndex() == -1 ||
                vista.txtNivelImplante.getText().isEmpty();
    }

    private void borrarCamposFabricantes() {
        vista.txtNombreFabricante.setText("");
        vista.txtPaisFabricante.setText("");
        vista.fechaFundacion.setText("");
        vista.comboTipoFabricante.setSelectedIndex(-1);
        vista.txtDescripcionFabricante.setText("");
    }

    private void borrarCamposCiudadanos() {
        vista.txtNombreCiudadano.setText("");
        vista.txtApellidosCiudadano.setText("");
        vista.fechaNacimiento.setText("");
        vista.txtDniCiudadano.setText("");
        vista.txtEmailCiudadano.setText("");
    }

    private void borrarCamposImplantes() {
        vista.txtCodigoImplante.setText("");
        vista.comboFabricante.setSelectedIndex(-1);
        vista.comboCiudadano.setSelectedIndex(-1);
        vista.txtPrecioImplante.setText("");
        vista.fechaFabricacion.setText("");
        vista.comboTipoImplante.setSelectedIndex(-1);
        vista.txtNivelImplante.setText("");
        vista.txtDescripcionImplante.setText("");
    }

    private void refrescarFabricantes() {
        try {
            construirTableModel(modelo.consultarFabricantes(), vista.dtmFabricantes);
            vista.comboFabricante.removeAllItems();
            for (int i = 0; i < vista.dtmFabricantes.getRowCount(); i++) {
                vista.comboFabricante.addItem(vista.dtmFabricantes.getValueAt(i, 0) + " - " +
                        vista.dtmFabricantes.getValueAt(i, 1));
            }
            vista.comboFabricante.setSelectedIndex(-1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void refrescarCiudadanos() {
        try {
            construirTableModel(modelo.consultarCiudadanos(), vista.dtmCiudadanos);
            vista.comboCiudadano.removeAllItems();
            for (int i = 0; i < vista.dtmCiudadanos.getRowCount(); i++) {
                vista.comboCiudadano.addItem(vista.dtmCiudadanos.getValueAt(i, 0) + " - " +
                        vista.dtmCiudadanos.getValueAt(i, 2) + ", " + vista.dtmCiudadanos.getValueAt(i, 1));
            }
            vista.comboCiudadano.setSelectedIndex(-1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void refrescarImplantes() {
        try {
            construirTableModel(modelo.consultarImplantes(), vista.dtmImplantes);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void construirTableModel(ResultSet rs, DefaultTableModel dtm) throws SQLException {
        ResultSetMetaData metaData = rs.getMetaData();
        int numeroColumnas = metaData.getColumnCount();

        Vector<String> columnas = new Vector<>();
        for (int i = 1; i <= numeroColumnas; i++) {
            columnas.add(metaData.getColumnLabel(i));
        }

        Vector<Vector<Object>> datos = new Vector<>();
        while (rs.next()) {
            Vector<Object> fila = new Vector<>();
            for (int i = 1; i <= numeroColumnas; i++) {
                fila.add(rs.getObject(i));
            }
            datos.add(fila);
        }

        dtm.setDataVector(datos, columnas);
    }
}
