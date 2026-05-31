/*
 * AVIÑA NERI LEONARDO DANIEL
 * Fecha: 30/05/2026  (dd/mm/aaaa)
 * MAJOR: LIDIA
 * Universidad de Guanajuato - Campus Irapuato-Salamanca
 * Email: ld.avinaneri@ugto.mx
 * UDA: Programación Orientada A Objetos 2
 * DESCRIPTION: Clase modelo que define una orden de servicio mecanico en taller.
 */

package com.ldan_dev.proyectofinalpoo;

public class Mantenimiento {
    private String idMantenimiento;
    private String fecha;
    private String hora;
    private String idVehiculo;
    private String placas;
    private String marca;
    private String modelo;
    private String operador;
    private String kilometraje;
    private String tipoMantenimiento;
    private String descripcionFalla;
    private String diagnostico;
    private String trabajoRealizado;
    private String refacciones;
    private String taller;
    private String tecnico;
    private double costoManoObra;
    private double costoRefacciones;
    private double costoTotal;
    private String fechaProximoServicio;
    private String proximoKilometraje;
    private String estado;
    private String observaciones;
    private String rutaFoto;
    private String rutaFactura;

    public Mantenimiento(String idMantenimiento, String fecha, String hora, String idVehiculo, String placas, String marca, String modelo, String operador, String kilometraje, String tipoMantenimiento, String descripcionFalla, String diagnostico, String trabajoRealizado, String refacciones, String taller, String tecnico, double costoManoObra, double costoRefacciones, double costoTotal, String fechaProximoServicio, String proximoKilometraje, String estado, String observaciones, String rutaFoto, String rutaFactura) {
        this.idMantenimiento = idMantenimiento;
        this.fecha = fecha;
        this.hora = hora;
        this.idVehiculo = idVehiculo;
        this.placas = placas;
        this.marca = marca;
        this.modelo = modelo;
        this.operador = operador;
        this.kilometraje = kilometraje;
        this.tipoMantenimiento = tipoMantenimiento;
        this.descripcionFalla = descripcionFalla;
        this.diagnostico = diagnostico;
        this.trabajoRealizado = trabajoRealizado;
        this.refacciones = refacciones;
        this.taller = taller;
        this.tecnico = tecnico;
        this.costoManoObra = costoManoObra;
        this.costoRefacciones = costoRefacciones;
        this.costoTotal = costoTotal;
        this.fechaProximoServicio = fechaProximoServicio;
        this.proximoKilometraje = proximoKilometraje;
        this.estado = estado;
        this.observaciones = observaciones;
        this.rutaFoto = rutaFoto;
        this.rutaFactura = rutaFactura;
    }

    public String getIdMantenimiento() {
        return this.idMantenimiento;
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

    public String getKilometraje() {
        return this.kilometraje;
    }

    public String getTipoMantenimiento() {
        return this.tipoMantenimiento;
    }

    public String getDescripcionFalla() {
        return this.descripcionFalla;
    }

    public String getDiagnostico() {
        return this.diagnostico;
    }

    public String getTrabajoRealizado() {
        return this.trabajoRealizado;
    }

    public String getRefacciones() {
        return this.refacciones;
    }

    public String getTaller() {
        return this.taller;
    }

    public String getTecnico() {
        return this.tecnico;
    }

    public double getCostoManoObra() {
        return this.costoManoObra;
    }

    public double getCostoRefacciones() {
        return this.costoRefacciones;
    }

    public double getCostoTotal() {
        return this.costoTotal;
    }

    public String getFechaProximoServicio() {
        return this.fechaProximoServicio;
    }

    public String getProximoKilometraje() {
        return this.proximoKilometraje;
    }

    public String getEstado() {
        return this.estado;
    }

    public String getObservaciones() {
        return this.observaciones;
    }

    public String getRutaFoto() {
        return this.rutaFoto;
    }

    public String getRutaFactura() {
        return this.rutaFactura;
    }
}

