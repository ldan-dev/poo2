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

    public Operador buscarOperadorPorId(String idBuscado) {
        for (Operador operador : obtenerTodosLosOperadores()) {
            if (operador.getId().equals(idBuscado)) {
                return operador;
            }
        }
        return null;
    }

    public boolean actualizarOperador(Operador operadorActualizado) throws IOException {
        List<Operador> operadores = obtenerTodosLosOperadores();
        boolean encontrado = false;

        for (int i = 0; i < operadores.size(); i++) {
            if (operadores.get(i).getId().equals(operadorActualizado.getId())) {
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

    public boolean eliminarOperadorPorId(String idBuscado) throws IOException {
        List<Operador> operadores = obtenerTodosLosOperadores();
        boolean eliminado = operadores.removeIf(operador -> operador.getId().equals(idBuscado));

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

    public String obtenerSiguienteId() {
        File archivo = new File(ARCHIVO_OPERADORES);
        if (!archivo.exists()) {
            return "1";
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(HOJA_OPERADORES);
            if (hoja == null) {
                return "1";
            }

            DataFormatter formatter = new DataFormatter();
            for (int i = hoja.getLastRowNum(); i >= 1; i--) {
                Row fila = hoja.getRow(i);
                if (fila == null || fila.getCell(0) == null) {
                    continue;
                }
                String valor = formatter.formatCellValue(fila.getCell(0)).trim();
                if (!valor.isEmpty()) {
                    try {
                        return String.valueOf(Integer.parseInt(valor) + 1);
                    } catch (NumberFormatException e) {
                        return "1";
                    }
                }
            }
        } catch (IOException e) {
            return "1";
        }

        return "1";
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
            return null;
        }

        try (FileInputStream fis = new FileInputStream(archivo);
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

            Sheet hoja = workbook.getSheet(HOJA_OPERADORES);

            if (hoja == null) {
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
                    return leerOperadorDesdeFila(fila, formatter);
                }
            }

        } catch (IOException e) {
            return null;
        }

        return null;
    }

    private void crearEncabezados(Sheet hoja) {
        Row encabezado = hoja.createRow(0);
        encabezado.createCell(0).setCellValue("ID");
        encabezado.createCell(1).setCellValue("Nombre");
        encabezado.createCell(2).setCellValue("ApellidoP");
        encabezado.createCell(3).setCellValue("ApellidoM");
        encabezado.createCell(4).setCellValue("Edad");
        encabezado.createCell(5).setCellValue("Sexo");
        encabezado.createCell(6).setCellValue("Telefono");
        encabezado.createCell(7).setCellValue("Correo");
        encabezado.createCell(8).setCellValue("Direccion");
        encabezado.createCell(9).setCellValue("CURP");
        encabezado.createCell(10).setCellValue("RFC");
        encabezado.createCell(11).setCellValue("NSS");
        encabezado.createCell(12).setCellValue("Nacionalidad");
        encabezado.createCell(13).setCellValue("Salario");
        encabezado.createCell(14).setCellValue("Licencia");
        encabezado.createCell(15).setCellValue("Antiguedad");
        encabezado.createCell(16).setCellValue("Turno");
        encabezado.createCell(17).setCellValue("Contrato");
        encabezado.createCell(18).setCellValue("Estado");
        encabezado.createCell(19).setCellValue("Usuario");
        encabezado.createCell(20).setCellValue("Password");
        encabezado.createCell(21).setCellValue("Rol");
        encabezado.createCell(22).setCellValue("Foto");
    }

    private void asegurarEncabezados(Sheet hoja) {
        Row encabezado = hoja.getRow(0);
        if (encabezado == null) {
            crearEncabezados(hoja);
        }
    }

    private void escribirOperadorEnHoja(XSSFWorkbook libro, Sheet hoja, Operador operador, FileOutputStream salida) throws IOException {
        int siguienteFila = obtenerSiguienteFila(hoja);
        Row fila = hoja.createRow(siguienteFila);
        
        fila.createCell(0).setCellValue(operador.getId());
        fila.createCell(1).setCellValue(operador.getNombre());
        fila.createCell(2).setCellValue(operador.getApellidoP());
        fila.createCell(3).setCellValue(operador.getApellidoM());
        fila.createCell(4).setCellValue(operador.getEdad());
        fila.createCell(5).setCellValue(operador.getSexo());
        fila.createCell(6).setCellValue(operador.getTelefono());
        fila.createCell(7).setCellValue(operador.getCorreo());
        fila.createCell(8).setCellValue(operador.getDireccion());
        fila.createCell(9).setCellValue(operador.getCurp());
        fila.createCell(10).setCellValue(operador.getRfc());
        fila.createCell(11).setCellValue(operador.getNss());
        fila.createCell(12).setCellValue(operador.getNacionalidad());
        fila.createCell(13).setCellValue(operador.getSalario());
        fila.createCell(14).setCellValue(operador.getLicencia());
        fila.createCell(15).setCellValue(operador.getAntiguedad());
        fila.createCell(16).setCellValue(operador.getTurno());
        fila.createCell(17).setCellValue(operador.getContrato());
        fila.createCell(18).setCellValue(operador.getEstado());
        fila.createCell(19).setCellValue(operador.getUsuario());
        fila.createCell(20).setCellValue(operador.getPassword());
        fila.createCell(21).setCellValue(operador.getRol());
        fila.createCell(22).setCellValue(operador.getRutaFoto() != null ? operador.getRutaFoto() : "");

        for (int i = 0; i <= 22; i++) {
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
            String id = formatter.formatCellValue(fila.getCell(0)).trim();
            if (id.isEmpty()) {
                return null;
            }

            String nombre = obtenerValorColumna(fila, formatter, 1);
            String apellidoP = obtenerValorColumna(fila, formatter, 2);
            String apellidoM = obtenerValorColumna(fila, formatter, 3);
            int edad = Integer.parseInt(obtenerValorColumna(fila, formatter, 4));
            String sexo = obtenerValorColumna(fila, formatter, 5);
            String telefono = obtenerValorColumna(fila, formatter, 6);
            String correo = obtenerValorColumna(fila, formatter, 7);
            String direccion = obtenerValorColumna(fila, formatter, 8);
            String curp = obtenerValorColumna(fila, formatter, 9);
            String rfc = obtenerValorColumna(fila, formatter, 10);
            String nss = obtenerValorColumna(fila, formatter, 11);
            String nacionalidad = obtenerValorColumna(fila, formatter, 12);
            double salario = Double.parseDouble(obtenerValorColumna(fila, formatter, 13));
            String licencia = obtenerValorColumna(fila, formatter, 14);
            int antiguedad = Integer.parseInt(obtenerValorColumna(fila, formatter, 15));
            String turno = obtenerValorColumna(fila, formatter, 16);
            String contrato = obtenerValorColumna(fila, formatter, 17);
            String estado = obtenerValorColumna(fila, formatter, 18);
            String usuario = obtenerValorColumna(fila, formatter, 19);
            String password = obtenerValorColumna(fila, formatter, 20);
            String rol = obtenerValorColumna(fila, formatter, 21);
            String rutaFoto = obtenerValorColumna(fila, formatter, 22);

            return new Operador(id, nombre, apellidoP, apellidoM, edad, sexo, telefono, correo,
                    direccion, curp, rfc, nss, nacionalidad, salario, licencia, antiguedad,
                    turno, contrato, estado, usuario, password, rol, 
                    (rutaFoto != null && !rutaFoto.isEmpty() ? rutaFoto : null));
        } catch (Exception ex) {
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
                fila.createCell(2).setCellValue(operador.getApellidoP());
                fila.createCell(3).setCellValue(operador.getApellidoM());
                fila.createCell(4).setCellValue(operador.getEdad());
                fila.createCell(5).setCellValue(operador.getSexo());
                fila.createCell(6).setCellValue(operador.getTelefono());
                fila.createCell(7).setCellValue(operador.getCorreo());
                fila.createCell(8).setCellValue(operador.getDireccion());
                fila.createCell(9).setCellValue(operador.getCurp());
                fila.createCell(10).setCellValue(operador.getRfc());
                fila.createCell(11).setCellValue(operador.getNss());
                fila.createCell(12).setCellValue(operador.getNacionalidad());
                fila.createCell(13).setCellValue(operador.getSalario());
                fila.createCell(14).setCellValue(operador.getLicencia());
                fila.createCell(15).setCellValue(operador.getAntiguedad());
                fila.createCell(16).setCellValue(operador.getTurno());
                fila.createCell(17).setCellValue(operador.getContrato());
                fila.createCell(18).setCellValue(operador.getEstado());
                fila.createCell(19).setCellValue(operador.getUsuario());
                fila.createCell(20).setCellValue(operador.getPassword());
                fila.createCell(21).setCellValue(operador.getRol());
                fila.createCell(22).setCellValue(operador.getRutaFoto() != null ? operador.getRutaFoto() : "");
            }

            for (int i = 0; i <= 22; i++) {
                hoja.autoSizeColumn(i);
            }

            libro.write(salida);
        }
    }
}