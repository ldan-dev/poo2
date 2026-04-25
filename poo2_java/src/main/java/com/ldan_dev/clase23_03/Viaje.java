package com.ldan_dev.clase23_03;

public class Viaje {

    private int id;
    private String fecha;
    private String origen;
    private String destino;
    private String operador;
    private String vehiculo;
    private double distanciaKm;
    private double tarifaPorKm;

    public Viaje() {
    }

    public Viaje(int id, String fecha, String origen, String destino, String operador, String vehiculo, double distanciaKm, double tarifaPorKm) {
        this.id = id;
        this.fecha = fecha;
        this.origen = origen;
        this.destino = destino;
        this.operador = operador;
        this.vehiculo = vehiculo;
        this.distanciaKm = distanciaKm;
        this.tarifaPorKm = tarifaPorKm;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getOrigen() {
        return origen;
    }

    public void setOrigen(String origen) {
        this.origen = origen;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getOperador() {
        return operador;
    }

    public void setOperador(String operador) {
        this.operador = operador;
    }

    public String getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(String vehiculo) {
        this.vehiculo = vehiculo;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public void setDistanciaKm(double distanciaKm) {
        this.distanciaKm = distanciaKm;
    }

    public double getTarifaPorKm() {
        return tarifaPorKm;
    }

    public void setTarifaPorKm(double tarifaPorKm) {
        this.tarifaPorKm = tarifaPorKm;
    }

    public double calcularCostoTotal() {
        return distanciaKm * tarifaPorKm;
    }
}