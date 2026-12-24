package gui;

import util.Util;

public class Controlador {
    private Modelo modelo;
    private Vista vista;

    public Controlador(Modelo modelo, Vista vista) {
        this.modelo = modelo;
        this.vista = vista;
        if (modelo.conectar()) {
            Util.showInfoAlert("Conexión establecida con MySQL");
        } else {
            Util.showErrorAlert("No se ha podido conectar con MySQL.\nComprueba que el servidor está encendido y que el usuario y la contraseña son correctos.");
        }
    }
}
