package gui;

import util.Util;

import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.Vector;

public class Controlador implements ActionListener {
    private Modelo modelo;
    private Vista vista;

    public Controlador(Modelo modelo, Vista vista) {
        this.modelo = modelo;
        this.vista = vista;
        addActionListeners(this);
        if (modelo.conectar()) {
            refrescarFabricantes();
        } else {
            Util.showErrorAlert("No se ha podido conectar con MySQL.\nComprueba que el servidor está encendido, " +
                    "que el usuario y la contraseña son correctos y que existe la base de datos neocity.");
        }
    }

    private void addActionListeners(ActionListener listener) {
        vista.btnFabricantesAnadir.addActionListener(listener);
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
        }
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
