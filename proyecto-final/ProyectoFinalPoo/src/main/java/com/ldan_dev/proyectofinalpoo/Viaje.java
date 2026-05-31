/*
 * AVIÑA NERI LEONARDO DANIEL
 * Fecha: 30/05/2026  (dd/mm/aaaa)
 * MAJOR: LIDIA
 * Universidad de Guanajuato - Campus Irapuato-Salamanca
 * Email: ld.avinaneri@ugto.mx
 * UDA: Programación Orientada A Objetos 2
 * DESCRIPTION: Clase modelo que encapsula la informacion de un despacho de viaje logistico.
 */

package com.ldan_dev.proyectofinalpoo;

public class Viaje {
    private String idViaje;
    private String fecha;
    private String horaSalida;
    private String horaLlegada;
    private String estado;
    private String idOperador;
    private String nombreOperador;
    private String licencia;
    private String telefono;
    private String idVehiculo;
    private String marca;
    private String modelo;
    private String placas;
    private String ruta;
    private String origen;
    private String destino;
    private String distancia;
    private String tiempoEstimado;
    private String observaciones;

    public Viaje() {}

    public Viaje(String idViaje, String fecha, String horaSalida, String horaLlegada, String estado, String idOperador, String nombreOperador, String licencia, String telefono, String idVehiculo, String marca, String modelo, String placas, String ruta, String origen, String destino, String distancia, String tiempoEstimado, String observaciones) {
        this.idViaje = idViaje;
        this.fecha = fecha;
        this.horaSalida = horaSalida;
        this.horaLlegada = horaLlegada;
        this.estado = estado;
        this.idOperador = idOperador;
        this.nombreOperador = nombreOperador;
        this.licencia = licencia;
        this.telefono = telefono;
        this.idVehiculo = idVehiculo;
        this.marca = marca;
        this.modelo = modelo;
        this.placas = placas;
        this.ruta = ruta;
        this.origen = origen;
        this.destino = destino;
        this.distancia = distancia;
        this.tiempoEstimado = tiempoEstimado;
        this.observaciones = observaciones;
    }

    public String getIdViaje() { return idViaje; }
    public void setIdViaje(String idViaje) { this.idViaje = idViaje; }
    
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    
    public String getHoraSalida() { return horaSalida; }
    public void setHoraSalida(String horaSalida) { this.horaSalida = horaSalida; }
    
    public String getHoraLlegada() { return horaLlegada; }
    public void setHoraLlegada(String horaLlegada) { this.horaLlegada = horaLlegada; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
    public String getIdOperador() { return idOperador; }
    public void setIdOperador(String idOperador) { this.idOperador = idOperador; }
    
    public String getNombreOperador() { return nombreOperador; }
    public void setNombreOperador(String nombreOperador) { this.nombreOperador = nombreOperador; }
    
    public String getLicencia() { return licencia; }
    public void setLicencia(String licencia) { this.licencia = licencia; }
    
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    
    public String getIdVehiculo() { return idVehiculo; }
    public void setIdVehiculo(String idVehiculo) { this.idVehiculo = idVehiculo; }
    
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    
    public String getPlacas() { return placas; }
    public void setPlacas(String placas) { this.placas = placas; }
    
    public String getRuta() { return ruta; }
    public void setRuta(String ruta) { this.ruta = ruta; }
    
    public String getOrigen() { return origen; }
    public void setOrigen(String origen) { this.origen = origen; }
    
    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }
    
    public String getDistancia() { return distancia; }
    public void setDistancia(String distancia) { this.distancia = distancia; }
    
    public String getTiempoEstimado() { return tiempoEstimado; }
    public void setTiempoEstimado(String tiempoEstimado) { this.tiempoEstimado = tiempoEstimado; }
    
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}
