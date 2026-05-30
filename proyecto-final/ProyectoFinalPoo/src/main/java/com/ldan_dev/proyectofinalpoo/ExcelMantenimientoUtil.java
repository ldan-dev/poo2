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
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.util.List;
import java.util.ArrayList;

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

    public static List<Mantenimiento> obtenerMantenimientos() {
        List<Mantenimiento> lista = new ArrayList<>();
        try {
            File archivo = new File(ARCHIVO);
            if (!archivo.exists()) return lista;
            FileInputStream fis = new FileInputStream(archivo);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            Sheet hoja = workbook.getSheet("Mantenimiento");
            if (hoja == null) {
                workbook.close(); fis.close(); return lista;
            }
            int filas = hoja.getLastRowNum();
            DataFormatter formatter = new DataFormatter();
            for (int i = 1; i <= filas; ++i) {
                Row fila = hoja.getRow(i);
                if (fila == null) continue;
                String id = formatter.formatCellValue(fila.getCell(0));
                String fecha = formatter.formatCellValue(fila.getCell(1));
                String hora = formatter.formatCellValue(fila.getCell(2));
                String idVehiculo = formatter.formatCellValue(fila.getCell(3));
                String placas = formatter.formatCellValue(fila.getCell(4));
                String marca = formatter.formatCellValue(fila.getCell(5));
                String modelo = formatter.formatCellValue(fila.getCell(6));
                String operador = formatter.formatCellValue(fila.getCell(7));
                String kilometraje = formatter.formatCellValue(fila.getCell(8));
                String tipo = formatter.formatCellValue(fila.getCell(9));
                String descripcion = formatter.formatCellValue(fila.getCell(10));
                String diagnostico = formatter.formatCellValue(fila.getCell(11));
                String trabajo = formatter.formatCellValue(fila.getCell(12));
                String refacciones = formatter.formatCellValue(fila.getCell(13));
                String taller = formatter.formatCellValue(fila.getCell(14));
                String tecnico = formatter.formatCellValue(fila.getCell(15));
                double costoMO = 0, costoRef = 0, costoTotal = 0;
                try { costoMO = Double.parseDouble(formatter.formatCellValue(fila.getCell(16))); } catch(Exception e){}
                try { costoRef = Double.parseDouble(formatter.formatCellValue(fila.getCell(17))); } catch(Exception e){}
                try { costoTotal = Double.parseDouble(formatter.formatCellValue(fila.getCell(18))); } catch(Exception e){}
                String fechaProx = formatter.formatCellValue(fila.getCell(19));
                String kmProx = formatter.formatCellValue(fila.getCell(20));
                String estado = formatter.formatCellValue(fila.getCell(21));
                String observaciones = formatter.formatCellValue(fila.getCell(22));
                String rutaFoto = formatter.formatCellValue(fila.getCell(23));
                String rutaFactura = formatter.formatCellValue(fila.getCell(24));

                lista.add(new Mantenimiento(id, fecha, hora, idVehiculo, placas, marca, modelo, operador, kilometraje, tipo, descripcion, diagnostico, trabajo, refacciones, taller, tecnico, costoMO, costoRef, costoTotal, fechaProx, kmProx, estado, observaciones, rutaFoto, rutaFactura));
            }
            workbook.close();
            fis.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}

