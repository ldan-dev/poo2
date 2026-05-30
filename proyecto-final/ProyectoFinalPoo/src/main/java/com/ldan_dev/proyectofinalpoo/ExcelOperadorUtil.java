/*
 * Decompiled with CFR 0.152.
 */
package com.ldan_dev.proyectofinalpoo;

import com.ldan_dev.proyectofinalpoo.Operador;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.util.List;
import java.util.ArrayList;

public class ExcelOperadorUtil {
    private static final String ARCHIVO = "SistemaTransporte.xlsx";

    public static String generarIdOperador() {
        try {
            File archivo = new File(ARCHIVO);
            if (!archivo.exists()) {
                return "OP-0001";
            }
            FileInputStream fis = new FileInputStream(archivo);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            Sheet hoja = workbook.getSheet("Operadores");
            if (hoja == null) {
                workbook.close();
                fis.close();
                return "OP-0001";
            }
            int ultimaFila = hoja.getLastRowNum();
            if (ultimaFila == 0) {
                workbook.close();
                fis.close();
                return "OP-0001";
            }
            Row fila = hoja.getRow(ultimaFila);
            DataFormatter formatter = new DataFormatter();
            String ultimoId = formatter.formatCellValue(fila.getCell(0));
            int numero = 0;
            if (ultimoId.startsWith("OP-")) {
                numero = Integer.parseInt(ultimoId.substring(3));
            } else {
                try {
                    numero = Integer.parseInt(ultimoId);
                } catch (NumberFormatException ex) {
                    numero = 0;
                }
            }
            workbook.close();
            fis.close();
            return String.format("OP-%04d", ++numero);
        }
        catch (Exception e) {
            e.printStackTrace();
            return "OP-0001";
        }
    }

    public static void guardarOperador(Operador operador) {
        try {
            XSSFWorkbook workbook;
            File archivo = new File(ARCHIVO);
            if (archivo.exists()) {
                FileInputStream fis = new FileInputStream(archivo);
                workbook = new XSSFWorkbook(fis);
                fis.close();
            } else {
                workbook = new XSSFWorkbook();
            }
            Sheet hoja = workbook.getSheet("Operadores");
            if (hoja == null) {
                hoja = workbook.createSheet("Operadores");
                Row encabezado = hoja.createRow(0);
                encabezado.createCell(0).setCellValue("ID");
                encabezado.createCell(1).setCellValue("Nombre");
                encabezado.createCell(2).setCellValue("ApellidoP");
                encabezado.createCell(3).setCellValue("ApellidoM");
                encabezado.createCell(4).setCellValue("Edad");
                encabezado.createCell(5).setCellValue("Telefono");
                encabezado.createCell(6).setCellValue("Licencia");
                encabezado.createCell(7).setCellValue("Salario");
                encabezado.createCell(8).setCellValue("Rol");
                encabezado.createCell(9).setCellValue("Usuario");
                encabezado.createCell(10).setCellValue("Login");
            }
            int filaNum = hoja.getLastRowNum() + 1;
            Row fila = hoja.createRow(filaNum);
            fila.createCell(0).setCellValue(ExcelOperadorUtil.generarIdOperador());
            fila.createCell(1).setCellValue(operador.getNombre());
            fila.createCell(2).setCellValue(operador.getApellidoP());
            fila.createCell(3).setCellValue(operador.getApellidoM());
            fila.createCell(4).setCellValue(operador.getEdad());
            fila.createCell(5).setCellValue(operador.getTelefono());
            fila.createCell(6).setCellValue(operador.getLicencia());
            fila.createCell(7).setCellValue(operador.getSalario());
            fila.createCell(8).setCellValue(operador.getRol());
            fila.createCell(9).setCellValue(operador.getUsuario());
            fila.createCell(10).setCellValue(operador.getLogin());
            for (int i = 0; i < 11; ++i) {
                hoja.autoSizeColumn(i);
            }
            FileOutputStream fos = new FileOutputStream(ARCHIVO);
            workbook.write(fos);
            fos.close();
            workbook.close();
            System.out.println("Operador guardado");
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Operador> obtenerOperadores() {
        List<Operador> lista = new ArrayList<>();
        try {
            File archivo = new File(ARCHIVO);
            if (!archivo.exists()) {
                return lista;
            }
            FileInputStream fis = new FileInputStream(archivo);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            Sheet hoja = workbook.getSheet("Operadores");
            if (hoja == null) {
                workbook.close();
                fis.close();
                return lista;
            }
            int filas = hoja.getLastRowNum();
            DataFormatter formatter = new DataFormatter();
            for (int i = 1; i <= filas; ++i) {
                Row fila = hoja.getRow(i);
                if (fila == null) continue;
                Operador op = new Operador();
                op.setId(formatter.formatCellValue(fila.getCell(0)));
                op.setNombre(formatter.formatCellValue(fila.getCell(1)));
                op.setApellidoP(formatter.formatCellValue(fila.getCell(2)));
                op.setApellidoM(formatter.formatCellValue(fila.getCell(3)));
                try { op.setEdad(Integer.parseInt(formatter.formatCellValue(fila.getCell(4)))); } catch (Exception e){}
                op.setTelefono(formatter.formatCellValue(fila.getCell(5)));
                op.setLicencia(formatter.formatCellValue(fila.getCell(6)));
                try { op.setSalario(Double.parseDouble(formatter.formatCellValue(fila.getCell(7)))); } catch (Exception e){}
                op.setRol(formatter.formatCellValue(fila.getCell(8)));
                op.setUsuario(formatter.formatCellValue(fila.getCell(9)));
                op.setLogin(formatter.formatCellValue(fila.getCell(10)));
                lista.add(op);
            }
            workbook.close();
            fis.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public static boolean validarLogin(String usuario, String login) {
        if (usuario.equals("admin") && login.equals("12345")) {
            return true;
        }
        try {
            File archivo = new File(ARCHIVO);
            if (!archivo.exists()) {
                return false;
            }
            FileInputStream fis = new FileInputStream(archivo);
            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            Sheet hoja = workbook.getSheet("Operadores");
            if (hoja == null) {
                workbook.close();
                fis.close();
                return false;
            }
            int filas = hoja.getLastRowNum();
            DataFormatter formatter = new DataFormatter();
            for (int i = 1; i <= filas; ++i) {
                Row fila = hoja.getRow(i);
                if (fila == null) continue;
                String usuarioExcel = formatter.formatCellValue(fila.getCell(9));
                String loginExcel = formatter.formatCellValue(fila.getCell(10));
                if (!usuarioExcel.equals(usuario) || !loginExcel.equals(login)) continue;
                workbook.close();
                fis.close();
                return true;
            }
            workbook.close();
            fis.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}

