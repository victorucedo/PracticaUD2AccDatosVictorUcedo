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
        } else {
            Util.showErrorAlert("No se ha podido conectar con MySQL.\nComprueba que el servidor está encendido, " +
                    "que el usuario y la contraseña son correctos y que existe la base de datos neocity.");
        }
    }

    private void addActionListeners(ActionListener listener) {
        vista.btnFabricantesAnadir.addActionListener(listener);
        vista.btnFabricantesModificar.addActionListener(listener);
        vista.btnFabricantesEliminar.addActionListener(listener);
    }

    private void addListSelectionListeners(ListSelectionListener listener) {
        vista.fabricantesTabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        vista.fabricantesTabla.getSelectionModel().addListSelectionListener(listener);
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
                            idFabricanteSeleccionado());
                    borrarCamposFabricantes();
                    refrescarFabricantes();
                }
                break;
            case "eliminarFabricante":
                if (vista.fabricantesTabla.getSelectedRow() == -1) {
                    Util.showErrorAlert("Selecciona en la tabla el fabricante que quieres eliminar");
                } else {
                    modelo.borrarFabricante(idFabricanteSeleccionado());
                    borrarCamposFabricantes();
                    refrescarFabricantes();
                }
                break;
        }
    }

    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (!e.getValueIsAdjusting()) {
            int fila = vista.fabricantesTabla.getSelectedRow();
            if (fila != -1) {
                vista.txtNombreFabricante.setText(String.valueOf(vista.fabricantesTabla.getValueAt(fila, 1)));
                vista.txtPaisFabricante.setText(String.valueOf(vista.fabricantesTabla.getValueAt(fila, 2)));
                vista.fechaFundacion.setDate(Date.valueOf(String.valueOf(vista.fabricantesTabla.getValueAt(fila, 3))).toLocalDate());
                vista.comboTipoFabricante.setSelectedItem(String.valueOf(vista.fabricantesTabla.getValueAt(fila, 4)));
                Object descripcion = vista.fabricantesTabla.getValueAt(fila, 5);
                if (descripcion == null) {
                    vista.txtDescripcionFabricante.setText("");
                } else {
                    vista.txtDescripcionFabricante.setText(String.valueOf(descripcion));
                }
            }
        }
    }

    private int idFabricanteSeleccionado() {
        int fila = vista.fabricantesTabla.getSelectedRow();
        return Integer.parseInt(String.valueOf(vista.fabricantesTabla.getValueAt(fila, 0)));
    }

    private boolean comprobarFabricanteVacio() {
        return vista.txtNombreFabricante.getText().isEmpty() ||
                vista.txtPaisFabricante.getText().isEmpty() ||
                vista.fechaFundacion.getText().isEmpty() ||
                vista.comboTipoFabricante.getSelectedIndex() == -1;
    }

    private void borrarCamposFabricantes() {
        vista.txtNombreFabricante.setText("");
        vista.txtPaisFabricante.setText("");
        vista.fechaFundacion.setText("");
        vista.comboTipoFabricante.setSelectedIndex(-1);
        vista.txtDescripcionFabricante.setText("");
    }

    private void refrescarFabricantes() {
        try {
            construirTableModel(modelo.consultarFabricantes(), vista.dtmFabricantes);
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
