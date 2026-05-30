package com.ldan_dev.examen_1;

public class Paciente {
    private int folio;
    private String nombre;
    private String edad;
    private String sexo;
    private String tipoSanguineo;
    private String telefono;
    private String direccion;

    public Paciente() {

    }

    public Paciente(int folio, String nombre, String edad, String sexo, String tipoSanguineo, String telefono, String direccion) {
        this.folio = folio;
        this.nombre = nombre;
        this.edad = edad;
        this.sexo = sexo;
        this.tipoSanguineo = tipoSanguineo;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    // constructor copia
    public Paciente(Paciente otroPaciente) {
        this(otroPaciente.getFolio(), otroPaciente.getNombre(), otroPaciente.getEdad(), otroPaciente.getSexo(), otroPaciente.getTipoSanguineo(), otroPaciente.getTelefono(), otroPaciente.getDireccion());
    }

    public int getFolio() {
        return folio;
    }

    public void setFolio(int folio) {
        this.folio = folio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getTipoSanguineo() {
        return tipoSanguineo;
    }

    public void setTipoSanguineo(String tipoSanguineo) {
        this.tipoSanguineo = tipoSanguineo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return folio + ", " + nombre + ", " + edad + ", " + sexo + ", " + tipoSanguineo + ", " + telefono + ", " + direccion;
    }
    
    
}
