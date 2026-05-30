package com.ldan_dev.clase23_03;

import javax.swing.JTextField;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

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
        return valor != null && !valor.trim().isEmpty();
    }

    public boolean esKilometrajeValido(double kilometraje) {
        return kilometraje >= 0;
    }

    public boolean esRendimientoValido(double rendimiento) {
        return rendimiento > 0;
    }

    // Métodos estáticos para añadir KeyListeners a JTextField (según especificación del documento)
    public static void soloLetras(JTextField campo) {
        campo.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isLetter(c) && c != ' ' && c != '\b') {
                    e.consume();
                }
            }
        });
    }

    public static void soloNumeros(JTextField campo) {
        campo.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != '\b') {
                    e.consume();
                }
            }
        });
    }

    public static void soloDecimales(JTextField campo) {
        campo.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                String texto = campo.getText();
                if (!Character.isDigit(c) && c != '.' && c != '\b') {
                    e.consume();
                    return;
                }
                if (c == '.' && texto.contains(".")) {
                    e.consume();
                }
            }
        });
    }

    public static void soloAlfanumerico(JTextField campo) {
        campo.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isLetterOrDigit(c) && c != ' ' && c != '\b' && c != '_' && c != '-') {
                    e.consume();
                }
            }
        });
    }
}
