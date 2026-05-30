/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.ldan_dev.examen_1;

/**
 * Universidad de Guanajuato - DICIS
 * Carrera: Licenciatura en Ingeniería de Datos e Inteligencia Artificial
 * * @author Leonardo Daniel Aviña Neri
 * @fecha Apr 30, 2026
 * @uda Programación Orientada A Objetos 2
 * @descripcion: [...]
 */
public class Urgencia extends ExpedienteClinico {

    private int tipo_urgencia; // 1, 2, 3 (3 más urgente)

    public Urgencia() {}

    public Urgencia(int id, int folio_paciente, int folio_medico, int tipo_urgencia, String fecha) {
        super(id, folio_paciente, folio_medico, fecha);
        this.tipo_urgencia = tipo_urgencia;
    }

    // constructor copia
    public Urgencia(Urgencia otraUrgencia) {
        super(otraUrgencia.getId(), otraUrgencia.getFolio_paciente(), otraUrgencia.getFolio_medico(), otraUrgencia.getFecha());
        this.tipo_urgencia = otraUrgencia.getTipo_urgencia();
    }

    public int getTipo_urgencia() {
        return tipo_urgencia;
    }

    public void setTipo_urgencia(int tipo_urgencia) {
        this.tipo_urgencia = tipo_urgencia;
    }

    @Override
    public String toString() {
        return getId() + ", " + getFolio_paciente() + ", " + getFolio_medico() + ", " + tipo_urgencia + ", " + getFecha();
    }

    
    
}
