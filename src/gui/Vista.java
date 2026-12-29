package gui;

import base.enums.TiposFabricante;
import com.github.lgooddatepicker.components.DatePicker;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Vista extends JFrame {
    private final static String TITULO_FRAME = "NEO-CITY IMPLANT REGISTRY";
    JPanel panel1;
    JTabbedPane tabbedPane1;

    JPanel JPanelFabricante;
    JTextField txtNombreFabricante;
    JTextField txtPaisFabricante;
    DatePicker fechaFundacion;
    JComboBox comboTipoFabricante;
    JTextField txtDescripcionFabricante;
    JButton btnFabricantesAnadir;
    JButton btnFabricantesModificar;
    JButton btnFabricantesEliminar;
    JTable fabricantesTabla;

    JPanel JPanelCiudadano;
    JTextField txtNombreCiudadano;
    JTextField txtApellidosCiudadano;
    DatePicker fechaNacimiento;
    JTextField txtDniCiudadano;
    JTextField txtEmailCiudadano;
    JButton btnCiudadanosAnadir;
    JButton btnCiudadanosModificar;
    JButton btnCiudadanosEliminar;
    JTable ciudadanosTabla;

    DefaultTableModel dtmFabricantes;
    DefaultTableModel dtmCiudadanos;

    public Vista() {
        super(TITULO_FRAME);
        initFrame();
    }

    private void initFrame() {
        this.setContentPane(panel1);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.pack();
        this.setSize(new Dimension(this.getWidth() + 300, this.getHeight() + 100));
        this.setLocationRelativeTo(null);
        setEnumComboBox();
        setTableModels();
        this.setVisible(true);
    }

    private void setEnumComboBox() {
        for (TiposFabricante constante : TiposFabricante.values()) {
            comboTipoFabricante.addItem(constante.getValor());
        }
        comboTipoFabricante.setSelectedIndex(-1);
    }

    private void setTableModels() {
        dtmFabricantes = new DefaultTableModel();
        fabricantesTabla.setModel(dtmFabricantes);
        dtmCiudadanos = new DefaultTableModel();
        ciudadanosTabla.setModel(dtmCiudadanos);
    }
}
