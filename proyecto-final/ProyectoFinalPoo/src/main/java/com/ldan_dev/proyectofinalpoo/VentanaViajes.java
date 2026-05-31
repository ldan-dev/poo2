/*
 * AVIÑA NERI LEONARDO DANIEL
 * Fecha: 30/05/2026  (dd/mm/aaaa)
 * MAJOR: LIDIA
 * Universidad de Guanajuato - Campus Irapuato-Salamanca
 * Email: ld.avinaneri@ugto.mx
 * UDA: Programación Orientada A Objetos 2
 * DESCRIPTION: Prototipo de modulo de viajes (version antigua).
 */

package com.ldan_dev.proyectofinalpoo;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.JTextField;

public class VentanaViajes
extends JPanel {
    public VentanaViajes() {
        this.setLayout(new BorderLayout());
        this.setBackground(Color.WHITE);
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", 1, 13));
        tabbedPane.addTab("1. General", this.crearPanelGeneral());
        tabbedPane.addTab("2. Cliente", this.crearPanelCliente());
        this.add((Component)tabbedPane, "Center");
    }

    private JPanel crearPanelBase(int filas) {
        JPanel panel = new JPanel(new GridLayout(filas, 2, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(Color.WHITE);
        return panel;
    }

    private JPanel crearPanelGeneral() {
        JPanel panel = this.crearPanelBase(5);
        panel.add(new JLabel("ID Viaje:"));
        panel.add(new JTextField());
        panel.add(new JLabel("Fecha de creaci\u00f3n:"));
        panel.add(new JTextField());
        panel.add(new JLabel("Tipo de viaje:"));
        panel.add(new JComboBox<String>(new String[]{"Local", "For\u00e1neo", "Urgente", "Especial"}));
        panel.add(new JLabel("Estatus del viaje:"));
        panel.add(new JComboBox<String>(new String[]{"Programado", "Asignado", "En tr\u00e1nsito", "Finalizado"}));
        panel.add(new JLabel("Prioridad:"));
        panel.add(new JComboBox<String>(new String[]{"Normal", "Alta", "Urgente"}));
        return panel;
    }

    private JPanel crearPanelCliente() {
        JPanel panel = this.crearPanelBase(6);
        panel.add(new JLabel("Cliente / Empresa:"));
        panel.add(new JTextField());
        panel.add(new JLabel("Contacto solicitante:"));
        panel.add(new JTextField());
        panel.add(new JLabel("Tel\u00e9fono:"));
        panel.add(new JTextField());
        String[] estadosMexico = {"Aguascalientes", "Baja California", "Baja California Sur", "Campeche", "Chiapas", "Chihuahua", "Coahuila", "Colima", "Ciudad de México", "Durango", "Guanajuato", "Guerrero", "Hidalgo", "Jalisco", "Estado de México", "Michoacán", "Morelos", "Nayarit", "Nuevo León", "Oaxaca", "Puebla", "Querétaro", "Quintana Roo", "San Luis Potosí", "Sinaloa", "Sonora", "Tabasco", "Tamaulipas", "Tlaxcala", "Veracruz", "Yucatán", "Zacatecas"};
        panel.add(new JLabel("Origen (Estado):"));
        panel.add(new JComboBox<String>(estadosMexico));
        panel.add(new JLabel("Destino (Estado):"));
        panel.add(new JComboBox<String>(estadosMexico));
        panel.add(new JLabel("Tipo de mercanc\u00eda:"));
        panel.add(new JTextField());
        return panel;
    }
}

