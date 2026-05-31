/*
 * AVIÑA NERI LEONARDO DANIEL
 * Fecha: 30/05/2026  (dd/mm/aaaa)
 * MAJOR: LIDIA
 * Universidad de Guanajuato - Campus Irapuato-Salamanca
 * Email: ld.avinaneri@ugto.mx
 * UDA: Programación Orientada A Objetos 2
 * DESCRIPTION: Prototipo de modulo de asignacion (version antigua).
 */

package com.ldan_dev.proyectofinalpoo;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.GridLayout;
import java.io.File;
import java.io.FileInputStream;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class SolicitudVehiculoUI
extends JFrame {
    private JTextField txtBuscarId;
    private JTextArea txtInfo;
    private JTextField txtVehiculoAsignado;

    public SolicitudVehiculoUI(JTextField txtVehiculoAsignado) {
        this.txtVehiculoAsignado = txtVehiculoAsignado;
        this.iniciarComponentes();
    }

    private void iniciarComponentes() {
        this.setTitle("Solicitud Veh\u00edculo");
        this.setSize(700, 500);
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout());
        JPanel superior = new JPanel(new GridLayout(1, 3, 5, 5));
        this.txtBuscarId = new JTextField();
        JButton btnBuscar = new JButton("Buscar");
        JButton btnAsignar = new JButton("Asignar");
        superior.add(new JLabel("ID Veh\u00edculo"));
        superior.add(this.txtBuscarId);
        superior.add(btnBuscar);
        this.txtInfo = new JTextArea();
        this.txtInfo.setEditable(false);
        JScrollPane scroll = new JScrollPane(this.txtInfo);
        btnBuscar.addActionListener(e -> this.buscarVehiculo());
        btnAsignar.addActionListener(e -> {
            this.txtVehiculoAsignado.setText(this.txtBuscarId.getText());
            JOptionPane.showMessageDialog(this, "Veh\u00edculo asignado");
            this.dispose();
        });
        JPanel sur = new JPanel();
        sur.add(btnAsignar);
        this.add((Component)superior, "North");
        this.add((Component)scroll, "Center");
        this.add((Component)sur, "South");
    }

    private void buscarVehiculo() {
        try {
            File archivo = new File("SistemaTransporte.xlsx");
            FileInputStream fis = new FileInputStream(archivo);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            Sheet hoja = workbook.getSheet("Vehiculos");
            String idBuscar = this.txtBuscarId.getText();
            boolean encontrado = false;
            for (Row fila : hoja) {
                String id;
                if (fila.getRowNum() == 0 || !(id = fila.getCell(0).getStringCellValue()).equals(idBuscar)) continue;
                encontrado = true;
                String info = "ID: " + fila.getCell(0).getStringCellValue() + "\nPlacas: " + fila.getCell(1).getStringCellValue() + "\nN\u00famero Econ\u00f3mico: " + fila.getCell(2).getStringCellValue() + "\nMarca: " + fila.getCell(3).getStringCellValue() + "\nModelo: " + fila.getCell(4).getStringCellValue() + "\nA\u00f1o: " + fila.getCell(5).getNumericCellValue() + "\nColor: " + fila.getCell(6).getStringCellValue() + "\nCombustible: " + fila.getCell(7).getStringCellValue() + "\nRendimiento: " + fila.getCell(8).getNumericCellValue() + "\nKilometraje: " + fila.getCell(9).getNumericCellValue() + "\nOperador: " + fila.getCell(10).getStringCellValue() + "\nEstado: " + fila.getCell(11).getStringCellValue() + "\nRuta Foto: " + fila.getCell(12).getStringCellValue();
                this.txtInfo.setText(info);
                break;
            }
            if (!encontrado) {
                JOptionPane.showMessageDialog(this, "Veh\u00edculo no encontrado");
            }
            workbook.close();
            fis.close();
        }
        catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error");
        }
    }
}

