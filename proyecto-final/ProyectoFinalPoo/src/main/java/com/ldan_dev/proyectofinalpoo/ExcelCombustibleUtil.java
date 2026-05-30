/*
 * Decompiled with CFR 0.152.
 */
package com.ldan_dev.proyectofinalpoo;

import com.ldan_dev.proyectofinalpoo.Combustible;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.util.List;
import java.util.ArrayList;

public class ExcelCombustibleUtil {
    private static final String ARCHIVO = "SistemaTransporte.xlsx";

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
                fis.close();
            } else {
                libro = new XSSFWorkbook();
                hoja = null;
            }
            if (hoja == null) {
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

    public static List<Combustible> obtenerCombustibles() {
        List<Combustible> lista = new ArrayList<>();
        try {
            File archivo = new File(ARCHIVO);
            if (!archivo.exists()) return lista;
            FileInputStream fis = new FileInputStream(archivo);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            Sheet hoja = workbook.getSheet("Combustible");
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
                String tipo = formatter.formatCellValue(fila.getCell(8));
                double litros = 0, costo = 0, total = 0, kmIni = 0, kmFin = 0, kmRec = 0, rend = 0;
                try { litros = Double.parseDouble(formatter.formatCellValue(fila.getCell(9))); } catch (Exception e){}
                try { costo = Double.parseDouble(formatter.formatCellValue(fila.getCell(10))); } catch (Exception e){}
                try { total = Double.parseDouble(formatter.formatCellValue(fila.getCell(11))); } catch (Exception e){}
                try { kmIni = Double.parseDouble(formatter.formatCellValue(fila.getCell(12))); } catch (Exception e){}
                try { kmFin = Double.parseDouble(formatter.formatCellValue(fila.getCell(13))); } catch (Exception e){}
                try { kmRec = Double.parseDouble(formatter.formatCellValue(fila.getCell(14))); } catch (Exception e){}
                try { rend = Double.parseDouble(formatter.formatCellValue(fila.getCell(15))); } catch (Exception e){}
                String gasolinera = formatter.formatCellValue(fila.getCell(16));
                String pago = formatter.formatCellValue(fila.getCell(17));
                String obs = formatter.formatCellValue(fila.getCell(18));
                
                lista.add(new Combustible(id, fecha, hora, idVehiculo, placas, marca, modelo, operador, tipo, litros, costo, total, kmIni, kmFin, kmRec, rend, gasolinera, pago, obs));
            }
            workbook.close();
            fis.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}

