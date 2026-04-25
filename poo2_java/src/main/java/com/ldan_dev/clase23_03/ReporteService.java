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

public class ReporteService {

    private static final String ARCHIVO_REPORTES = Constantes.ARCHIVO_REPORTES_EXCEL;
    private static final String HOJA_REPORTES = Constantes.HOJA_REPORTES;

    public void guardarReporte(ReporteIncidente reporte) throws IOException {
        File archivo = new File(ARCHIVO_REPORTES);

        if (archivo.exists()) {
            try (FileInputStream entrada = new FileInputStream(archivo);
                 XSSFWorkbook libro = new XSSFWorkbook(entrada);
                 FileOutputStream salida = new FileOutputStream(archivo)) {
                Sheet hoja = libro.getSheet(HOJA_REPORTES);
                if (hoja == null) {
                    hoja = libro.createSheet(HOJA_REPORTES);
                    crearEncabezados(hoja);
                }

                if (buscarFilaPorId(hoja, reporte.getId()) != -1) {
                    throw new IOException("Ya existe un reporte con ese ID.");
                }

                escribirReporteEnHoja(libro, hoja, reporte, salida);
            }
        } else {
            try (XSSFWorkbook libro = new XSSFWorkbook();
                 FileOutputStream salida = new FileOutputStream(archivo)) {
                Sheet hoja = libro.createSheet(HOJA_REPORTES);
                crearEncabezados(hoja);
                escribirReporteEnHoja(libro, hoja, reporte, salida);
            }
        }
    }

