/*
 * Decompiled with CFR 0.152.
 */
package com.ldan_dev.proyectofinalpoo;

import com.ldan_dev.proyectofinalpoo.Vehiculo;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelVehiculoUtil {
    private static final String ARCHIVO = "SistemaTransporte.xlsx";

    public static void guardarVehiculo(Vehiculo vehiculo) {
        try {
            Sheet hoja;
            XSSFWorkbook libro;
            File archivo = new File(ARCHIVO);
            if (archivo.exists()) {
                FileInputStream fis = new FileInputStream(archivo);
                libro = new XSSFWorkbook(fis);
                fis.close();
                hoja = libro.getSheet("Vehiculos");
                if (hoja == null) {
                    hoja = libro.createSheet("Vehiculos");
                    ExcelVehiculoUtil.crearEncabezados(hoja);
                }
            } else {
                libro = new XSSFWorkbook();
                hoja = libro.createSheet("Vehiculos");
                ExcelVehiculoUtil.crearEncabezados(hoja);
            }
            int ultimaFila = hoja.getLastRowNum();
            Row fila = hoja.createRow(ultimaFila + 1);
            fila.createCell(0).setCellValue(vehiculo.getIdVehiculo());
            fila.createCell(1).setCellValue(vehiculo.getPlacas());
            fila.createCell(2).setCellValue(vehiculo.getMarca());
            fila.createCell(3).setCellValue(vehiculo.getModelo());
            fila.createCell(4).setCellValue(vehiculo.getVersion());
            fila.createCell(5).setCellValue(vehiculo.getColor());
            fila.createCell(6).setCellValue(vehiculo.getKilometraje());
            fila.createCell(7).setCellValue(vehiculo.getRendimiento());
            fila.createCell(8).setCellValue(vehiculo.getSeguro());
            fila.createCell(9).setCellValue(vehiculo.getVencimientoSeguro());
            fila.createCell(10).setCellValue(vehiculo.getUltimoMantenimiento());
            fila.createCell(11).setCellValue(vehiculo.getEstado());
            fila.createCell(12).setCellValue(vehiculo.getRutaFoto());
            FileOutputStream fos = new FileOutputStream(ARCHIVO);
            libro.write(fos);
            fos.close();
            libro.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void crearEncabezados(Sheet hoja) {
        Row encabezado = hoja.createRow(0);
        String[] columnas = new String[]{"ID Vehiculo", "Placas", "Marca", "Modelo", "Version", "Color", "Kilometraje", "Rendimiento", "Seguro", "Vencimiento Seguro", "Ultimo Mantenimiento", "Estado", "Ruta Foto"};
        for (int i = 0; i < columnas.length; ++i) {
            encabezado.createCell(i).setCellValue(columnas[i]);
        }
    }
}

