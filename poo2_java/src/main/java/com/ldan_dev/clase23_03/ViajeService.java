package com.ldan_dev.clase23_03;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ViajeService {

    private static final String ARCHIVO_VIAJES = Constantes.ARCHIVO_VIAJES_EXCEL;
    private static final String HOJA_VIAJES = Constantes.HOJA_VIAJES;

    public void guardarViaje(Viaje viaje) throws IOException {
        File archivo = new File(ARCHIVO_VIAJES);

        if (archivo.exists()) {
            try (FileInputStream entrada = new FileInputStream(archivo);
                 XSSFWorkbook libro = new XSSFWorkbook(entrada);
                 FileOutputStream salida = new FileOutputStream(archivo)) {
                Sheet hoja = libro.getSheet(HOJA_VIAJES);
                if (hoja == null) {
                    hoja = libro.createSheet(HOJA_VIAJES);
                    crearEncabezados(hoja);
                }

                escribirViaje(libro, hoja, viaje, salida);
            }
        } else {
            try (XSSFWorkbook libro = new XSSFWorkbook();
                 FileOutputStream salida = new FileOutputStream(archivo)) {
                Sheet hoja = libro.createSheet(HOJA_VIAJES);
                crearEncabezados(hoja);
                escribirViaje(libro, hoja, viaje, salida);
            }
        }
    }

    public int obtenerSiguienteId() {
        File archivo = new File(ARCHIVO_VIAJES);
        if (!archivo.exists()) {
            return 1;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(HOJA_VIAJES);
            if (hoja == null) {
                return 1;
            }

            DataFormatter formatter = new DataFormatter();
            for (int i = hoja.getLastRowNum(); i >= 1; i--) {
                Row fila = hoja.getRow(i);
                if (fila == null || fila.getCell(0) == null) {
                    continue;
                }
                String valor = formatter.formatCellValue(fila.getCell(0)).trim();
                if (!valor.isEmpty()) {
                    return Integer.parseInt(valor) + 1;
                }
            }
        } catch (IOException | NumberFormatException e) {
            return 1;
        }

        return 1;
    }

    public Viaje buscarViajePorId(int idBuscado) {
        File archivo = new File(ARCHIVO_VIAJES);
        if (!archivo.exists()) {
            return null;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(HOJA_VIAJES);
            if (hoja == null) {
                return null;
            }

            DataFormatter formatter = new DataFormatter();
            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                if (fila == null) {
                    continue;
                }

                String valorId = formatter.formatCellValue(fila.getCell(0)).trim();
                if (valorId.isEmpty()) {
                    continue;
                }

                if (Integer.parseInt(valorId) == idBuscado) {
                    String fecha = formatter.formatCellValue(fila.getCell(1)).trim();
                    String origen = formatter.formatCellValue(fila.getCell(2)).trim();
                    String destino = formatter.formatCellValue(fila.getCell(3)).trim();
                    String operador = formatter.formatCellValue(fila.getCell(4)).trim();
                    String vehiculo = formatter.formatCellValue(fila.getCell(5)).trim();
                    double distancia = Double.parseDouble(formatter.formatCellValue(fila.getCell(6)).trim());
                    double tarifa = Double.parseDouble(formatter.formatCellValue(fila.getCell(7)).trim());
                    return new Viaje(idBuscado, fecha, origen, destino, operador, vehiculo, distancia, tarifa);
                }
            }
        } catch (IOException | NumberFormatException e) {
            return null;
        }

        return null;
    }

    private void crearEncabezados(Sheet hoja) {
        Row encabezado = hoja.createRow(0);
        encabezado.createCell(0).setCellValue("ID");
        encabezado.createCell(1).setCellValue("Fecha");
        encabezado.createCell(2).setCellValue("Origen");
        encabezado.createCell(3).setCellValue("Destino");
        encabezado.createCell(4).setCellValue("Operador");
        encabezado.createCell(5).setCellValue("Vehiculo");
        encabezado.createCell(6).setCellValue("DistanciaKm");
        encabezado.createCell(7).setCellValue("TarifaKm");
        encabezado.createCell(8).setCellValue("CostoTotal");
    }

    private void escribirViaje(XSSFWorkbook libro, Sheet hoja, Viaje viaje, FileOutputStream salida) throws IOException {
        int siguienteFila = hoja.getRow(0) == null ? 0 : hoja.getLastRowNum() + 1;
        Row fila = hoja.createRow(siguienteFila);
        fila.createCell(0).setCellValue(viaje.getId());
        fila.createCell(1).setCellValue(viaje.getFecha());
        fila.createCell(2).setCellValue(viaje.getOrigen());
        fila.createCell(3).setCellValue(viaje.getDestino());
        fila.createCell(4).setCellValue(viaje.getOperador());
        fila.createCell(5).setCellValue(viaje.getVehiculo());
        fila.createCell(6).setCellValue(viaje.getDistanciaKm());
        fila.createCell(7).setCellValue(viaje.getTarifaPorKm());
        fila.createCell(8).setCellValue(viaje.calcularCostoTotal());

        for (int i = 0; i <= 8; i++) {
            hoja.autoSizeColumn(i);
        }

        libro.write(salida);
    }
}