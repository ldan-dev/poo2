package com.ldan_dev.clase23_03;

import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

public class VentanaOperador extends JFrame {

    private JLabel lblIdValor;
    private JLabel lblNombreValor;
    private JLabel lblEdadValor;
    private JLabel lblLicenciaValor;
    private JLabel lblAntiguedadValor;
    private JLabel lblSalarioValor;

    public VentanaOperador(Operador operador) {
        configurarVentana();
        inicializarComponentes(operador);
    }

    private void configurarVentana() {
        setTitle("Información del operador");
        setSize(420, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
    }

    private void inicializarComponentes(Operador operador) {
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(new EmptyBorder(15, 15, 15, 15));

        Font fuente = new Font("Arial", Font.PLAIN, 14);

        JLabel lblId = new JLabel("ID:");
        JLabel lblNombre = new JLabel("Nombre:");
        JLabel lblEdad = new JLabel("Edad:");
        JLabel lblLicencia = new JLabel("Tipo de licencia:");
        JLabel lblAntiguedad = new JLabel("Antigüedad:");
        JLabel lblSalario = new JLabel("Salario:");

        lblId.setFont(fuente);
        lblNombre.setFont(fuente);
        lblEdad.setFont(fuente);
        lblLicencia.setFont(fuente);
        lblAntiguedad.setFont(fuente);
        lblSalario.setFont(fuente);

        lblIdValor = new JLabel(String.valueOf(operador.getId()));
        lblNombreValor = new JLabel(operador.getNombre());
        lblEdadValor = new JLabel(String.valueOf(operador.getEdad()));
        lblLicenciaValor = new JLabel(operador.getTipoLicencia());
        lblAntiguedadValor = new JLabel(operador.getAntiguedad() + " años");
        lblSalarioValor = new JLabel("$ " + operador.getSalario());

        lblIdValor.setFont(fuente);
        lblNombreValor.setFont(fuente);
        lblEdadValor.setFont(fuente);
        lblLicenciaValor.setFont(fuente);
        lblAntiguedadValor.setFont(fuente);
        lblSalarioValor.setFont(fuente);

        panel.add(lblId);
        panel.add(lblIdValor);

        panel.add(lblNombre);
        panel.add(lblNombreValor);

        panel.add(lblEdad);
        panel.add(lblEdadValor);

        panel.add(lblLicencia);
        panel.add(lblLicenciaValor);

        panel.add(lblAntiguedad);
        panel.add(lblAntiguedadValor);

        panel.add(lblSalario);
        panel.add(lblSalarioValor);

        add(panel);
    }
}