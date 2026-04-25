package com.ldan_dev.clase23_03;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class MantenimientoService {

    private static final String ARCHIVO_MANTENIMIENTO = Constantes.ARCHIVO_MANTENIMIENTO_EXCEL;
    private static final String HOJA_MANTENIMIENTO = Constantes.HOJA_MANTENIMIENTO;

    public void guardarRegistro(Mantenimiento mantenimiento) throws IOException {
        File archivo = new File(ARCHIVO_MANTENIMIENTO);

        if (archivo.exists()) {
            try (FileInputStream entrada = new FileInputStream(archivo);
                 XSSFWorkbook libro = new XSSFWorkbook(entrada);
                 FileOutputStream salida = new FileOutputStream(archivo)) {
                Sheet hoja = libro.getSheet(HOJA_MANTENIMIENTO);
                if (hoja == null) {
                    hoja = libro.createSheet(HOJA_MANTENIMIENTO);
                    crearEncabezados(hoja);
                }

                escribirRegistro(libro, hoja, mantenimiento, salida);
            }
        } else {
            try (XSSFWorkbook libro = new XSSFWorkbook();
                 FileOutputStream salida = new FileOutputStream(archivo)) {
                Sheet hoja = libro.createSheet(HOJA_MANTENIMIENTO);
                crearEncabezados(hoja);
                escribirRegistro(libro, hoja, mantenimiento, salida);
            }
        }
    }

    public int obtenerSiguienteId() {
        File archivo = new File(ARCHIVO_MANTENIMIENTO);
        if (!archivo.exists()) {
            return 1;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(HOJA_MANTENIMIENTO);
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

    public Mantenimiento buscarRegistroPorId(int idBuscado) {
        File archivo = new File(ARCHIVO_MANTENIMIENTO);
        if (!archivo.exists()) {
            return null;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(HOJA_MANTENIMIENTO);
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
                    String vehiculo = formatter.formatCellValue(fila.getCell(2)).trim();
                    String operador = formatter.formatCellValue(fila.getCell(3)).trim();
                    String tipo = formatter.formatCellValue(fila.getCell(4)).trim();
                    double kilometraje = Double.parseDouble(formatter.formatCellValue(fila.getCell(5)).trim());
                    double costo = Double.parseDouble(formatter.formatCellValue(fila.getCell(6)).trim());
                    String observaciones = formatter.formatCellValue(fila.getCell(7)).trim();
                    return new Mantenimiento(idBuscado, fecha, vehiculo, operador, tipo, kilometraje, costo, observaciones);
                }
            }
        } catch (IOException | NumberFormatException e) {
            return null;
        }

        return null;
    }

    public List<Mantenimiento> obtenerTodosLosRegistros() {
        List<Mantenimiento> registros = new ArrayList<>();
        File archivo = new File(ARCHIVO_MANTENIMIENTO);

        if (!archivo.exists()) {
            return registros;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(HOJA_MANTENIMIENTO);
            if (hoja == null) {
                return registros;
            }

            DataFormatter formatter = new DataFormatter();
            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                Mantenimiento mantenimiento = leerRegistroDesdeFila(fila, formatter);
                if (mantenimiento != null) {
                    registros.add(mantenimiento);
                }
            }
        } catch (IOException e) {
            return registros;
        }

        return registros;
    }

    public boolean actualizarRegistro(Mantenimiento registroActualizado) throws IOException {
        List<Mantenimiento> registros = obtenerTodosLosRegistros();
        boolean encontrado = false;

        for (int i = 0; i < registros.size(); i++) {
            if (registros.get(i).getId() == registroActualizado.getId()) {
                registros.set(i, registroActualizado);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            return false;
        }

        reescribirArchivo(registros);
        return true;
    }

    public boolean eliminarRegistroPorId(int idBuscado) throws IOException {
        List<Mantenimiento> registros = obtenerTodosLosRegistros();
        boolean eliminado = registros.removeIf(registro -> registro.getId() == idBuscado);

        if (!eliminado) {
            return false;
        }

        reescribirArchivo(registros);
        return true;
    }

    private void crearEncabezados(Sheet hoja) {
        Row encabezado = hoja.createRow(0);
        encabezado.createCell(0).setCellValue("ID");
        encabezado.createCell(1).setCellValue("Fecha");
        encabezado.createCell(2).setCellValue("Vehiculo");
        encabezado.createCell(3).setCellValue("Operador");
        encabezado.createCell(4).setCellValue("Tipo");
        encabezado.createCell(5).setCellValue("Kilometraje");
        encabezado.createCell(6).setCellValue("Costo");
        encabezado.createCell(7).setCellValue("Observaciones");
    }

    private void escribirRegistro(XSSFWorkbook libro, Sheet hoja, Mantenimiento mantenimiento, FileOutputStream salida) throws IOException {
        int siguienteFila = hoja.getRow(0) == null ? 0 : hoja.getLastRowNum() + 1;
        Row fila = hoja.createRow(siguienteFila);
        fila.createCell(0).setCellValue(mantenimiento.getId());
        fila.createCell(1).setCellValue(mantenimiento.getFecha());
        fila.createCell(2).setCellValue(mantenimiento.getVehiculo());
        fila.createCell(3).setCellValue(mantenimiento.getOperador());
        fila.createCell(4).setCellValue(mantenimiento.getTipoMantenimiento());
        fila.createCell(5).setCellValue(mantenimiento.getKilometraje());
        fila.createCell(6).setCellValue(mantenimiento.getCosto());
        fila.createCell(7).setCellValue(mantenimiento.getObservaciones() != null ? mantenimiento.getObservaciones() : "");

        for (int i = 0; i <= 7; i++) {
            hoja.autoSizeColumn(i);
        }

        libro.write(salida);
    }

    private Mantenimiento leerRegistroDesdeFila(Row fila, DataFormatter formatter) {
        if (fila == null || fila.getCell(0) == null) {
            return null;
        }

        try {
            String valorId = formatter.formatCellValue(fila.getCell(0)).trim();
            if (valorId.isEmpty()) {
                return null;
            }

            int id = Integer.parseInt(valorId);
            String fecha = formatter.formatCellValue(fila.getCell(1)).trim();
            String vehiculo = formatter.formatCellValue(fila.getCell(2)).trim();
            String operador = formatter.formatCellValue(fila.getCell(3)).trim();
            String tipo = formatter.formatCellValue(fila.getCell(4)).trim();
            double kilometraje = Double.parseDouble(formatter.formatCellValue(fila.getCell(5)).trim());
            double costo = Double.parseDouble(formatter.formatCellValue(fila.getCell(6)).trim());
            String observaciones = formatter.formatCellValue(fila.getCell(7)).trim();
            return new Mantenimiento(id, fecha, vehiculo, operador, tipo, kilometraje, costo, observaciones);
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private void reescribirArchivo(List<Mantenimiento> registros) throws IOException {
        File archivo = new File(ARCHIVO_MANTENIMIENTO);

        try (XSSFWorkbook libro = new XSSFWorkbook();
             FileOutputStream salida = new FileOutputStream(archivo)) {
            Sheet hoja = libro.createSheet(HOJA_MANTENIMIENTO);
            crearEncabezados(hoja);

            int filaIndex = 1;
            for (Mantenimiento mantenimiento : registros) {
                Row fila = hoja.createRow(filaIndex++);
                fila.createCell(0).setCellValue(mantenimiento.getId());
                fila.createCell(1).setCellValue(mantenimiento.getFecha());
                fila.createCell(2).setCellValue(mantenimiento.getVehiculo());
                fila.createCell(3).setCellValue(mantenimiento.getOperador());
                fila.createCell(4).setCellValue(mantenimiento.getTipoMantenimiento());
                fila.createCell(5).setCellValue(mantenimiento.getKilometraje());
                fila.createCell(6).setCellValue(mantenimiento.getCosto());
                fila.createCell(7).setCellValue(mantenimiento.getObservaciones() != null ? mantenimiento.getObservaciones() : "");
            }

            for (int i = 0; i <= 7; i++) {
                hoja.autoSizeColumn(i);
            }

            libro.write(salida);
        }
    }
}