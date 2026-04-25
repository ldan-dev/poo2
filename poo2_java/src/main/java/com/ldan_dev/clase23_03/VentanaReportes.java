package com.ldan_dev.clase23_03;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class VentanaReportes extends JPanel {

    private final ReporteService reporteService;

    private JLabel lblVehiculos;
    private JLabel lblOperadores;
    private JLabel lblViajes;
    private JLabel lblCombustible;
    private JLabel lblMantenimientos;
    private JLabel lblIngresos;
    private JLabel lblGastos;
    private JLabel lblBalance;
    private JTextArea areaDetalle;

    public VentanaReportes() {
        this.reporteService = new ReporteService();
        inicializarComponentes();
        actualizarReporte();
    }

    private void inicializarComponentes() {
        setLayout(new BorderLayout(16, 16));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titulo = new JLabel("Reportes generales del sistema", JLabel.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 30));
        add(titulo, BorderLayout.NORTH);

        JPanel panelResumen = new JPanel(new GridLayout(2, 4, 12, 12));
        panelResumen.setBorder(BorderFactory.createTitledBorder("Indicadores"));

        lblVehiculos = crearTarjeta("Vehículos");
        lblOperadores = crearTarjeta("Operadores");
        lblViajes = crearTarjeta("Viajes");
        lblCombustible = crearTarjeta("Combustible");
        lblMantenimientos = crearTarjeta("Mantenimientos");
        lblIngresos = crearTarjeta("Ingresos viajes");
        lblGastos = crearTarjeta("Gastos totales");
        lblBalance = crearTarjeta("Balance operativo");

        panelResumen.add(lblVehiculos);
        panelResumen.add(lblOperadores);
        panelResumen.add(lblViajes);
        panelResumen.add(lblCombustible);
        panelResumen.add(lblMantenimientos);
        panelResumen.add(lblIngresos);
        panelResumen.add(lblGastos);
        panelResumen.add(lblBalance);

        areaDetalle = new JTextArea();
        areaDetalle.setEditable(false);
        areaDetalle.setFont(new Font("Monospaced", Font.PLAIN, 22));
        areaDetalle.setBorder(BorderFactory.createTitledBorder("Detalle"));

        JButton btnActualizar = new JButton("Actualizar");
        JButton btnExportar = new JButton("Exportar TXT");
        Font fuenteBoton = new Font("SansSerif", Font.BOLD, 18);
        btnActualizar.setFont(fuenteBoton);
        btnExportar.setFont(fuenteBoton);

        btnActualizar.addActionListener(e -> actualizarReporte());
        btnExportar.addActionListener(e -> exportarReporte());

        JPanel panelBotones = new JPanel(new GridLayout(1, 2, 12, 12));
        panelBotones.add(btnActualizar);
        panelBotones.add(btnExportar);

        JPanel centro = new JPanel(new BorderLayout(12, 12));
        centro.add(panelResumen, BorderLayout.NORTH);
        centro.add(new JScrollPane(areaDetalle), BorderLayout.CENTER);
        centro.add(panelBotones, BorderLayout.SOUTH);

        add(centro, BorderLayout.CENTER);
    }

    private JLabel crearTarjeta(String titulo) {
        JLabel etiqueta = new JLabel(titulo + ": 0", JLabel.CENTER);
        etiqueta.setOpaque(true);
        etiqueta.setBackground(new Color(245, 247, 250));
        etiqueta.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(210, 215, 225)),
            BorderFactory.createEmptyBorder(18, 12, 18, 12)
        ));
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, 20));
        return etiqueta;
    }

    private void actualizarReporte() {
        ReporteService.ResumenReporte resumen = reporteService.obtenerResumen();

        lblVehiculos.setText("Vehículos: " + resumen.totalVehiculos);
        lblOperadores.setText("Operadores: " + resumen.totalOperadores + " | Fotos: " + resumen.operadoresConFoto);
        lblViajes.setText("Viajes: " + resumen.totalViajes);
        lblCombustible.setText("Combustible: " + resumen.totalCombustible);
        lblMantenimientos.setText("Mantenimientos: " + resumen.totalMantenimientos);
        lblIngresos.setText("Ingresos viajes: $" + String.format("%.2f", resumen.ingresoViajes));
        lblGastos.setText("Gastos totales: $" + String.format("%.2f", resumen.gastoCombustible + resumen.gastoMantenimiento));
        lblBalance.setText("Balance operativo: $" + String.format("%.2f", resumen.balanceOperativo));

        areaDetalle.setText(reporteService.generarDetalleTexto());
        areaDetalle.setCaretPosition(0);
    }

    private void exportarReporte() {
        try {
            String contenido = reporteService.generarDetalleTexto();
            reporteService.exportarReporte(contenido);
            JOptionPane.showMessageDialog(this, Constantes.MENSAJE_REPORTE_EXITO + "\n" + Constantes.ARCHIVO_REPORTE_TXT);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, Constantes.MENSAJE_REPORTE_ERROR + "\n" + ex.getMessage());
        }
    }
}