package com.ldan_dev.examen_1;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class PacienteService {

    private static final String ARCHIVO_PACIENTES = Constantes.ARCHIVO_PACIENTE;
    private static final String HOJA_PACIENTES = Constantes.HOJA_PACIENTE;

    public void guardarPaciente(Paciente paciente) throws IOException {
        
        File archivo = new File(ARCHIVO_PACIENTES);

        if (archivo.exists()) {
            try (FileInputStream entrada = new FileInputStream(archivo);
                 XSSFWorkbook libro = new XSSFWorkbook(entrada);
                 FileOutputStream salida = new FileOutputStream(archivo)) {
                Sheet hoja = libro.getSheet(HOJA_PACIENTES);

                if (hoja == null) {
                    hoja = libro.createSheet(HOJA_PACIENTES);
                    crearEncabezados(hoja);
                }

                escribirPaciente(libro, hoja, paciente, salida);
            }
        } else {
            try (XSSFWorkbook libro = new XSSFWorkbook();
                 FileOutputStream salida = new FileOutputStream(archivo)) {
                Sheet hoja = libro.createSheet(HOJA_PACIENTES);
                crearEncabezados(hoja);
                escribirPaciente(libro, hoja, paciente, salida);
            }
        }
    }

    public int obtenerSiguienteId() {
        File archivo = new File(ARCHIVO_PACIENTES);
        if (!archivo.exists()) {
            return 1;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(HOJA_PACIENTES);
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

    public Paciente buscarPacientePorFolio(int folioBuscado) {
        File archivo = new File(ARCHIVO_PACIENTES);
        if (!archivo.exists()) {
            return null;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(HOJA_PACIENTES);
            if (hoja == null) {
                return null;
            }

            DataFormatter formatter = new DataFormatter();
            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                if (fila == null || fila.getCell(0) == null) {
                    continue;
                }

                String valorFolio = formatter.formatCellValue(fila.getCell(0)).trim();
                if (valorFolio.isEmpty()) {
                    continue;
                }

                if (Integer.parseInt(valorFolio) == folioBuscado) {
                    String nombre = formatter.formatCellValue(fila.getCell(1)).trim();
                    String edad = formatter.formatCellValue(fila.getCell(2)).trim();
                    String sexo = formatter.formatCellValue(fila.getCell(3)).trim();
                    String tipoSanguineo = formatter.formatCellValue(fila.getCell(4)).trim();
                    String telefono = formatter.formatCellValue(fila.getCell(5)).trim();
                    String direccion = formatter.formatCellValue(fila.getCell(6)).trim();
                    return new Paciente(folioBuscado, nombre, edad, sexo, tipoSanguineo, telefono, direccion);
                }
            }
        } catch (IOException | NumberFormatException e) {
            return null;
        }

        return null;
    }

    public List<String> obtenerPacientesRegistrados() {
        List<String> pacientes = new ArrayList<>();
        File archivo = new File(ARCHIVO_PACIENTES);

        if (!archivo.exists()) {
            return pacientes;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(HOJA_PACIENTES);
            if (hoja == null) {
                return pacientes;
            }

            DataFormatter formatter = new DataFormatter();
            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                if (fila == null) {
                    continue;
                }

                String folio = formatter.formatCellValue(fila.getCell(0)).trim();
                String nombre = formatter.formatCellValue(fila.getCell(1)).trim();
                if (!nombre.isEmpty()) {
                    pacientes.add(folio + " - " + nombre);
                }
            }
        } catch (IOException e) {
            return pacientes;
        }

        Collections.sort(pacientes, String.CASE_INSENSITIVE_ORDER);
        return pacientes;
    }

    public List<Paciente> obtenerTodosLosPacientes() {
        List<Paciente> pacientes = new ArrayList<>();
        File archivo = new File(ARCHIVO_PACIENTES);

        if (!archivo.exists()) {
            return pacientes;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(HOJA_PACIENTES);
            if (hoja == null) {
                return pacientes;
            }

            DataFormatter formatter = new DataFormatter();
            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                Paciente paciente = leerPacienteDesdeFila(fila, formatter);
                if (paciente != null) {
                    pacientes.add(paciente);
                }
            }
        } catch (IOException e) {
            return pacientes;
        }

        return pacientes;
    }

    public boolean actualizarPaciente(Paciente pacienteActualizado) throws IOException {
        List<Paciente> pacientes = obtenerTodosLosPacientes();
        boolean encontrado = false;

        for (int i = 0; i < pacientes.size(); i++) {
            if (pacientes.get(i).getFolio() == pacienteActualizado.getFolio()) {
                pacientes.set(i, pacienteActualizado);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            return false;
        }

        reescribirArchivo(pacientes);
        return true;
    }

    public boolean eliminarPacientePorFolio(int folioBuscado) throws IOException {
        List<Paciente> pacientes = obtenerTodosLosPacientes();
        boolean eliminado = pacientes.removeIf(paciente -> paciente.getFolio() == folioBuscado);

        if (!eliminado) {
            return false;
        }

        reescribirArchivo(pacientes);
        return true;
    }

    private void crearEncabezados(Sheet hoja) {
        Row encabezado = hoja.createRow(0);
        encabezado.createCell(0).setCellValue("folio");
        encabezado.createCell(1).setCellValue("nombre");
        encabezado.createCell(2).setCellValue("edad");
        encabezado.createCell(3).setCellValue("sexo");
        encabezado.createCell(4).setCellValue("tipo_sanguineo");
        encabezado.createCell(5).setCellValue("telefono");
        encabezado.createCell(6).setCellValue("direccion");
    }

    private void escribirPaciente(XSSFWorkbook libro, Sheet hoja, Paciente paciente, FileOutputStream salida) throws IOException {
        int siguienteFila = hoja.getRow(0) == null ? 0 : hoja.getLastRowNum() + 1;
        Row fila = hoja.createRow(siguienteFila);
        fila.createCell(0).setCellValue(paciente.getFolio());
        fila.createCell(1).setCellValue(paciente.getNombre());
        fila.createCell(2).setCellValue(paciente.getEdad());
        fila.createCell(3).setCellValue(paciente.getSexo());
        fila.createCell(4).setCellValue(paciente.getTipoSanguineo());
        fila.createCell(5).setCellValue(paciente.getTelefono());
        fila.createCell(6).setCellValue(paciente.getDireccion());

        for (int i = 0; i <= 6; i++) {
            hoja.autoSizeColumn(i);
        }

        libro.write(salida);
    }

    private void reescribirArchivo(List<Paciente> pacientes) throws IOException {
        File archivo = new File(ARCHIVO_PACIENTES);

        try (XSSFWorkbook libro = new XSSFWorkbook();
             FileOutputStream salida = new FileOutputStream(archivo)) {
            Sheet hoja = libro.createSheet(HOJA_PACIENTES);
            crearEncabezados(hoja);

            int filaIndex = 1;
            for (Paciente paciente : pacientes) {
                Row fila = hoja.createRow(filaIndex++);
                fila.createCell(0).setCellValue(paciente.getFolio());
                fila.createCell(1).setCellValue(paciente.getNombre());
                fila.createCell(2).setCellValue(paciente.getEdad());
                fila.createCell(3).setCellValue(paciente.getSexo());
                fila.createCell(4).setCellValue(paciente.getTipoSanguineo());
                fila.createCell(5).setCellValue(paciente.getTelefono());
                fila.createCell(6).setCellValue(paciente.getDireccion());
            }

            for (int i = 0; i <= 6; i++) {
                hoja.autoSizeColumn(i);
            }

            libro.write(salida);
        }
    }

    private Paciente leerPacienteDesdeFila(Row fila, DataFormatter formatter) {
        if (fila == null || fila.getCell(0) == null) {
            return null;
        }

        try {
            String valorFolio = formatter.formatCellValue(fila.getCell(0)).trim();
            if (valorFolio.isEmpty()) {
                return null;
            }

            int folio = Integer.parseInt(valorFolio);
            String nombre = formatter.formatCellValue(fila.getCell(1)).trim();
            String edad = formatter.formatCellValue(fila.getCell(2)).trim();
            String sexo = formatter.formatCellValue(fila.getCell(3)).trim();
            String tipoSanguineo = formatter.formatCellValue(fila.getCell(4)).trim();
            String telefono = formatter.formatCellValue(fila.getCell(5)).trim();
            String direccion = formatter.formatCellValue(fila.getCell(6)).trim();
            return new Paciente(folio, nombre, edad, sexo, tipoSanguineo, telefono, direccion);
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}
