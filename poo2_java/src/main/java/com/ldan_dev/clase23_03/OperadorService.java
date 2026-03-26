package com.ldan_dev.clase23_03;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class OperadorService {

    private static final String ARCHIVO_OPERADORES = "operadores.xlsx";
    private static final String HOJA_OPERADORES = "Operadores";

    public Operador buscarOperadorPorNombre(String nombreBuscado) {
        File archivo = new File(ARCHIVO_OPERADORES);

        if (!archivo.exists()) {
            System.out.println("No existe el archivo: " + ARCHIVO_OPERADORES);
            return null;
        }

        Workbook workbook = null;
        try {
            FileInputStream fis = new FileInputStream(archivo);
            try {
                workbook = new XSSFWorkbook(fis);
            } finally {
                try { fis.close(); } catch (IOException ignored) {}
            }

            Sheet hoja = workbook.getSheet(HOJA_OPERADORES);

            if (hoja == null) {
                System.out.println("No existe la hoja: " + HOJA_OPERADORES);
                return null;
            }

            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);

                if (fila == null) {
                    continue;
                }

                String nombreExcel = formatter.formatCellValue(fila.getCell(1)).trim();

                if (nombreExcel.equalsIgnoreCase(nombreBuscado.trim())) {
                    int id = Integer.parseInt(formatter.formatCellValue(fila.getCell(0)).trim());
                    int edad = Integer.parseInt(formatter.formatCellValue(fila.getCell(2)).trim());
                    String licencia = formatter.formatCellValue(fila.getCell(3)).trim();
                    int antiguedad = Integer.parseInt(formatter.formatCellValue(fila.getCell(4)).trim());
                    double salario = Double.parseDouble(formatter.formatCellValue(fila.getCell(5)).trim());

                    return new Operador(id, nombreExcel, edad, licencia, antiguedad, salario);
                }
            }

        } catch (IOException e) {
        } catch (NumberFormatException e) {
            System.out.println("Error al convertir datos numéricos del archivo Excel.");
        }

        return null;
    }
}