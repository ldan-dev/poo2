package com.ldan_dev.clase23_03;

public class Operador {
    private int id;
    private String nombre;
    private String nss;
    private int edad;
    private String tipoLicencia;
    private int antiguedad;
    private double salario;
    private String rutaFoto;

    public Operador() {
    }

    public Operador(int id, String nombre, int edad, String tipoLicencia, int antiguedad, double salario) {
        this(id, nombre, "", edad, tipoLicencia, antiguedad, salario);
    }

    public Operador(int id, String nombre, String nss, int edad, String tipoLicencia, int antiguedad, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.nss = nss;
        this.edad = edad;
        this.tipoLicencia = tipoLicencia;
        this.antiguedad = antiguedad;
        this.salario = salario;
    }

    public Operador(int id, String nombre, int edad, String tipoLicencia, int antiguedad, double salario, String rutaFoto) {
        this(id, nombre, "", edad, tipoLicencia, antiguedad, salario, rutaFoto);
    }

    public Operador(int id, String nombre, String nss, int edad, String tipoLicencia, int antiguedad, double salario, String rutaFoto) {
        this(id, nombre, nss, edad, tipoLicencia, antiguedad, salario);
        this.rutaFoto = rutaFoto;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNss() {
        return nss;
    }

    public void setNss(String nss) {
        this.nss = nss;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getTipoLicencia() {
        return tipoLicencia;
    }

    public void setTipoLicencia(String tipoLicencia) {
        this.tipoLicencia = tipoLicencia;
    }

    public int getAntiguedad() {
        return antiguedad;
    }

    public void setAntiguedad(int antiguedad) {
        this.antiguedad = antiguedad;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getRutaFoto() {
        return rutaFoto;
    }

    public void setRutaFoto(String rutaFoto) {
        this.rutaFoto = rutaFoto;
    }
}