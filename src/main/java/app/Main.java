package app;

import controlador.ControladorEnviosYa;
import modelo.CentralEnvios;
import vista.VentanaEnviosYa;

public class Main {
    public static void main(String[] args) {
        CentralEnvios modelo = new CentralEnvios();
        VentanaEnviosYa vista = new VentanaEnviosYa();
        ControladorEnviosYa controlador = new ControladorEnviosYa(modelo, vista);
        controlador.iniciar();
    }
}
