package com.ldan_dev.clase23_03;

import java.awt.Font;
import java.util.Enumeration;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class MainApp {
    public static void main(String[] args) {
        aplicarZoomInterfaz(30);
        SwingUtilities.invokeLater(() -> new SistemaTransporteUI().setVisible(true));
    }

    private static void aplicarZoomInterfaz(int tamanoFuente) {
        Enumeration<?> claves = UIManager.getDefaults().keys();
        while (claves.hasMoreElements()) {
            Object clave = claves.nextElement();
            Object valor = UIManager.get(clave);
            if (valor instanceof Font fuente) {
                UIManager.put(clave, fuente.deriveFont((float) tamanoFuente));
            }
        }
    }
}
