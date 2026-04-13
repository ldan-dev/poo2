package com.ldan_dev.clase23_03;

import javax.swing.SwingUtilities;

public class MainApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SistemaTransporteUI().setVisible(true));
    }
}
