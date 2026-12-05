
package modelo;

import java.util.ArrayList;

public class Vehiculo {

    private String placa;
    private double capacidad;
    private boolean enTaller;
    private ArrayList<Paquete> paquetes;

    public Vehiculo(String placa, double capacidad) {
        this.placa = placa;
        this.capacidad = capacidad;
        this.enTaller = false;
        paquetes = new ArrayList<>();
    }

    public String getPlaca() {
        return placa;
    }

    public double getCapacidad() {
        return capacidad;
    }

    public boolean isEnTaller() {
        return enTaller;
    }

    public void setEnTaller(boolean enTaller) {
        this.enTaller = enTaller;
    }

    public ArrayList<Paquete> getPaquetes() {
        return paquetes;
    }

    public double calcularCarga() {

        double carga = 0;

        for (Paquete p : paquetes) {
            carga += p.getPeso();
        }

        return carga;
    }

    public double calcularLibre() {
        return capacidad - calcularCarga();
    }
}
