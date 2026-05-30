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
public class Consulta extends ExpedienteClinico {
    
    public Consulta(int id, int folio_paciente, int folio_medico, String fecha) {
        super(id, folio_paciente, folio_medico, fecha);
    }

    public Consulta() {}

    // constructor copia
    public Consulta(Consulta otraConsulta) {
        super(otraConsulta.getId(), otraConsulta.getFolio_paciente(), otraConsulta.getFolio_medico(), otraConsulta.getFecha());
    }

    @Override
    public String toString() {
        return getId() + ", " + getFolio_paciente() + ", " + getFolio_medico() + "," + getFecha();
    }
    
    

}
