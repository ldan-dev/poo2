package com.ldan_dev.clase23_03;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class VentanaViaje extends JPanel {

    // Campos pestaña General
    private JTextField txtId;
    private JTextField txtFecha;
    private JComboBox<String> cmbTipoViaje;
    private JComboBox<String> cmbEstatus;
    private JComboBox<String> cmbPrioridad;

    // Campos pestaña Cliente
    private JTextField txtCliente;
    private JTextField txtContacto;
    private JTextField txtTelefono;
    private JTextField txtDirCarga;
    private JTextField txtDirDescarga;
    private JTextField txtMercancia;

    private final String EXCEL_PATH = "/home/ldan/Documents/0_uni/4to_sem/poo2/poo2_java/operadores2.xlsx";

    public VentanaViaje() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        // Inicializar componentes
        txtId = new JTextField();
        txtFecha = new JTextField();
        cmbTipoViaje = new JComboBox<>(new String[]{"Local", "Foráneo", "Urgente", "Especial"});
        cmbEstatus = new JComboBox<>(new String[]{"Programado", "Asignado", "En tránsito", "Finalizado"});
        cmbPrioridad = new JComboBox<>(new String[]{"Normal", "Alta", "Urgente"});

        txtCliente = new JTextField();
        txtContacto = new JTextField();
        txtTelefono = new JTextField();
        txtDirCarga = new JTextField();
        txtDirDescarga = new JTextField();
        txtMercancia = new JTextField();

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 13));

        tabbedPane.addTab("1. General", crearPanelGeneral());
        tabbedPane.addTab("2. Cliente", crearPanelCliente());

        add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel crearPanelBase(int filas) {
        JPanel panel = new JPanel(new GridLayout(filas, 2, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panel.setBackground(Color.WHITE);
        return panel;
    }

    private JPanel crearPanelConBotones(JPanel formulario) {
        JPanel contenedor = new JPanel(new BorderLayout());
        contenedor.setBackground(Color.WHITE);
        contenedor.add(formulario, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        panelBotones.setBackground(Color.WHITE);

        JButton btnGuardar = new JButton("Guardar");
        JButton btnLimpiar = new JButton("Limpiar");

        btnGuardar.addActionListener(e -> guardarDatos());
        btnLimpiar.addActionListener(e -> limpiarCampos());

        panelBotones.add(btnGuardar);
        panelBotones.add(btnLimpiar);

        contenedor.add(panelBotones, BorderLayout.SOUTH);
        return contenedor;
    }

    // ================= GENERAL =================
    private JPanel crearPanelGeneral() {
        JPanel panel = crearPanelBase(5);

        panel.add(new JLabel("ID Viaje:"));
        panel.add(txtId);

        panel.add(new JLabel("Fecha de creación:"));
        panel.add(txtFecha);

        panel.add(new JLabel("Tipo de viaje:"));
        panel.add(cmbTipoViaje);

        panel.add(new JLabel("Estatus del viaje:"));
        panel.add(cmbEstatus);

        panel.add(new JLabel("Prioridad:"));
        panel.add(cmbPrioridad);

        return crearPanelConBotones(panel);
    }

    // ================= CLIENTE =================
    private JPanel crearPanelCliente() {
        JPanel panel = crearPanelBase(6);

        panel.add(new JLabel("Cliente / Empresa:"));
        panel.add(txtCliente);

        panel.add(new JLabel("Contacto solicitante:"));
        panel.add(txtContacto);

        panel.add(new JLabel("Teléfono:"));
        panel.add(txtTelefono);

        panel.add(new JLabel("Dirección de carga:"));
        panel.add(txtDirCarga);

        panel.add(new JLabel("Dirección de descarga:"));
        panel.add(txtDirDescarga);

        panel.add(new JLabel("Tipo de mercancía:"));
        panel.add(txtMercancia);

        return crearPanelConBotones(panel);
    }

    private void guardarDatos() {
        File file = new File(EXCEL_PATH);
        Workbook workbook = null;
        Sheet sheet;

        try {
            if (file.exists()) {
                try (FileInputStream fis = new FileInputStream(file)) {
                    workbook = new XSSFWorkbook(fis);
                }
            } else {
                workbook = new XSSFWorkbook();
            }

            sheet = workbook.getSheet("Viajes");
            if (sheet == null) {
                sheet = workbook.createSheet("Viajes");
                Row header = sheet.createRow(0);
                header.createCell(0).setCellValue("ID Viaje");
                header.createCell(1).setCellValue("Fecha");
                header.createCell(2).setCellValue("Tipo Viaje");
                header.createCell(3).setCellValue("Estatus");
                header.createCell(4).setCellValue("Prioridad");
                header.createCell(5).setCellValue("Cliente");
                header.createCell(6).setCellValue("Contacto");
                header.createCell(7).setCellValue("Teléfono");
                header.createCell(8).setCellValue("Dir. Carga");
                header.createCell(9).setCellValue("Dir. Descarga");
                header.createCell(10).setCellValue("Mercancía");
            }

            int lastRowNum = sheet.getLastRowNum();
            Row newRow = sheet.createRow(lastRowNum + 1);

            newRow.createCell(0).setCellValue(txtId.getText());
            newRow.createCell(1).setCellValue(txtFecha.getText());
            newRow.createCell(2).setCellValue(cmbTipoViaje.getSelectedItem() != null ? cmbTipoViaje.getSelectedItem().toString() : "");
            newRow.createCell(3).setCellValue(cmbEstatus.getSelectedItem() != null ? cmbEstatus.getSelectedItem().toString() : "");
            newRow.createCell(4).setCellValue(cmbPrioridad.getSelectedItem() != null ? cmbPrioridad.getSelectedItem().toString() : "");
            newRow.createCell(5).setCellValue(txtCliente.getText());
            newRow.createCell(6).setCellValue(txtContacto.getText());
            newRow.createCell(7).setCellValue(txtTelefono.getText());
            newRow.createCell(8).setCellValue(txtDirCarga.getText());
            newRow.createCell(9).setCellValue(txtDirDescarga.getText());
            newRow.createCell(10).setCellValue(txtMercancia.getText());

            try (FileOutputStream fos = new FileOutputStream(file)) {
                workbook.write(fos);
            }
            if (workbook instanceof java.io.Closeable) {
                ((java.io.Closeable) workbook).close();
            }

            JOptionPane.showMessageDialog(this, "Datos guardados exitosamente en operadores2.xlsx", "Éxito", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar en Excel: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtFecha.setText("");
        cmbTipoViaje.setSelectedIndex(0);
        cmbEstatus.setSelectedIndex(0);
        cmbPrioridad.setSelectedIndex(0);
        txtCliente.setText("");
        txtContacto.setText("");
        txtTelefono.setText("");
        txtDirCarga.setText("");
        txtDirDescarga.setText("");
        txtMercancia.setText("");
    }
}