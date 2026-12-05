package vista;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Ventana del sistema. ENTREGADA POR EL DOCENTE: no necesita modificarla.
 * Solo captura datos (getters) y muestra resultados (mostrar).
 */
public class VentanaEnviosYa extends JFrame {

    private JTextField txtPlaca;
    private JTextField txtCapacidad;
    private JButton btnRegistrarVehiculo;
    private JButton btnVerEstado;
    private JTextField txtGuia;
    private JTextField txtDestino;
    private JTextField txtPeso;
    private JButton btnRegistrarPaquete;
    private JTextField txtPlacaTaller;
    private JButton btnEnviarTaller;
    private JTextArea areaResultados;

    public VentanaEnviosYa() {
        setTitle("ENVIOSYA - Asignacion de paquetes");
        setSize(980, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        txtPlaca = new JTextField();
        txtPlaca.setName("txtPlaca");
        txtCapacidad = new JTextField();
        txtCapacidad.setName("txtCapacidad");
        btnRegistrarVehiculo = new JButton("Registrar vehiculo");
        btnRegistrarVehiculo.setActionCommand("REGISTRAR_VEHICULO");
        btnVerEstado = new JButton("Ver estado");
        btnVerEstado.setActionCommand("VER_ESTADO");
        txtGuia = new JTextField();
        txtGuia.setName("txtGuia");
        txtDestino = new JTextField();
        txtDestino.setName("txtDestino");
        txtPeso = new JTextField();
        txtPeso.setName("txtPeso");
        btnRegistrarPaquete = new JButton("Registrar paquete");
        btnRegistrarPaquete.setActionCommand("REGISTRAR_PAQUETE");
        txtPlacaTaller = new JTextField();
        txtPlacaTaller.setName("txtPlacaTaller");
        btnEnviarTaller = new JButton("Enviar a taller");
        btnEnviarTaller.setActionCommand("ENVIAR_TALLER");
        areaResultados = new JTextArea();
        areaResultados.setEditable(false);
        areaResultados.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));

        JPanel columna = new JPanel();
        columna.setLayout(new BoxLayout(columna, BoxLayout.Y_AXIS));
        JPanel p1 = new JPanel(new GridLayout(3, 2, 5, 5));
        p1.setBorder(BorderFactory.createTitledBorder("RF1. Vehiculos"));
        p1.add(new JLabel("Placa:"));
        p1.add(txtPlaca);
        p1.add(new JLabel("Capacidad (kg):"));
        p1.add(txtCapacidad);
        p1.add(btnRegistrarVehiculo);
        p1.add(btnVerEstado);
        columna.add(p1);
        JPanel p2 = new JPanel(new GridLayout(4, 2, 5, 5));
        p2.setBorder(BorderFactory.createTitledBorder("RF2. Registrar paquete"));
        p2.add(new JLabel("Guia:"));
        p2.add(txtGuia);
        p2.add(new JLabel("Destino:"));
        p2.add(txtDestino);
        p2.add(new JLabel("Peso (kg):"));
        p2.add(txtPeso);
        p2.add(new JLabel(""));
        p2.add(btnRegistrarPaquete);
        columna.add(p2);
        JPanel p3 = new JPanel(new GridLayout(2, 2, 5, 5));
        p3.setBorder(BorderFactory.createTitledBorder("RF3. Enviar vehiculo a taller"));
        p3.add(new JLabel("Placa:"));
        p3.add(txtPlacaTaller);
        p3.add(new JLabel(""));
        p3.add(btnEnviarTaller);
        columna.add(p3);

        JPanel izquierda = new JPanel(new BorderLayout());
        izquierda.add(columna, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(areaResultados);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultados"));

        setLayout(new BorderLayout(8, 8));
        add(izquierda, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);
    }

    public void agregarOyente(ActionListener oyente) {
        btnRegistrarVehiculo.addActionListener(oyente);
        btnVerEstado.addActionListener(oyente);
        btnRegistrarPaquete.addActionListener(oyente);
        btnEnviarTaller.addActionListener(oyente);
    }

    public String getPlaca() {
        return txtPlaca.getText().trim();
    }
    public String getCapacidad() {
        return txtCapacidad.getText().trim();
    }
    public String getGuia() {
        return txtGuia.getText().trim();
    }
    public String getDestino() {
        return txtDestino.getText().trim();
    }
    public String getPeso() {
        return txtPeso.getText().trim();
    }
    public String getPlacaTaller() {
        return txtPlacaTaller.getText().trim();
    }

    public void mostrar(String texto) {
        areaResultados.append(texto + "\n\n");
        areaResultados.setCaretPosition(areaResultados.getDocument().getLength());
    }
}
