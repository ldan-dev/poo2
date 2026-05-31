/*
 * AVIÑA NERI LEONARDO DANIEL
 * Fecha: 30/05/2026  (dd/mm/aaaa)
 * MAJOR: LIDIA
 * Universidad de Guanajuato - Campus Irapuato-Salamanca
 * Email: ld.avinaneri@ugto.mx
 * UDA: Programación Orientada A Objetos 2
 * DESCRIPTION: Prototipo de modulo de consulta de vehiculos (version antigua).
 */

package com.ldan_dev.proyectofinalpoo;

import java.io.File;
import java.io.FileInputStream;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ConsultaVehiculosUI
extends JFrame {
    private JTable tablaVehiculos;

    public ConsultaVehiculosUI() {
        this.initComponents();
        this.setLocationRelativeTo(null);
        this.cargarVehiculos();
    }

    private void initComponents() {
        this.setTitle("Consulta Vehiculos");
        this.setSize(900, 400);
        this.setDefaultCloseOperation(2);
        this.tablaVehiculos = new JTable();
        this.tablaVehiculos.setModel(new DefaultTableModel(new Object[0][], new String[]{"ID", "Placas", "Marca", "Modelo", "Kilometraje", "Operador", "Estado"}));
        JScrollPane scroll = new JScrollPane(this.tablaVehiculos);
        this.add(scroll);
    }

    private void cargarVehiculos() {
        try {
            DefaultTableModel modelo = (DefaultTableModel)this.tablaVehiculos.getModel();
            modelo.setRowCount(0);
            File archivo = new File("SistemaTransporte.xlsx");
            FileInputStream fis = new FileInputStream(archivo);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            Sheet hoja = workbook.getSheet("Vehiculos");
            if (hoja == null) {
                workbook.close();
                fis.close();
                return;
            }
            int filas = hoja.getLastRowNum();
            for (int i = 1; i <= filas; ++i) {
                Row fila = hoja.getRow(i);
                if (fila == null) continue;
                Object[] datos = new Object[]{fila.getCell(0).getStringCellValue(), fila.getCell(1).getStringCellValue(), fila.getCell(3).getStringCellValue(), fila.getCell(4).getStringCellValue(), fila.getCell(9).getNumericCellValue(), fila.getCell(10).getStringCellValue(), fila.getCell(11).getStringCellValue()};
                modelo.addRow(datos);
            }
            workbook.close();
            fis.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}

