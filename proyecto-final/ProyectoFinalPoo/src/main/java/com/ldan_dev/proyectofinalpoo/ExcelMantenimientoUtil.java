/*
 * Decompiled with CFR 0.152.
 */
package com.ldan_dev.proyectofinalpoo;

import com.ldan_dev.proyectofinalpoo.Mantenimiento;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelMantenimientoUtil {
    private static final String ARCHIVO = "SistemaTransporte.xlsx";

    public static void guardarMantenimiento(Mantenimiento mantenimiento) {
        try {
            Sheet hoja;
            XSSFWorkbook libro;
            File archivo = new File(ARCHIVO);
            if (archivo.exists()) {
                FileInputStream fis = new FileInputStream(archivo);
                libro = new XSSFWorkbook(fis);
                hoja = libro.getSheet("Mantenimiento");
                fis.close();
            } else {
                libro = new XSSFWorkbook();
                hoja = null;
            }
            if (hoja == null) {
                hoja = libro.createSheet("Mantenimiento");
                Row encabezado = hoja.createRow(0);
                String[] columnas = new String[]{"ID", "Fecha", "Hora", "ID Vehiculo", "Placas", "Marca", "Modelo", "Operador", "Kilometraje", "Tipo", "Descripcion", "Diagnostico", "Trabajo", "Refacciones", "Taller", "Tecnico", "Costo Mano Obra", "Costo Refacciones", "Costo Total", "Fecha Proximo Servicio", "Proximo Kilometraje", "Estado", "Observaciones", "Ruta Foto", "Ruta Factura"};
                for (int i = 0; i < columnas.length; ++i) {
                    encabezado.createCell(i).setCellValue(columnas[i]);
                }
            }
            int ultimaFila = hoja.getLastRowNum();
            Row fila = hoja.createRow(ultimaFila + 1);
            fila.createCell(0).setCellValue(mantenimiento.getIdMantenimiento());
            fila.createCell(1).setCellValue(mantenimiento.getFecha());
            fila.createCell(2).setCellValue(mantenimiento.getHora());
            fila.createCell(3).setCellValue(mantenimiento.getIdVehiculo());
            fila.createCell(4).setCellValue(mantenimiento.getPlacas());
            fila.createCell(5).setCellValue(mantenimiento.getMarca());
            fila.createCell(6).setCellValue(mantenimiento.getModelo());
            fila.createCell(7).setCellValue(mantenimiento.getOperador());
            fila.createCell(8).setCellValue(mantenimiento.getKilometraje());
            fila.createCell(9).setCellValue(mantenimiento.getTipoMantenimiento());
            fila.createCell(10).setCellValue(mantenimiento.getDescripcionFalla());
            fila.createCell(11).setCellValue(mantenimiento.getDiagnostico());
            fila.createCell(12).setCellValue(mantenimiento.getTrabajoRealizado());
            fila.createCell(13).setCellValue(mantenimiento.getRefacciones());
            fila.createCell(14).setCellValue(mantenimiento.getTaller());
            fila.createCell(15).setCellValue(mantenimiento.getTecnico());
            fila.createCell(16).setCellValue(mantenimiento.getCostoManoObra());
            fila.createCell(17).setCellValue(mantenimiento.getCostoRefacciones());
            fila.createCell(18).setCellValue(mantenimiento.getCostoTotal());
            fila.createCell(19).setCellValue(mantenimiento.getFechaProximoServicio());
            fila.createCell(20).setCellValue(mantenimiento.getProximoKilometraje());
            fila.createCell(21).setCellValue(mantenimiento.getEstado());
            fila.createCell(22).setCellValue(mantenimiento.getObservaciones());
            fila.createCell(23).setCellValue(mantenimiento.getRutaFoto());
            fila.createCell(24).setCellValue(mantenimiento.getRutaFactura());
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

