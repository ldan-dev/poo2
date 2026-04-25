package com.ldan_dev.clase23_03;

public class Combustible {

    private int id;
    private String fecha;
    private String vehiculo;
    private String operador;
    private String tipoCombustible;
    private double litros;
    private double precioLitro;

    public Combustible() {
    }

    public Combustible(int id, String fecha, String vehiculo, String operador, String tipoCombustible, double litros, double precioLitro) {
        this.id = id;
        this.fecha = fecha;
        this.vehiculo = vehiculo;
        this.operador = operador;
        this.tipoCombustible = tipoCombustible;
        this.litros = litros;
        this.precioLitro = precioLitro;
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

    public String getTipoCombustible() {
        return tipoCombustible;
    }

    public void setTipoCombustible(String tipoCombustible) {
        this.tipoCombustible = tipoCombustible;
    }

    public double getLitros() {
        return litros;
    }

    public void setLitros(double litros) {
        this.litros = litros;
    }

    public double getPrecioLitro() {
        return precioLitro;
    }

    public void setPrecioLitro(double precioLitro) {
        this.precioLitro = precioLitro;
    }

    public double calcularTotal() {
        return litros * precioLitro;
    }
}