package com.ldan_dev.clase23_03;

public class ReporteIncidente {

    private int id;
    private String fecha;
    private String unidad;
    private String operador;
    private String tipoReporte;
    private String lugar;
    private String descripcion;
    private String estado;
    private String observaciones;

    public ReporteIncidente() {
    }

    public ReporteIncidente(int id, String fecha, String unidad, String operador, String tipoReporte, String lugar, String descripcion, String estado, String observaciones) {
        this.id = id;
        this.fecha = fecha;
        this.unidad = unidad;
        this.operador = operador;
        this.tipoReporte = tipoReporte;
        this.lugar = lugar;
        this.descripcion = descripcion;
        this.estado = estado;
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

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    public String getOperador() {
        return operador;
    }

    public void setOperador(String operador) {
        this.operador = operador;
    }

    public String getTipoReporte() {
        return tipoReporte;
    }

    public void setTipoReporte(String tipoReporte) {
        this.tipoReporte = tipoReporte;
    }

    public String getLugar() {
        return lugar;
    }

    public void setLugar(String lugar) {
        this.lugar = lugar;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }
}
