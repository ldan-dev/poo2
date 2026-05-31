/*
 * AVIÑA NERI LEONARDO DANIEL
 * Fecha: 30/05/2026  (dd/mm/aaaa)
 * MAJOR: LIDIA
 * Universidad de Guanajuato - Campus Irapuato-Salamanca
 * Email: ld.avinaneri@ugto.mx
 * UDA: Programación Orientada A Objetos 2
 * DESCRIPTION: Clase de servicio que lee y escribe objetos Vehiculo en el documento de Excel.
 */

package com.ldan_dev.proyectofinalpoo;

import com.ldan_dev.proyectofinalpoo.Vehiculo;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.util.ArrayList;
import java.util.List;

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

    public static List<Vehiculo> obtenerVehiculos() {
        List<Vehiculo> lista = new ArrayList<>();
        try {
            File archivo = new File(ARCHIVO);
            if (!archivo.exists()) return lista;
            FileInputStream fis = new FileInputStream(archivo);
            XSSFWorkbook libro = new XSSFWorkbook(fis);
            Sheet hoja = libro.getSheet("Vehiculos");
            if (hoja != null) {
                for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                    Row fila = hoja.getRow(i);
                    if (fila != null) {
                        DataFormatter formatter = new DataFormatter();
                        String id = formatter.formatCellValue(fila.getCell(0));
                        String placas = formatter.formatCellValue(fila.getCell(1));
                        String marca = formatter.formatCellValue(fila.getCell(2));
                        String modelo = formatter.formatCellValue(fila.getCell(3));
                        String version = formatter.formatCellValue(fila.getCell(4));
                        String color = formatter.formatCellValue(fila.getCell(5));
                        String kilometraje = formatter.formatCellValue(fila.getCell(6));
                        String rendimiento = formatter.formatCellValue(fila.getCell(7));
                        String seguro = formatter.formatCellValue(fila.getCell(8));
                        String vencimiento = formatter.formatCellValue(fila.getCell(9));
                        String mantenimiento = formatter.formatCellValue(fila.getCell(10));
                        String estado = formatter.formatCellValue(fila.getCell(11));
                        String rutaFoto = formatter.formatCellValue(fila.getCell(12));
                        
                        Vehiculo v = new Vehiculo(id, placas, marca, modelo, version, color, kilometraje, rendimiento, seguro, vencimiento, mantenimiento, estado, rutaFoto);
                        lista.add(v);
                    }
                }
            }
            fis.close();
            libro.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}

