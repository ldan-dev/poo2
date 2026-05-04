package com.ldan_dev.examen_1;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.KeyStroke;

public class SistemaTransporteUI extends JFrame {

    private final JPanel panelContenido;

    public SistemaTransporteUI() {
        setTitle("Sistema de pacientes");
        setSize(1840, 1550);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                confirmarSalida();
            }
        });

        JPanel menu = new JPanel();
        menu.setLayout(new GridLayout(4, 1, 0, 10));
        menu.setBackground(new Color(40, 40, 40));
        menu.setPreferredSize(new Dimension(230, 0));

        String[] opciones = {"Pacientes", "Consultas", "Urgencias", "Salir"};
        for (String opcion : opciones) {
            JButton btn = new JButton(opcion);
            btn.setForeground(Color.WHITE);
            btn.setBackground(new Color(60, 60, 60));
            btn.setFocusPainted(false);
            btn.setFont(new Font("SansSerif", Font.BOLD, 18));
            btn.addActionListener(e -> cargarVista(opcion));
            menu.add(btn);
        }

        panelContenido = new JPanel(new BorderLayout());
        panelContenido.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        mostrarPantallaInicial();
        instalarAtajoF1();

        add(menu, BorderLayout.WEST);
        add(panelContenido, BorderLayout.CENTER);
    }

    private void instalarAtajoF1() {
        JComponent raiz = getRootPane();
        raiz.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke("F1"), "mostrarInicio");
        raiz.getActionMap().put("mostrarInicio", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarPantallaInicial();
            }
        });
    }

    private void mostrarPantallaInicial() {
        panelContenido.removeAll();

        JLabel bienvenida = new JLabel("Bienvenido al sistema de pacientes", JLabel.CENTER);
        bienvenida.setFont(new Font("SansSerif", Font.BOLD, 34));
        panelContenido.add(bienvenida, BorderLayout.CENTER);

        panelContenido.revalidate();
        panelContenido.repaint();
    }

    private void cargarVista(String opcion) {
        if ("Salir".equals(opcion)) {
            confirmarSalida();
            return;
        }

        panelContenido.removeAll();

        if ("Pacientes".equals(opcion)) {
            panelContenido.add(new VentanaPaciente(), BorderLayout.CENTER);
        } else if ("Consultas".equals(opcion)) {
            panelContenido.add(new VentanaConsulta(), BorderLayout.CENTER);
        } else if ("Urgencias".equals(opcion)) {
            panelContenido.add(new ventanaUrgencia(), BorderLayout.CENTER);
        } else {
            JLabel label = new JLabel("Módulo: " + opcion, JLabel.CENTER);
            label.setFont(new Font("SansSerif", Font.BOLD, 22));
            panelContenido.add(label, BorderLayout.CENTER);
        }

        panelContenido.revalidate();
        panelContenido.repaint();
    }

    private void confirmarSalida() {
        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "¿Seguro que deseas salir del sistema?",
                "Confirmar salida",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (respuesta == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}