    public int obtenerSiguienteId() {
        File archivo = new File(ARCHIVO_REPORTES);
        if (!archivo.exists()) {
            return 1;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(HOJA_REPORTES);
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

    public ReporteIncidente buscarReportePorId(int idBuscado) {
        File archivo = new File(ARCHIVO_REPORTES);
        if (!archivo.exists()) {
            return null;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(HOJA_REPORTES);
            if (hoja == null) {
                return null;
            }

            int filaEncontrada = buscarFilaPorId(hoja, idBuscado);
            if (filaEncontrada == -1) {
                return null;
            }

            return leerReporteDesdeFila(hoja.getRow(filaEncontrada));
        } catch (IOException | NumberFormatException e) {
            return null;
        }
    }

    public List<ReporteIncidente> obtenerTodosLosReportes() {
        List<ReporteIncidente> reportes = new ArrayList<>();
        File archivo = new File(ARCHIVO_REPORTES);

        if (!archivo.exists()) {
            return reportes;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(HOJA_REPORTES);
            if (hoja == null) {
                return reportes;
            }

            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                if (fila != null) {
                    ReporteIncidente reporte = leerReporteDesdeFila(fila);
                    if (reporte != null) {
                        reportes.add(reporte);
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            return reportes;
        }

        return reportes;
    }

    public boolean actualizarReporte(ReporteIncidente reporteActualizado) throws IOException {
        File archivo = new File(ARCHIVO_REPORTES);
        if (!archivo.exists()) {
            return false;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada);
             FileOutputStream salida = new FileOutputStream(archivo)) {
            Sheet hoja = libro.getSheet(HOJA_REPORTES);
            if (hoja == null) {
                return false;
            }

            int filaEncontrada = buscarFilaPorId(hoja, reporteActualizado.getId());
            if (filaEncontrada == -1) {
                return false;
            }

            Row fila = hoja.getRow(filaEncontrada);
            if (fila == null) {
                fila = hoja.createRow(filaEncontrada);
            }

            escribirEnFila(fila, reporteActualizado);
            libro.write(salida);
            return true;
        }
    }

    public boolean eliminarReportePorId(int idBuscado) throws IOException {
        File archivo = new File(ARCHIVO_REPORTES);
        if (!archivo.exists()) {
            return false;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada);
             FileOutputStream salida = new FileOutputStream(archivo)) {
            Sheet hoja = libro.getSheet(HOJA_REPORTES);
            if (hoja == null) {
                return false;
            }

            int filaEncontrada = buscarFilaPorId(hoja, idBuscado);
            if (filaEncontrada == -1) {
                return false;
            }

            hoja.removeRow(hoja.getRow(filaEncontrada));
            if (filaEncontrada < hoja.getLastRowNum()) {
                hoja.shiftRows(filaEncontrada + 1, hoja.getLastRowNum(), -1);
            }

            libro.write(salida);
            return true;
        }
    }

    private void crearEncabezados(Sheet hoja) {
        Row encabezado = hoja.createRow(0);
        encabezado.createCell(0).setCellValue("ID");
        encabezado.createCell(1).setCellValue("Fecha");
        encabezado.createCell(2).setCellValue("Unidad");
        encabezado.createCell(3).setCellValue("Operador");
        encabezado.createCell(4).setCellValue("TipoReporte");
        encabezado.createCell(5).setCellValue("Lugar");
        encabezado.createCell(6).setCellValue("Descripcion");
        encabezado.createCell(7).setCellValue("Estado");
        encabezado.createCell(8).setCellValue("Observaciones");
    }

    private void escribirReporteEnHoja(XSSFWorkbook libro, Sheet hoja, ReporteIncidente reporte, FileOutputStream salida) throws IOException {
        int siguienteFila = hoja.getRow(0) == null ? 0 : hoja.getLastRowNum() + 1;
        Row fila = hoja.createRow(siguienteFila);
        escribirEnFila(fila, reporte);

        for (int i = 0; i <= 8; i++) {
            hoja.autoSizeColumn(i);
        }

        libro.write(salida);
    }

    private void escribirEnFila(Row fila, ReporteIncidente reporte) {
        fila.createCell(0).setCellValue(reporte.getId());
        fila.createCell(1).setCellValue(reporte.getFecha());
        fila.createCell(2).setCellValue(reporte.getUnidad());
        fila.createCell(3).setCellValue(reporte.getOperador());
        fila.createCell(4).setCellValue(reporte.getTipoReporte());
        fila.createCell(5).setCellValue(reporte.getLugar());
        fila.createCell(6).setCellValue(reporte.getDescripcion());
        fila.createCell(7).setCellValue(reporte.getEstado());
        fila.createCell(8).setCellValue(reporte.getObservaciones() != null ? reporte.getObservaciones() : "");
    }

    private int buscarFilaPorId(Sheet hoja, int idBuscado) {
        DataFormatter formatter = new DataFormatter();
        for (int i = 1; i <= hoja.getLastRowNum(); i++) {
            Row fila = hoja.getRow(i);
            if (fila == null || fila.getCell(0) == null) {
                continue;
            }

            String valorId = formatter.formatCellValue(fila.getCell(0)).trim();
            if (valorId.isEmpty()) {
                continue;
            }

            if (Integer.parseInt(valorId) == idBuscado) {
                return i;
            }
        }

        return -1;
    }

    private ReporteIncidente leerReporteDesdeFila(Row fila) {
        if (fila == null) {
            return null;
        }

        DataFormatter formatter = new DataFormatter();
        int id = Integer.parseInt(formatter.formatCellValue(fila.getCell(0)).trim());
        String fecha = formatter.formatCellValue(fila.getCell(1)).trim();
        String unidad = formatter.formatCellValue(fila.getCell(2)).trim();
        String operador = formatter.formatCellValue(fila.getCell(3)).trim();
        String tipoReporte = formatter.formatCellValue(fila.getCell(4)).trim();
        String lugar = formatter.formatCellValue(fila.getCell(5)).trim();
        String descripcion = formatter.formatCellValue(fila.getCell(6)).trim();
        String estado = formatter.formatCellValue(fila.getCell(7)).trim();
        String observaciones = formatter.formatCellValue(fila.getCell(8)).trim();
        return new ReporteIncidente(id, fecha, unidad, operador, tipoReporte, lugar, descripcion, estado, observaciones);
    }
}
