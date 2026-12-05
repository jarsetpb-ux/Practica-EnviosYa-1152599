package modelo;

/**
 * Clase contenedora del sistema: implemente aqui la logica.
 * Use ArrayList para guardar los objetos. Cree en el paquete modelo las demas clases que necesite.
 * NO cambie el nombre ni los parametros de estos metodos: el controlador los usa tal cual.
 */
import java.util.ArrayList;

public class CentralEnvios {

    private ArrayList<Vehiculo> vehiculos;
    private ArrayList<Paquete> pendientes;

    public CentralEnvios() {
        vehiculos = new ArrayList<>();
        pendientes = new ArrayList<>();
    }
    
    private Vehiculo buscarVehiculo(String placa) {
        for (Vehiculo v : vehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                return v;
            }
        }
        return null;
    }
     private Paquete buscarPaquete(String guia) {
        for (Vehiculo v : vehiculos) {
            for (Paquete p : v.getPaquetes()) {
                if (p.getGuia().equalsIgnoreCase(guia)) {
                    return p;
                }
            }
        }
        for (Paquete p : pendientes) {
            if (p.getGuia().equalsIgnoreCase(guia)) {
                return p;
            }
        }
        return null;
    }
     private Vehiculo buscarMejorVehiculo(double peso) {
        Vehiculo mejor = null;
        double mayorLibre = -1;
        for (Vehiculo v : vehiculos) {
            if (!v.isEnTaller()) {
                double libre = v.calcularLibre();
                if (libre >= peso && libre > mayorLibre) {
                    mayorLibre = libre;
                    mejor = v;
                }
            }
        }
        return mejor;
    }

    public String registrarVehiculo(String placa, double capacidad) {

        placa = placa.trim();

        if (placa.isEmpty()) {
            return "ERROR: la placa es obligatoria";
        }

        if (capacidad < 100 || capacidad > 2000) {
            return "ERROR: capacidad entre 100 y 2000";
        }

        if (buscarVehiculo(placa) != null) {
            return "ERROR: placa repetida";
        }

        Vehiculo nuevo = new Vehiculo(placa, capacidad);
        vehiculos.add(nuevo);

        return "Vehiculo " + placa + " registrado";
    }

    public String verEstado() {

        if (vehiculos.isEmpty() && pendientes.isEmpty()) {
            return "No hay vehiculos ni paquetes";
        }

        String resultado = "";

        if (vehiculos.isEmpty()) {
            resultado += "No hay vehiculos\n";
        }

        for (Vehiculo v : vehiculos) {

            resultado += v.getPlaca() + " ";

            if (v.isEnTaller()) {
                resultado += "EN TALLER, vacio";
            } else {

                resultado += "DISPONIBLE: "
                        + v.calcularCarga() + "/"
                        + v.getCapacidad() + " kg";

                if (v.getPaquetes().isEmpty()) {
                    resultado += ", sin paquetes";
                } else {

                    resultado += ": ";

                    for (int i = 0; i < v.getPaquetes().size(); i++) {

                        resultado += v.getPaquetes().get(i).getGuia();

                        if (i < v.getPaquetes().size() - 1) {
                            resultado += ", ";
                        }
                    }
                }
            }

            resultado += "\n";
        }

        resultado += "Pendientes: ";

        if (pendientes.isEmpty()) {
            resultado += "ninguno";
        } else {

            for (int i = 0; i < pendientes.size(); i++) {

                resultado += pendientes.get(i).getGuia();

                if (i < pendientes.size() - 1) {
                    resultado += ", ";
                }
            }
        }

        return resultado;
    }
    // RF2. Registrar paquete - boton "Registrar paquete"
    public String registrarPaquete(String guia, String destino, double peso) {

        guia = guia.trim();
        destino = destino.trim();

        if (guia.isEmpty() || destino.isEmpty()) {
            return "ERROR: guia y destino son obligatorios";
        }

        if (peso <= 0) {
            return "ERROR: peso mayor que cero";
        }

        if (buscarPaquete(guia) != null) {
            return "ERROR: guia repetida";
        }

        Paquete nuevo = new Paquete(guia, destino, peso);

        Vehiculo mejor = buscarMejorVehiculo(peso);

        if (mejor == null) {
            pendientes.add(nuevo);

            return "Pendiente: no cabe en ninguno";
        }

        mejor.getPaquetes().add(nuevo);

        return "Paquete " + guia + " asignado a "
                + mejor.getPlaca() + " (quedan "
                + mejor.calcularLibre() + " kg)";
    }

    // RF3. Enviar vehiculo a taller - boton "Enviar a taller"
    public String enviarATaller(String placa) {

        placa = placa.trim();

        Vehiculo vehiculo = buscarVehiculo(placa);

        if (vehiculo == null) {
            return "ERROR: " + placa + " no existe";
        }

        if (vehiculo.isEnTaller()) {
            return "ERROR: ya esta en taller";
        }

        ArrayList<Paquete> paquetesTrasladar =
                new ArrayList<>(vehiculo.getPaquetes());

        vehiculo.getPaquetes().clear();
        vehiculo.setEnTaller(true);

        String resultado = "";
        int redistribuidos = 0;
        int quedaronPendientes = 0;

        for (Paquete p : paquetesTrasladar) {

            Vehiculo mejor = buscarMejorVehiculo(p.getPeso());

            if (mejor == null) {

                pendientes.add(p);
                quedaronPendientes++;

                resultado += p.getGuia() + " queda pendiente. ";

            } else {

                mejor.getPaquetes().add(p);
                redistribuidos++;

                resultado += p.getGuia() + " pasa a "
                        + mejor.getPlaca() + ". ";
            }
        }

        resultado += redistribuidos + " redistribuidos, "
                + quedaronPendientes + " pendientes";

        return resultado;
    }
}
