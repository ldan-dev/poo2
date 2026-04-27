package com.ldan_dev.clase23_03;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class OperadorService {

    private static final String ARCHIVO_OPERADORES = Constantes.ARCHIVO_OPERADORES_EXCEL;
    private static final String HOJA_OPERADORES = Constantes.HOJA_OPERADORES;

    public List<String> obtenerOperadoresRegistrados() {
        List<String> operadores = new ArrayList<>();
        File archivo = new File(ARCHIVO_OPERADORES);

        if (!archivo.exists()) {
            return operadores;
        }

        try (FileInputStream fis = new FileInputStream(archivo);
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
            Sheet hoja = workbook.getSheet(HOJA_OPERADORES);
            if (hoja == null) {
                return operadores;
            }

            DataFormatter formatter = new DataFormatter();
            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                if (fila == null) {
                    continue;
                }

                String nombre = formatter.formatCellValue(fila.getCell(1)).trim();
                if (!nombre.isEmpty()) {
                    operadores.add(nombre);
                }
            }
        } catch (IOException e) {
            return operadores;
        }

        Collections.sort(operadores, String.CASE_INSENSITIVE_ORDER);
        return operadores;
    }

    public List<Operador> obtenerTodosLosOperadores() {
        List<Operador> operadores = new ArrayList<>();
        File archivo = new File(ARCHIVO_OPERADORES);

        if (!archivo.exists()) {
            return operadores;
        }

        try (FileInputStream fis = new FileInputStream(archivo);
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {
            Sheet hoja = workbook.getSheet(HOJA_OPERADORES);
            if (hoja == null) {
                return operadores;
            }

            DataFormatter formatter = new DataFormatter();
            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                Operador operador = leerOperadorDesdeFila(fila, formatter);
                if (operador != null) {
                    operadores.add(operador);
                }
            }
        } catch (IOException e) {
            return operadores;
        }

        return operadores;
    }

    public Operador buscarOperadorPorId(int idBuscado) {
        for (Operador operador : obtenerTodosLosOperadores()) {
            if (operador.getId() == idBuscado) {
                return operador;
            }
        }
        return null;
    }

    public boolean actualizarOperador(Operador operadorActualizado) throws IOException {
        List<Operador> operadores = obtenerTodosLosOperadores();
        boolean encontrado = false;

        for (int i = 0; i < operadores.size(); i++) {
            if (operadores.get(i).getId() == operadorActualizado.getId()) {
                operadores.set(i, operadorActualizado);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            return false;
        }

        reescribirArchivo(operadores);
        return true;
    }

    public boolean eliminarOperadorPorId(int idBuscado) throws IOException {
        List<Operador> operadores = obtenerTodosLosOperadores();
        boolean eliminado = operadores.removeIf(operador -> operador.getId() == idBuscado);

        if (!eliminado) {
            return false;
        }

        reescribirArchivo(operadores);
        return true;
    }

    public void guardarOperador(Operador operador) throws IOException {
        File archivo = new File(ARCHIVO_OPERADORES);
        if (archivo.exists()) {
            try (FileInputStream entrada = new FileInputStream(archivo);
                 XSSFWorkbook libro = new XSSFWorkbook(entrada);
                 FileOutputStream salida = new FileOutputStream(archivo)) {
                Sheet hoja = libro.getSheet(HOJA_OPERADORES);
                if (hoja == null) {
                    hoja = libro.createSheet(HOJA_OPERADORES);
                    crearEncabezados(hoja);
                } else {
                    asegurarEncabezados(hoja);
                }

                escribirOperadorEnHoja(libro, hoja, operador, salida);
            }
        } else {
            try (XSSFWorkbook libro = new XSSFWorkbook();
                 FileOutputStream salida = new FileOutputStream(archivo)) {
                Sheet hoja = libro.createSheet(HOJA_OPERADORES);
                crearEncabezados(hoja);
                escribirOperadorEnHoja(libro, hoja, operador, salida);
            }
        }
    }

    public int obtenerSiguienteId() {
        File archivo = new File(ARCHIVO_OPERADORES);
        if (!archivo.exists()) {
            return 1;
        }

           try (FileInputStream entrada = new FileInputStream(archivo);
               XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(HOJA_OPERADORES);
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

    public String copiarFotoOperador(File fotoOrigen, String nombreOperador) throws IOException {
        if (fotoOrigen == null) {
            return "";
        }

        File carpetaDestino = new File(Constantes.CARPETA_FOTOS_OPERADORES);
        if (!carpetaDestino.exists()) {
            carpetaDestino.mkdirs();
        }

        String nombreArchivo = limpiarNombreArchivo(nombreOperador) + "_" + System.currentTimeMillis() + obtenerExtension(fotoOrigen.getName());
        Path destino = new File(carpetaDestino, nombreArchivo).toPath();
        Files.copy(fotoOrigen.toPath(), destino, StandardCopyOption.REPLACE_EXISTING);
        return destino.toString();
    }

    public Operador buscarOperadorPorNombre(String nombreBuscado) {
        File archivo = new File(ARCHIVO_OPERADORES);

        if (!archivo.exists()) {
            System.out.println("No existe el archivo: " + ARCHIVO_OPERADORES);
            return null;
        }

           try (FileInputStream fis = new FileInputStream(archivo);
               XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

            Sheet hoja = workbook.getSheet(HOJA_OPERADORES);

            if (hoja == null) {
                System.out.println("No existe la hoja: " + HOJA_OPERADORES);
                return null;
            }

            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);

                if (fila == null) {
                    continue;
                }

                String nombreExcel = formatter.formatCellValue(fila.getCell(1)).trim();

                if (nombreExcel.equalsIgnoreCase(nombreBuscado.trim())) {
                    int id = Integer.parseInt(formatter.formatCellValue(fila.getCell(0)).trim());
                    String nss = obtenerValorColumna(fila, formatter, 2);
                    int edad;
                    String licencia;
                    int antiguedad;
                    double salario;
                    String rutaFoto;

                    if (fila.getLastCellNum() >= 8) {
                        edad = Integer.parseInt(obtenerValorColumna(fila, formatter, 3));
                        licencia = obtenerValorColumna(fila, formatter, 4);
                        antiguedad = Integer.parseInt(obtenerValorColumna(fila, formatter, 5));
                        salario = Double.parseDouble(obtenerValorColumna(fila, formatter, 6));
                        rutaFoto = obtenerValorColumna(fila, formatter, 7);
                    } else {
                        edad = Integer.parseInt(obtenerValorColumna(fila, formatter, 2));
                        licencia = obtenerValorColumna(fila, formatter, 3);
                        antiguedad = Integer.parseInt(obtenerValorColumna(fila, formatter, 4));
                        salario = Double.parseDouble(obtenerValorColumna(fila, formatter, 5));
                        rutaFoto = obtenerValorColumna(fila, formatter, 6);
                        nss = "";
                    }

                    return new Operador(id, nombreExcel, nss, edad, licencia, antiguedad, salario, rutaFoto);
                }
            }

        } catch (IOException e) {
            System.out.println("Error al leer el archivo de operadores: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Error al convertir datos numéricos del archivo Excel.");
        }

        return null;
    }

    private void crearEncabezados(Sheet hoja) {
        Row encabezado = hoja.createRow(0);
        encabezado.createCell(0).setCellValue("ID");
        encabezado.createCell(1).setCellValue("Nombre");
        encabezado.createCell(2).setCellValue("NSS");
        encabezado.createCell(3).setCellValue("Edad");
        encabezado.createCell(4).setCellValue("Licencia");
        encabezado.createCell(5).setCellValue("Antiguedad");
        encabezado.createCell(6).setCellValue("Salario");
        encabezado.createCell(7).setCellValue("Foto");
    }

    private void asegurarEncabezados(Sheet hoja) {
        Row encabezado = hoja.getRow(0);
        if (encabezado == null) {
            crearEncabezados(hoja);
            return;
        }

        encabezado.createCell(0).setCellValue("ID");
        encabezado.createCell(1).setCellValue("Nombre");
        encabezado.createCell(2).setCellValue("NSS");
        encabezado.createCell(3).setCellValue("Edad");
        encabezado.createCell(4).setCellValue("Licencia");
        encabezado.createCell(5).setCellValue("Antiguedad");
        encabezado.createCell(6).setCellValue("Salario");
        encabezado.createCell(7).setCellValue("Foto");
    }

    private void escribirOperadorEnHoja(XSSFWorkbook libro, Sheet hoja, Operador operador, FileOutputStream salida) throws IOException {
        int siguienteFila = obtenerSiguienteFila(hoja);
        Row fila = hoja.createRow(siguienteFila);
        fila.createCell(0).setCellValue(operador.getId());
        fila.createCell(1).setCellValue(operador.getNombre());
        fila.createCell(2).setCellValue(operador.getNss() != null ? operador.getNss() : "");
        fila.createCell(3).setCellValue(operador.getEdad());
        fila.createCell(4).setCellValue(operador.getTipoLicencia());
        fila.createCell(5).setCellValue(operador.getAntiguedad());
        fila.createCell(6).setCellValue(operador.getSalario());
        fila.createCell(7).setCellValue(operador.getRutaFoto() != null ? operador.getRutaFoto() : "");

        for (int i = 0; i <= 7; i++) {
            hoja.autoSizeColumn(i);
        }

        libro.write(salida);
    }

    private int obtenerSiguienteFila(Sheet hoja) {
        if (hoja.getRow(0) == null) {
            return 0;
        }
        return hoja.getLastRowNum() + 1;
    }

    private String limpiarNombreArchivo(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            return "operador";
        }
        return valor.trim().replaceAll("[^a-zA-Z0-9._-]", "_");
    }

    private String obtenerExtension(String nombreArchivo) {
        int indice = nombreArchivo.lastIndexOf('.');
        if (indice == -1 || indice == nombreArchivo.length() - 1) {
            return ".jpg";
        }
        return nombreArchivo.substring(indice);
    }

    private Operador leerOperadorDesdeFila(Row fila, DataFormatter formatter) {
        if (fila == null || fila.getCell(0) == null) {
            return null;
        }

        try {
            String valorId = formatter.formatCellValue(fila.getCell(0)).trim();
            if (valorId.isEmpty()) {
                return null;
            }

            int id = Integer.parseInt(valorId);
            String nombre = formatter.formatCellValue(fila.getCell(1)).trim();
            String nss = obtenerValorColumna(fila, formatter, 2);
            int edad;
            String licencia;
            int antiguedad;
            double salario;
            String rutaFoto;

            if (fila.getLastCellNum() >= 8) {
                edad = Integer.parseInt(obtenerValorColumna(fila, formatter, 3));
                licencia = obtenerValorColumna(fila, formatter, 4);
                antiguedad = Integer.parseInt(obtenerValorColumna(fila, formatter, 5));
                salario = Double.parseDouble(obtenerValorColumna(fila, formatter, 6));
                rutaFoto = obtenerValorColumna(fila, formatter, 7);
            } else {
                edad = Integer.parseInt(obtenerValorColumna(fila, formatter, 2));
                licencia = obtenerValorColumna(fila, formatter, 3);
                antiguedad = Integer.parseInt(obtenerValorColumna(fila, formatter, 4));
                salario = Double.parseDouble(obtenerValorColumna(fila, formatter, 5));
                rutaFoto = obtenerValorColumna(fila, formatter, 6);
                nss = "";
            }

            return new Operador(id, nombre, nss, edad, licencia, antiguedad, salario, rutaFoto);
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private String obtenerValorColumna(Row fila, DataFormatter formatter, int indice) {
        if (fila == null || fila.getCell(indice) == null) {
            return "";
        }

        return formatter.formatCellValue(fila.getCell(indice)).trim();
    }

    private void reescribirArchivo(List<Operador> operadores) throws IOException {
        File archivo = new File(ARCHIVO_OPERADORES);

        try (XSSFWorkbook libro = new XSSFWorkbook();
             FileOutputStream salida = new FileOutputStream(archivo)) {
            Sheet hoja = libro.createSheet(HOJA_OPERADORES);
            crearEncabezados(hoja);

            int filaIndex = 1;
            for (Operador operador : operadores) {
                Row fila = hoja.createRow(filaIndex++);
                fila.createCell(0).setCellValue(operador.getId());
                fila.createCell(1).setCellValue(operador.getNombre());
                fila.createCell(2).setCellValue(operador.getEdad());
                fila.createCell(3).setCellValue(operador.getTipoLicencia());
                fila.createCell(4).setCellValue(operador.getAntiguedad());
                fila.createCell(5).setCellValue(operador.getSalario());
                fila.createCell(6).setCellValue(operador.getRutaFoto() != null ? operador.getRutaFoto() : "");
            }

            for (int i = 0; i <= 6; i++) {
                hoja.autoSizeColumn(i);
            }

            libro.write(salida);
        }
    }
}