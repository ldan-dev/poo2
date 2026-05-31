/*
 * AVIÑA NERI LEONARDO DANIEL
 * Fecha: 30/05/2026  (dd/mm/aaaa)
 * MAJOR: LIDIA
 * Universidad de Guanajuato - Campus Irapuato-Salamanca
 * Email: ld.avinaneri@ugto.mx
 * UDA: Programación Orientada A Objetos 2
 * DESCRIPTION: Controlador de persistencia de viajes logisticos usando Apache POI.
 */

package com.ldan_dev.proyectofinalpoo;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.util.List;
import java.util.ArrayList;

public class ExcelViajeUtil {
    private static final String ARCHIVO = "SistemaTransporte.xlsx";

    public static void guardarViaje(Viaje viaje) {
        try {
            Sheet hoja;
            XSSFWorkbook libro;
            File archivo = new File(ARCHIVO);
            if (archivo.exists()) {
                FileInputStream fis = new FileInputStream(archivo);
                libro = new XSSFWorkbook(fis);
                hoja = libro.getSheet("Viajes");
                fis.close();
            } else {
                libro = new XSSFWorkbook();
                hoja = null;
            }
            if (hoja == null) {
                hoja = libro.createSheet("Viajes");
                Row encabezado = hoja.createRow(0);
                String[] columnas = new String[]{
                    "ID Viaje", "Fecha", "Hora Salida", "Hora Llegada", "Estado",
                    "ID Operador", "Nombre Operador", "Licencia", "Telefono",
                    "ID Vehiculo", "Marca", "Modelo", "Placas",
                    "Ruta", "Origen", "Destino", "Distancia", "Tiempo Estimado", "Observaciones"
                };
                for (int i = 0; i < columnas.length; ++i) {
                    encabezado.createCell(i).setCellValue(columnas[i]);
                }
            }
            int ultimaFila = hoja.getLastRowNum();
            Row fila = hoja.createRow(ultimaFila + 1);
            fila.createCell(0).setCellValue(viaje.getIdViaje());
            fila.createCell(1).setCellValue(viaje.getFecha());
            fila.createCell(2).setCellValue(viaje.getHoraSalida());
            fila.createCell(3).setCellValue(viaje.getHoraLlegada());
            fila.createCell(4).setCellValue(viaje.getEstado());
            fila.createCell(5).setCellValue(viaje.getIdOperador());
            fila.createCell(6).setCellValue(viaje.getNombreOperador());
            fila.createCell(7).setCellValue(viaje.getLicencia());
            fila.createCell(8).setCellValue(viaje.getTelefono());
            fila.createCell(9).setCellValue(viaje.getIdVehiculo());
            fila.createCell(10).setCellValue(viaje.getMarca());
            fila.createCell(11).setCellValue(viaje.getModelo());
            fila.createCell(12).setCellValue(viaje.getPlacas());
            fila.createCell(13).setCellValue(viaje.getRuta());
            fila.createCell(14).setCellValue(viaje.getOrigen());
            fila.createCell(15).setCellValue(viaje.getDestino());
            fila.createCell(16).setCellValue(viaje.getDistancia());
            fila.createCell(17).setCellValue(viaje.getTiempoEstimado());
            fila.createCell(18).setCellValue(viaje.getObservaciones());

            for (int i = 0; i < 19; ++i) {
                hoja.autoSizeColumn(i);
            }
            FileOutputStream fos = new FileOutputStream(ARCHIVO);
            libro.write(fos);
            fos.close();
            libro.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Viaje> obtenerViajes() {
        List<Viaje> lista = new ArrayList<>();
        try {
            File archivo = new File(ARCHIVO);
            if (!archivo.exists()) return lista;
            FileInputStream fis = new FileInputStream(archivo);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            Sheet hoja = workbook.getSheet("Viajes");
            if (hoja == null) {
                workbook.close(); fis.close(); return lista;
            }
            int filas = hoja.getLastRowNum();
            DataFormatter formatter = new DataFormatter();
            for (int i = 1; i <= filas; ++i) {
                Row fila = hoja.getRow(i);
                if (fila == null) continue;
                Viaje v = new Viaje(
                    formatter.formatCellValue(fila.getCell(0)),
                    formatter.formatCellValue(fila.getCell(1)),
                    formatter.formatCellValue(fila.getCell(2)),
                    formatter.formatCellValue(fila.getCell(3)),
                    formatter.formatCellValue(fila.getCell(4)),
                    formatter.formatCellValue(fila.getCell(5)),
                    formatter.formatCellValue(fila.getCell(6)),
                    formatter.formatCellValue(fila.getCell(7)),
                    formatter.formatCellValue(fila.getCell(8)),
                    formatter.formatCellValue(fila.getCell(9)),
                    formatter.formatCellValue(fila.getCell(10)),
                    formatter.formatCellValue(fila.getCell(11)),
                    formatter.formatCellValue(fila.getCell(12)),
                    formatter.formatCellValue(fila.getCell(13)),
                    formatter.formatCellValue(fila.getCell(14)),
                    formatter.formatCellValue(fila.getCell(15)),
                    formatter.formatCellValue(fila.getCell(16)),
                    formatter.formatCellValue(fila.getCell(17)),
                    formatter.formatCellValue(fila.getCell(18))
                );
                lista.add(v);
            }
            workbook.close();
            fis.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
