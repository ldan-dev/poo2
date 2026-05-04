package com.ldan_dev.examen_1;

public abstract class ExpedienteClinico {

    private int id;
    private int folio_paciente;
    private int folio_medico;
    private String fecha;

    public ExpedienteClinico() {
    }

    public ExpedienteClinico(int id, int folio_paciente, int folio_medico, String fecha) {
        this.id = id;
        this.folio_paciente = folio_paciente;
        this.folio_medico = folio_medico;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getFolio_paciente() {
        return folio_paciente;
    }

    public void setFolio_paciente(int folio_paciente) {
        this.folio_paciente = folio_paciente;
    }

    public int getFolio_medico() {
        return folio_medico;
    }

    public void setFolio_medico(int folio_medico) {
        this.folio_medico = folio_medico;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}