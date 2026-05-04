package com.ldan_dev.examen_1;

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

    public boolean esNumeroValido(int valor) {
        return valor > 0;
    }

    public boolean esNumeroValido(double valor) {
        return valor >= 0;
    }

    public boolean esTextoValido(String valor) {
        return valor != null && !valor.trim().isEmpty();
    }

    public boolean esKilometrajeValido(double kilometraje) {
        return kilometraje >= 0;
    }

    public boolean esRendimientoValido(double rendimiento) {
        return rendimiento > 0;
    }
}
