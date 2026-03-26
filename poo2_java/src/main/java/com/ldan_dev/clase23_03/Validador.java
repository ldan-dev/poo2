package com.ldan_dev.clase23_03;

public class Validador {

    public boolean camposVacios(String... valores) {
        for (String valor : valores) {
            if (valor == null || valor.trim().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public boolean esNumeroValido(String valor) {
        try {
            Double.parseDouble(valor);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public boolean esTextoValido(String valor) {
        return valor != null && valor.trim().length() >= 2;
    }

    public boolean esKilometrajeValido(double kilometraje) {
        return kilometraje >= 0;
    }

    public boolean esRendimientoValido(double rendimiento) {
        return rendimiento > 0;
    }
}
