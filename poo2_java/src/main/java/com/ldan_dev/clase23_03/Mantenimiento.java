package com.ldan_dev.clase23_03;

public class Mantenimiento {

    private int id;
    private String fecha;
    private String vehiculo;
    private String operador;
    private String tipoMantenimiento;
    private double kilometraje;
    private double costo;
    private String observaciones;

    public Mantenimiento() {
    }

    public Mantenimiento(int id, String fecha, String vehiculo, String operador, String tipoMantenimiento, double kilometraje, double costo, String observaciones) {
        this.id = id;
        this.fecha = fecha;
        this.vehiculo = vehiculo;
        this.operador = operador;
        this.tipoMantenimiento = tipoMantenimiento;
        this.kilometraje = kilometraje;
        this.costo = costo;
        this.observaciones = observaciones;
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

    public String getVehiculo() {
        return vehiculo;
    }

    public void setVehiculo(String vehiculo) {
        this.vehiculo = vehiculo;
    }

    public String getOperador() {
        return operador;
    }

    public void setOperador(String operador) {
        this.operador = operador;
    }

    public String getTipoMantenimiento() {
        return tipoMantenimiento;
    }

    public void setTipoMantenimiento(String tipoMantenimiento) {
        this.tipoMantenimiento = tipoMantenimiento;
    }

    public double getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(double kilometraje) {
        this.kilometraje = kilometraje;
    }

    public double getCosto() {
        return costo;
    }

    public void setCosto(double costo) {
        this.costo = costo;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}