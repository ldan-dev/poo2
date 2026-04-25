package com.ldan_dev.clase23_03;

import java.util.List;
import javax.swing.JComboBox;

public final class ListaOpcionesUtil {

    private ListaOpcionesUtil() {
    }

    public static JComboBox<String> crearComboConPlaceholder(List<String> opciones, String placeholder) {
        JComboBox<String> combo = new JComboBox<>();
        combo.addItem(placeholder);

        if (opciones != null) {
            for (String opcion : opciones) {
                if (opcion != null) {
                    String valor = opcion.trim();
                    if (!valor.isEmpty() && !existeValor(combo, valor)) {
                        combo.addItem(valor);
                    }
                }
            }
        }

        combo.setSelectedIndex(0);
        return combo;
    }

    public static boolean seleccionValida(JComboBox<String> combo, String placeholder) {
        Object seleccionado = combo.getSelectedItem();
        return seleccionado != null && !placeholder.equals(seleccionado.toString());
    }

    public static void seleccionarOAgregar(JComboBox<String> combo, String valor) {
        if (valor == null) {
            combo.setSelectedIndex(0);
            return;
        }

        String valorLimpio = valor.trim();
        if (valorLimpio.isEmpty()) {
            combo.setSelectedIndex(0);
            return;
        }

        if (!existeValor(combo, valorLimpio)) {
            combo.addItem(valorLimpio);
        }

        combo.setSelectedItem(valorLimpio);
    }

    private static boolean existeValor(JComboBox<String> combo, String valor) {
        String valorLimpio = valor.trim();
        for (int i = 0; i < combo.getItemCount(); i++) {
            String item = combo.getItemAt(i);
            if (item != null && item.trim().equalsIgnoreCase(valorLimpio)) {
                return true;
            }
        }
        return false;
    }
}