/*
 * Decompiled with CFR 0.152.
 */
package com.verohdz.sistematransporteui3;

import com.verohdz.sistematransporteui3.Combustible;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelCombustibleUtil {
    private static final String ARCHIVO = "combustible.xlsx";

    public static void guardarCombustible(Combustible combustible) {
        try {
            int i;
            Sheet hoja;
            XSSFWorkbook libro;
            File archivo = new File(ARCHIVO);
            if (archivo.exists()) {
                FileInputStream fis = new FileInputStream(archivo);
                libro = new XSSFWorkbook(fis);
                hoja = libro.getSheet("Combustible");
            } else {
                libro = new XSSFWorkbook();
                hoja = libro.createSheet("Combustible");
                Row encabezado = hoja.createRow(0);
                String[] columnas = new String[]{"ID Registro", "Fecha", "Hora", "ID Vehiculo", "Placas", "Marca", "Modelo", "Operador", "Tipo Combustible", "Litros", "Costo Litro", "Total", "Kilometraje Inicial", "Kilometraje Final", "Kilometros Recorridos", "Rendimiento", "Gasolinera", "Metodo Pago", "Observaciones"};
                for (i = 0; i < columnas.length; ++i) {
                    encabezado.createCell(i).setCellValue(columnas[i]);
                }
            }
            int ultimaFila = hoja.getLastRowNum();
            Row fila = hoja.createRow(ultimaFila + 1);
            fila.createCell(0).setCellValue(combustible.getIdRegistro());
            fila.createCell(1).setCellValue(combustible.getFecha());
            fila.createCell(2).setCellValue(combustible.getHora());
            fila.createCell(3).setCellValue(combustible.getIdVehiculo());
            fila.createCell(4).setCellValue(combustible.getPlacas());
            fila.createCell(5).setCellValue(combustible.getMarca());
            fila.createCell(6).setCellValue(combustible.getModelo());
            fila.createCell(7).setCellValue(combustible.getOperador());
            fila.createCell(8).setCellValue(combustible.getTipoCombustible());
            fila.createCell(9).setCellValue(combustible.getLitros());
            fila.createCell(10).setCellValue(combustible.getCostoLitro());
            fila.createCell(11).setCellValue(combustible.getTotal());
            fila.createCell(12).setCellValue(combustible.getKilometrajeInicial());
            fila.createCell(13).setCellValue(combustible.getKilometrajeFinal());
            fila.createCell(14).setCellValue(combustible.getKilometrosRecorridos());
            fila.createCell(15).setCellValue(combustible.getRendimiento());
            fila.createCell(16).setCellValue(combustible.getGasolinera());
            fila.createCell(17).setCellValue(combustible.getMetodoPago());
            fila.createCell(18).setCellValue(combustible.getObservaciones());
            for (i = 0; i < 19; ++i) {
                hoja.autoSizeColumn(i);
            }
            FileOutputStream fos = new FileOutputStream(ARCHIVO);
            libro.write(fos);
            fos.close();
            libro.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}

