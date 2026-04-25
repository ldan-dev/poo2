package com.ldan_dev.clase23_03;

public class Vehiculo {

    private int id;
    private String marca;
    private String modelo;
    private String version;
    private double kilometraje;
    private double rendimientoKmLitro;
    private String operador;
    private String combustible;

    public Vehiculo() {
    }

    public Vehiculo(String marca, String modelo) {
        this(0, marca, modelo, "", 0.0, 0.0, "", "");
    }

    public Vehiculo(String marca, String modelo, double kilometraje, double rendimientoKmLitro, String operador, String combustible) {
        this(0, marca, modelo, "", kilometraje, rendimientoKmLitro, operador, combustible);
    }

    public Vehiculo(int id, String marca, String modelo, String version, double kilometraje, double rendimientoKmLitro, String operador, String combustible) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.version = version;
        this.kilometraje = kilometraje;
        this.rendimientoKmLitro = rendimientoKmLitro;
        this.operador = operador;
        this.combustible = combustible;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public double getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(double kilometraje) {
        this.kilometraje = kilometraje;
    }

    public double getRendimientoKmLitro() {
        return rendimientoKmLitro;
    }

    public void setRendimientoKmLitro(double rendimientoKmLitro) {
        this.rendimientoKmLitro = rendimientoKmLitro;
    }

    public String getOperador() {
        return operador;
    }

    public void setOperador(String operador) {
        this.operador = operador;
    }

    public String getCombustible() {
        return combustible;
    }

    public void setCombustible(String combustible) {
        this.combustible = combustible;
    }

    // Sobrecarga de métodos
    public double calcularLitrosConsumidos() {
        if (rendimientoKmLitro <= 0) {
            return 0;
        }
        return kilometraje / rendimientoKmLitro;
    }

    public double calcularLitrosConsumidos(double kilometrosRecorridos) {
        if (rendimientoKmLitro <= 0) {
            return 0;
        }
        return kilometrosRecorridos / rendimientoKmLitro;
    }

    public double calcularCostoCombustible(double precioLitro) {
        return calcularLitrosConsumidos() * precioLitro;
    }

    public double calcularCostoCombustible(double kilometrosRecorridos, double precioLitro) {
        return calcularLitrosConsumidos(kilometrosRecorridos) * precioLitro;
    }

    public String mostrarResumen() {
        StringBuilder resumen = new StringBuilder();
        if (id > 0) {
            resumen.append("ID: ").append(id).append(", ");
        }
        resumen.append("Marca: ").append(marca).append(", Modelo: ").append(modelo);
        if (version != null && !version.trim().isEmpty()) {
            resumen.append(", Version: ").append(version);
        }
        resumen.append(", Operador: ").append(operador);
        return resumen.toString();
    }

    public String mostrarResumen(boolean incluirConsumo) {
        if (incluirConsumo) {
            return mostrarResumen() + ", Litros estimados: " + String.format("%.2f", calcularLitrosConsumidos());
        }
        return mostrarResumen();
    }

    /** Serializa el vehículo como línea CSV (Identificador,Marca,Modelo,Version,Operador,Kilometraje,RendimientoKm,Combustible) */
    public String toLine() {
        return String.join(",",
            String.valueOf(id),
            marca != null ? marca : "",
            modelo != null ? modelo : "",
            version != null ? version : "",
            operador != null ? operador : "",
            String.valueOf(kilometraje),
            String.valueOf(rendimientoKmLitro),
            combustible != null ? combustible : ""
        );
    }
}
