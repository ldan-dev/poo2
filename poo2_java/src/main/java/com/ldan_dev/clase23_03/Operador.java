package com.ldan_dev.clase23_03;

public class Operador {
    // ================================
    // ATRIBUTOS (Variables Miembro)
    // ================================
    private String id;
    private String nombre;
    private String apellidoP;
    private String apellidoM;
    private int edad;
    private String sexo;
    private String telefono;
    private String correo;
    private String direccion;
    private String curp;
    private String rfc;
    private String nss;
    private String nacionalidad;
    private double salario;
    private String licencia;
    private int antiguedad;
    private String turno;
    private String contrato;
    private String estado;
    private String usuario;
    private String password;
    private String rol;
    private String rutaFoto;

    // ================================
    // CONSTRUCTOR
    // ================================
    public Operador(String id, String nombre, String apellidoP, String apellidoM,
                   int edad, String sexo, String telefono, String correo,
                   String direccion, String curp, String rfc, String nss,
                   String nacionalidad, double salario, String licencia,
                   int antiguedad, String turno, String contrato, String estado,
                   String usuario, String password, String rol, String rutaFoto) {
        this.id = id;
        this.nombre = nombre;
        this.apellidoP = apellidoP;
        this.apellidoM = apellidoM;
        this.edad = edad;
        this.sexo = sexo;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.curp = curp;
        this.rfc = rfc;
        this.nss = nss;
        this.nacionalidad = nacionalidad;
        this.salario = salario;
        this.licencia = licencia;
        this.antiguedad = antiguedad;
        this.turno = turno;
        this.contrato = contrato;
        this.estado = estado;
        this.usuario = usuario;
        this.password = password;
        this.rol = rol;
        this.rutaFoto = rutaFoto;
    }

    // ================================
    // GETTERS (Funciones Miembro)
    // ================================
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellidoP() { return apellidoP; }
    public String getApellidoM() { return apellidoM; }
    public int getEdad() { return edad; }
    public String getSexo() { return sexo; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
    public String getDireccion() { return direccion; }
    public String getCurp() { return curp; }
    public String getRfc() { return rfc; }
    public String getNss() { return nss; }
    public String getNacionalidad() { return nacionalidad; }
    public double getSalario() { return salario; }
    public String getLicencia() { return licencia; }
    public int getAntiguedad() { return antiguedad; }
    public String getTurno() { return turno; }
    public String getContrato() { return contrato; }
    public String getEstado() { return estado; }
    public String getUsuario() { return usuario; }
    public String getPassword() { return password; }
    public String getRol() { return rol; }
    public String getRutaFoto() { return rutaFoto; }

    // ================================
    // SETTERS
    // ================================
    public void setId(String id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellidoP(String apellidoP) { this.apellidoP = apellidoP; }
    public void setApellidoM(String apellidoM) { this.apellidoM = apellidoM; }
    public void setEdad(int edad) { this.edad = edad; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setCorreo(String correo) { this.correo = correo; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public void setCurp(String curp) { this.curp = curp; }
    public void setRfc(String rfc) { this.rfc = rfc; }
    public void setNss(String nss) { this.nss = nss; }
    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }
    public void setSalario(double salario) { this.salario = salario; }
    public void setLicencia(String licencia) { this.licencia = licencia; }
    public void setAntiguedad(int antiguedad) { this.antiguedad = antiguedad; }
    public void setTurno(String turno) { this.turno = turno; }
    public void setContrato(String contrato) { this.contrato = contrato; }
    public void setEstado(String estado) { this.estado = estado; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public void setPassword(String password) { this.password = password; }
    public void setRol(String rol) { this.rol = rol; }
    public void setFoto(ImageIcon foto) { this.foto = foto; }

    // ================================
    // METODOS DE COMPORTAMIENTO
    // ================================
    public String nombreCompleto() {
        return nombre + " " + apellidoP + " " + apellidoM;
    }

    @Override
    public String toString() {
        return "Operador{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", apellidoP='" + apellidoP + '\'' +
                ", apellidoM='" + apellidoM + '\'' +
                ", edad=" + edad +
                ", licencia='" + licencia + '\'' +
                ", salario=" + salario +
                '}';
    }
}