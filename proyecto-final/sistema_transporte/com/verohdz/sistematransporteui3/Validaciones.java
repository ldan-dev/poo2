/*
 * Decompiled with CFR 0.152.
 */
package com.verohdz.sistematransporteui3;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JTextField;

public class Validaciones {
    public static void soloLetras(JTextField campo) {
        campo.addKeyListener(new KeyAdapter(){

            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isLetter(c) && c != ' ') {
                    e.consume();
                }
            }
        });
    }

    public static void soloNumeros(JTextField campo) {
        campo.addKeyListener(new KeyAdapter(){

            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c)) {
                    e.consume();
                }
            }
        });
    }

    private boolean alfanumerico(String texto) {
        return texto.matches("[a-zA-Z0-9]+");
    }

    public static void soloDecimales(JTextField campo) {
        campo.addKeyListener(new KeyAdapter(){

            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != '.') {
                    e.consume();
                }
            }
        });
    }
}

