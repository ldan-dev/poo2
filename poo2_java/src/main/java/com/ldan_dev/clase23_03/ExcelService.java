package com.ldan_dev.clase23_03;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelService {

    public void guardarVehiculo(Vehiculo vehiculo) throws IOException {
        File archivo = new File(Constantes.ARCHIVO_VEHICULOS_EXCEL);
        Workbook libro;
        Sheet hoja;

        if (archivo.exists()) {
            try (FileInputStream entrada = new FileInputStream(archivo)) {
                libro = new XSSFWorkbook(entrada);
            }
            hoja = libro.getSheet(Constantes.HOJA_VEHICULOS);
            if (hoja == null) {
                hoja = libro.createSheet(Constantes.HOJA_VEHICULOS);
                crearEncabezados(hoja);
            }
        } else {
            libro = new XSSFWorkbook();
            hoja = libro.createSheet(Constantes.HOJA_VEHICULOS);
            crearEncabezados(hoja);
        }

        int numeroFila = hoja.getLastRowNum() + 1;
        Row fila = hoja.createRow(numeroFila);

        fila.createCell(0).setCellValue(vehiculo.getMarca());
        fila.createCell(1).setCellValue(vehiculo.getModelo());
        fila.createCell(2).setCellValue(vehiculo.getKilometraje());
        fila.createCell(3).setCellValue(vehiculo.getRendimientoKmLitro());
        fila.createCell(4).setCellValue(vehiculo.getOperador());
        fila.createCell(5).setCellValue(vehiculo.getCombustible());
        fila.createCell(6).setCellValue(vehiculo.calcularLitrosConsumidos());

        ajustarColumnas(hoja, 7);

        try (FileOutputStream salida = new FileOutputStream(archivo)) {
            libro.write(salida);
        }
    }

    private void crearEncabezados(Sheet hoja) {
        Row encabezado = hoja.createRow(0);
        encabezado.createCell(0).setCellValue("Marca");
        encabezado.createCell(1).setCellValue("Modelo");
        encabezado.createCell(2).setCellValue("Kilometraje");
        encabezado.createCell(3).setCellValue("Rendimiento km/l");
        encabezado.createCell(4).setCellValue("Operador");
        encabezado.createCell(5).setCellValue("Combustible");
        encabezado.createCell(6).setCellValue("Litros estimados");
    }

    private void ajustarColumnas(Sheet hoja, int totalColumnas) {
        for (int i = 0; i < totalColumnas; i++) {
            hoja.autoSizeColumn(i);
        }
    }
}
