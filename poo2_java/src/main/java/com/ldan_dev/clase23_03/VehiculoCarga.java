package com.ldan_dev.clase23_03;

public class VehiculoCarga extends Vehiculo {

    private static final double CAPACIDAD_BASE_KG = 500.0;
    private double capacidadKg;

    public VehiculoCarga() {
        this.capacidadKg = CAPACIDAD_BASE_KG;
    }

    public VehiculoCarga(String marca, String modelo, double kilometraje, double rendimientoKmLitro,
                         String operador, String combustible, double capacidadKg) {
        super(marca, modelo, kilometraje, rendimientoKmLitro, operador, combustible);
        this.capacidadKg = capacidadKg;
    }

    public double getCapacidadKg() {
        return capacidadKg;
    }

    public void setCapacidadKg(double capacidadKg) {
        this.capacidadKg = capacidadKg;
    }

    public String mostrarResumenCarga() {
        return super.mostrarResumen(true) + ", Capacidad: " + capacidadKg + " kg";
    }

    public String mostrarResumenCarga(String etiqueta) {
        return etiqueta + ": " + mostrarResumenCarga();
    }
}
