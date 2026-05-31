/*
 * AVIÑA NERI LEONARDO DANIEL
 * Fecha: 30/05/2026  (dd/mm/aaaa)
 * MAJOR: LIDIA
 * Universidad de Guanajuato - Campus Irapuato-Salamanca
 * Email: ld.avinaneri@ugto.mx
 * UDA: Programación Orientada A Objetos 2
 * DESCRIPTION: Clase modelo que representa las propiedades de un vehiculo de transporte.
 */

package com.ldan_dev.proyectofinalpoo;

public class Vehiculo {
    private String idVehiculo;
    private String placas;
    private String marca;
    private String modelo;
    private String version;
    private String color;
    private String kilometraje;
    private String rendimiento;
    private String seguro;
    private String vencimientoSeguro;
    private String ultimoMantenimiento;
    private String estado;
    private String rutaFoto;

    public Vehiculo(String idVehiculo, String placas, String marca, String modelo, String version, String color, String kilometraje, String rendimiento, String seguro, String vencimientoSeguro, String ultimoMantenimiento, String estado, String rutaFoto) {
        this.idVehiculo = idVehiculo;
        this.placas = placas;
        this.marca = marca;
        this.modelo = modelo;
        this.version = version;
        this.color = color;
        this.kilometraje = kilometraje;
        this.rendimiento = rendimiento;
        this.seguro = seguro;
        this.vencimientoSeguro = vencimientoSeguro;
        this.ultimoMantenimiento = ultimoMantenimiento;
        this.estado = estado;
        this.rutaFoto = rutaFoto;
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

    public String getVersion() {
        return this.version;
    }

    public String getColor() {
        return this.color;
    }

    public String getKilometraje() {
        return this.kilometraje;
    }

    public String getRendimiento() {
        return this.rendimiento;
    }

    public String getSeguro() {
        return this.seguro;
    }

    public String getVencimientoSeguro() {
        return this.vencimientoSeguro;
    }

    public String getUltimoMantenimiento() {
        return this.ultimoMantenimiento;
    }

    public String getEstado() {
        return this.estado;
    }

    public String getRutaFoto() {
        return this.rutaFoto;
    }
}

