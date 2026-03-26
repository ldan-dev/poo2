package com.ldan_dev.clase23_03;

public class Vehiculo {

    private String marca;
    private String modelo;
    private double kilometraje;
    private double rendimientoKmLitro;
    private String operador;
    private String combustible;

    public Vehiculo() {
    }

    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public Vehiculo(String marca, String modelo, double kilometraje, double rendimientoKmLitro, String operador, String combustible) {
        this.marca = marca;
        this.modelo = modelo;
        this.kilometraje = kilometraje;
        this.rendimientoKmLitro = rendimientoKmLitro;
        this.operador = operador;
        this.combustible = combustible;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(double kilometraje) {
        this.kilometraje = kilometraje;
    }

    public double getRendimientoKmLitro() {
        return rendimientoKmLitro;
    }

    public void setRendimientoKmLitro(double rendimientoKmLitro) {
        this.rendimientoKmLitro = rendimientoKmLitro;
    }

    public String getOperador() {
        return operador;
    }

    public void setOperador(String operador) {
        this.operador = operador;
    }

    public String getCombustible() {
        return combustible;
    }

    public void setCombustible(String combustible) {
        this.combustible = combustible;
    }

    // Sobrecarga de métodos
    public double calcularLitrosConsumidos() {
        if (rendimientoKmLitro <= 0) {
            return 0;
        }
        return kilometraje / rendimientoKmLitro;
    }

    public double calcularLitrosConsumidos(double kilometrosRecorridos) {
        if (rendimientoKmLitro <= 0) {
            return 0;
        }
        return kilometrosRecorridos / rendimientoKmLitro;
    }

    public double calcularCostoCombustible(double precioLitro) {
        return calcularLitrosConsumidos() * precioLitro;
    }

    public double calcularCostoCombustible(double kilometrosRecorridos, double precioLitro) {
        return calcularLitrosConsumidos(kilometrosRecorridos) * precioLitro;
    }

    public String mostrarResumen() {
        return "Marca: " + marca + ", Modelo: " + modelo + ", Operador: " + operador;
    }

    public String mostrarResumen(boolean incluirConsumo) {
        if (incluirConsumo) {
            return mostrarResumen() + ", Litros estimados: " + String.format("%.2f", calcularLitrosConsumidos());
        }
        return mostrarResumen();
    }

    /** Serializa el vehículo como línea CSV (Identificador,Marca,Modelo,Version,Operador,Kilometraje,RendimientoKm,Combustible) */
    public String toLine() {
        return String.join(",",
            "",                                          // Identificador (vacío por defecto)
            marca != null ? marca : "",
            modelo != null ? modelo : "",
            "",                                          // Version (vacío por defecto)
            operador != null ? operador : "",
            String.valueOf(kilometraje),
            String.valueOf(rendimientoKmLitro),
            combustible != null ? combustible : ""
        );
    }
}
