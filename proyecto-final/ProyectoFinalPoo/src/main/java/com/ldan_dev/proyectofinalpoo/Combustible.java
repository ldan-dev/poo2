/*
 * AVIÑA NERI LEONARDO DANIEL
 * Fecha: 30/05/2026  (dd/mm/aaaa)
 * MAJOR: LIDIA
 * Universidad de Guanajuato - Campus Irapuato-Salamanca
 * Email: ld.avinaneri@ugto.mx
 * UDA: Programación Orientada A Objetos 2
 * DESCRIPTION: Clase modelo que estructura los datos de cargas de gasolina y rendimiento.
 */

package com.ldan_dev.proyectofinalpoo;

public class Combustible {
    private String idRegistro;
    private String fecha;
    private String hora;
    private String idVehiculo;
    private String placas;
    private String marca;
    private String modelo;
    private String operador;
    private String tipoCombustible;
    private double litros;
    private double costoLitro;
    private double total;
    private double kilometrajeInicial;
    private double kilometrajeFinal;
    private double kilometrosRecorridos;
    private double rendimiento;
    private String gasolinera;
    private String metodoPago;
    private String observaciones;

    public Combustible(String idRegistro, String fecha, String hora, String idVehiculo, String placas, String marca, String modelo, String operador, String tipoCombustible, double litros, double costoLitro, double total, double kilometrajeInicial, double kilometrajeFinal, double kilometrosRecorridos, double rendimiento, String gasolinera, String metodoPago, String observaciones) {
        this.idRegistro = idRegistro;
        this.fecha = fecha;
        this.hora = hora;
        this.idVehiculo = idVehiculo;
        this.placas = placas;
        this.marca = marca;
        this.modelo = modelo;
        this.operador = operador;
        this.tipoCombustible = tipoCombustible;
        this.litros = litros;
        this.costoLitro = costoLitro;
        this.total = total;
        this.kilometrajeInicial = kilometrajeInicial;
        this.kilometrajeFinal = kilometrajeFinal;
        this.kilometrosRecorridos = kilometrosRecorridos;
        this.rendimiento = rendimiento;
        this.gasolinera = gasolinera;
        this.metodoPago = metodoPago;
        this.observaciones = observaciones;
    }

    public String getIdRegistro() {
        return this.idRegistro;
    }

    public String getFecha() {
        return this.fecha;
    }

    public String getHora() {
        return this.hora;
    }

    public String getIdVehiculo() {
        return this.idVehiculo;
    }

    public String getPlacas() {
        return this.placas;
    }

    public String getMarca() {
        return this.marca;
    }

    public String getModelo() {
        return this.modelo;
    }

    public String getOperador() {
        return this.operador;
    }

    public String getTipoCombustible() {
        return this.tipoCombustible;
    }

    public double getLitros() {
        return this.litros;
    }

    public double getCostoLitro() {
        return this.costoLitro;
    }

    public double getTotal() {
        return this.total;
    }

    public double getKilometrajeInicial() {
        return this.kilometrajeInicial;
    }

    public double getKilometrajeFinal() {
        return this.kilometrajeFinal;
    }

    public double getKilometrosRecorridos() {
        return this.kilometrosRecorridos;
    }

    public double getRendimiento() {
        return this.rendimiento;
    }

    public String getGasolinera() {
        return this.gasolinera;
    }

    public String getMetodoPago() {
        return this.metodoPago;
    }

    public String getObservaciones() {
        return this.observaciones;
    }
}

