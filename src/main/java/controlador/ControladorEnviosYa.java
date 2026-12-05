package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.CentralEnvios;
import vista.VentanaEnviosYa;

/**
 * Controlador. ENTREGADO POR EL DOCENTE: no necesita modificarlo.
 * Lee los datos de la ventana, llama al modelo y muestra lo que el modelo responde.
 * Si un campo numerico no es un numero, se envia -1 al modelo: el modelo debe rechazarlo.
 */
public class ControladorEnviosYa implements ActionListener {

    private CentralEnvios modelo;
    private VentanaEnviosYa vista;

    public ControladorEnviosYa(CentralEnvios modelo, VentanaEnviosYa vista) {
        this.modelo = modelo;
        this.vista = vista;
        this.vista.agregarOyente(this);
    }

    public void iniciar() {
        vista.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "REGISTRAR_VEHICULO":
                vista.mostrar(modelo.registrarVehiculo(vista.getPlaca(), leerDecimal(vista.getCapacidad())));
                break;
            case "VER_ESTADO":
                vista.mostrar(modelo.verEstado());
                break;
            case "REGISTRAR_PAQUETE":
                vista.mostrar(modelo.registrarPaquete(vista.getGuia(), vista.getDestino(), leerDecimal(vista.getPeso())));
                break;
            case "ENVIAR_TALLER":
                vista.mostrar(modelo.enviarATaller(vista.getPlacaTaller()));
                break;
        }
    }

    private int leerEntero(String texto) {
        if (texto.isEmpty()) return -1;
        for (int i = 0; i < texto.length(); i++) {
            if (!Character.isDigit(texto.charAt(i))) return -1;
        }
        return texto.length() > 9 ? -1 : Integer.parseInt(texto);
    }

    private double leerDecimal(String texto) {
        if (texto.isEmpty()) return -1;
        int puntos = 0;
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c == '.') puntos++;
            else if (!Character.isDigit(c)) return -1;
        }
        if (puntos > 1 || texto.equals(".")) return -1;
        return Double.parseDouble(texto);
    }
}
