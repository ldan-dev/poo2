package com.ldan_dev.clase23_03;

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

public class UsuarioService {

    private static final String ARCHIVO_USUARIOS = Constantes.ARCHIVO_USUARIOS_EXCEL;
    private static final String HOJA_USUARIOS = Constantes.HOJA_USUARIOS;

    public void guardarUsuario(Usuario usuario) throws IOException {
        File archivo = new File(ARCHIVO_USUARIOS);

        if (archivo.exists()) {
            try (FileInputStream entrada = new FileInputStream(archivo);
                 XSSFWorkbook libro = new XSSFWorkbook(entrada);
                 FileOutputStream salida = new FileOutputStream(archivo)) {
                Sheet hoja = libro.getSheet(HOJA_USUARIOS);
                if (hoja == null) {
                    hoja = libro.createSheet(HOJA_USUARIOS);
                    crearEncabezados(hoja);
                }

                escribirUsuario(libro, hoja, usuario, salida);
            }
        } else {
            try (XSSFWorkbook libro = new XSSFWorkbook();
                 FileOutputStream salida = new FileOutputStream(archivo)) {
                Sheet hoja = libro.createSheet(HOJA_USUARIOS);
                crearEncabezados(hoja);
                escribirUsuario(libro, hoja, usuario, salida);
            }
        }
    }

    public int obtenerSiguienteId() {
        File archivo = new File(ARCHIVO_USUARIOS);
        if (!archivo.exists()) {
            return 1;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(HOJA_USUARIOS);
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

    public Usuario buscarUsuarioPorNombreUsuario(String nombreUsuarioBuscado) {
        File archivo = new File(ARCHIVO_USUARIOS);
        if (!archivo.exists()) {
            return null;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(HOJA_USUARIOS);
            if (hoja == null) {
                return null;
            }

            DataFormatter formatter = new DataFormatter();
            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                if (fila == null) {
                    continue;
                }

                String nombreUsuario = formatter.formatCellValue(fila.getCell(2)).trim();
                if (nombreUsuario.equalsIgnoreCase(nombreUsuarioBuscado.trim())) {
                    int id = Integer.parseInt(formatter.formatCellValue(fila.getCell(0)).trim());
                    String nombreCompleto = formatter.formatCellValue(fila.getCell(1)).trim();
                    String contrasena = formatter.formatCellValue(fila.getCell(3)).trim();
                    String rol = formatter.formatCellValue(fila.getCell(4)).trim();
                    String estado = formatter.formatCellValue(fila.getCell(5)).trim();
                    String correo = formatter.formatCellValue(fila.getCell(6)).trim();
                    String telefono = formatter.formatCellValue(fila.getCell(7)).trim();
                    String fechaAlta = formatter.formatCellValue(fila.getCell(8)).trim();
                    return new Usuario(id, nombreCompleto, nombreUsuario, contrasena, rol, estado, correo, telefono, fechaAlta);
                }
            }
        } catch (IOException | NumberFormatException e) {
            return null;
        }

        return null;
    }

    public Usuario buscarUsuarioPorId(int idBuscado) {
        File archivo = new File(ARCHIVO_USUARIOS);
        if (!archivo.exists()) {
            return null;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(HOJA_USUARIOS);
            if (hoja == null) {
                return null;
            }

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
                    String nombreCompleto = formatter.formatCellValue(fila.getCell(1)).trim();
                    String nombreUsuario = formatter.formatCellValue(fila.getCell(2)).trim();
                    String contrasena = formatter.formatCellValue(fila.getCell(3)).trim();
                    String rol = formatter.formatCellValue(fila.getCell(4)).trim();
                    String estado = formatter.formatCellValue(fila.getCell(5)).trim();
                    String correo = formatter.formatCellValue(fila.getCell(6)).trim();
                    String telefono = formatter.formatCellValue(fila.getCell(7)).trim();
                    String fechaAlta = formatter.formatCellValue(fila.getCell(8)).trim();
                    return new Usuario(idBuscado, nombreCompleto, nombreUsuario, contrasena, rol, estado, correo, telefono, fechaAlta);
                }
            }
        } catch (IOException | NumberFormatException e) {
            return null;
        }

        return null;
    }

    public List<String> obtenerUsuariosRegistrados() {
        List<String> usuarios = new ArrayList<>();
        File archivo = new File(ARCHIVO_USUARIOS);

        if (!archivo.exists()) {
            return usuarios;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(HOJA_USUARIOS);
            if (hoja == null) {
                return usuarios;
            }

            DataFormatter formatter = new DataFormatter();
            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                if (fila == null) {
                    continue;
                }

                String nombreCompleto = formatter.formatCellValue(fila.getCell(1)).trim();
                String nombreUsuario = formatter.formatCellValue(fila.getCell(2)).trim();
                if (!nombreUsuario.isEmpty()) {
                    usuarios.add(nombreUsuario + " - " + nombreCompleto);
                }
            }
        } catch (IOException e) {
            return usuarios;
        }

        Collections.sort(usuarios, String.CASE_INSENSITIVE_ORDER);
        return usuarios;
    }

    public List<Usuario> obtenerTodosLosUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        File archivo = new File(ARCHIVO_USUARIOS);

        if (!archivo.exists()) {
            return usuarios;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(HOJA_USUARIOS);
            if (hoja == null) {
                return usuarios;
            }

            DataFormatter formatter = new DataFormatter();
            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                Usuario usuario = leerUsuarioDesdeFila(fila, formatter);
                if (usuario != null) {
                    usuarios.add(usuario);
                }
            }
        } catch (IOException e) {
            return usuarios;
        }

        return usuarios;
    }

    public boolean actualizarUsuario(Usuario usuarioActualizado) throws IOException {
        List<Usuario> usuarios = obtenerTodosLosUsuarios();
        boolean encontrado = false;

        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getId() == usuarioActualizado.getId()) {
                usuarios.set(i, usuarioActualizado);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            return false;
        }

        reescribirArchivo(usuarios);
        return true;
    }

    public boolean eliminarUsuarioPorId(int idBuscado) throws IOException {
        List<Usuario> usuarios = obtenerTodosLosUsuarios();
        boolean eliminado = usuarios.removeIf(usuario -> usuario.getId() == idBuscado);

        if (!eliminado) {
            return false;
        }

        reescribirArchivo(usuarios);
        return true;
    }

    private void crearEncabezados(Sheet hoja) {
        Row encabezado = hoja.createRow(0);
        encabezado.createCell(0).setCellValue("ID");
        encabezado.createCell(1).setCellValue("NombreCompleto");
        encabezado.createCell(2).setCellValue("NombreUsuario");
        encabezado.createCell(3).setCellValue("Contrasena");
        encabezado.createCell(4).setCellValue("Rol");
        encabezado.createCell(5).setCellValue("Estado");
        encabezado.createCell(6).setCellValue("Correo");
        encabezado.createCell(7).setCellValue("Telefono");
        encabezado.createCell(8).setCellValue("FechaAlta");
    }

    private void escribirUsuario(XSSFWorkbook libro, Sheet hoja, Usuario usuario, FileOutputStream salida) throws IOException {
        int siguienteFila = hoja.getRow(0) == null ? 0 : hoja.getLastRowNum() + 1;
        Row fila = hoja.createRow(siguienteFila);
        fila.createCell(0).setCellValue(usuario.getId());
        fila.createCell(1).setCellValue(usuario.getNombreCompleto());
        fila.createCell(2).setCellValue(usuario.getNombreUsuario());
        fila.createCell(3).setCellValue(usuario.getContrasena());
        fila.createCell(4).setCellValue(usuario.getRol());
        fila.createCell(5).setCellValue(usuario.getEstado());
        fila.createCell(6).setCellValue(usuario.getCorreo());
        fila.createCell(7).setCellValue(usuario.getTelefono());
        fila.createCell(8).setCellValue(usuario.getFechaAlta());

        for (int i = 0; i <= 8; i++) {
            hoja.autoSizeColumn(i);
        }

        libro.write(salida);
    }

    private Usuario leerUsuarioDesdeFila(Row fila, DataFormatter formatter) {
        if (fila == null || fila.getCell(0) == null) {
            return null;
        }

        try {
            String valorId = formatter.formatCellValue(fila.getCell(0)).trim();
            if (valorId.isEmpty()) {
                return null;
            }

            int id = Integer.parseInt(valorId);
            String nombreCompleto = formatter.formatCellValue(fila.getCell(1)).trim();
            String nombreUsuario = formatter.formatCellValue(fila.getCell(2)).trim();
            String contrasena = formatter.formatCellValue(fila.getCell(3)).trim();
            String rol = formatter.formatCellValue(fila.getCell(4)).trim();
            String estado = formatter.formatCellValue(fila.getCell(5)).trim();
            String correo = formatter.formatCellValue(fila.getCell(6)).trim();
            String telefono = formatter.formatCellValue(fila.getCell(7)).trim();
            String fechaAlta = formatter.formatCellValue(fila.getCell(8)).trim();
            return new Usuario(id, nombreCompleto, nombreUsuario, contrasena, rol, estado, correo, telefono, fechaAlta);
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private void reescribirArchivo(List<Usuario> usuarios) throws IOException {
        File archivo = new File(ARCHIVO_USUARIOS);

        try (XSSFWorkbook libro = new XSSFWorkbook();
             FileOutputStream salida = new FileOutputStream(archivo)) {
            Sheet hoja = libro.createSheet(HOJA_USUARIOS);
            crearEncabezados(hoja);

            int filaIndex = 1;
            for (Usuario usuario : usuarios) {
                Row fila = hoja.createRow(filaIndex++);
                fila.createCell(0).setCellValue(usuario.getId());
                fila.createCell(1).setCellValue(usuario.getNombreCompleto());
                fila.createCell(2).setCellValue(usuario.getNombreUsuario());
                fila.createCell(3).setCellValue(usuario.getContrasena());
                fila.createCell(4).setCellValue(usuario.getRol());
                fila.createCell(5).setCellValue(usuario.getEstado());
                fila.createCell(6).setCellValue(usuario.getCorreo());
                fila.createCell(7).setCellValue(usuario.getTelefono());
                fila.createCell(8).setCellValue(usuario.getFechaAlta());
            }

            for (int i = 0; i <= 8; i++) {
                hoja.autoSizeColumn(i);
            }

            libro.write(salida);
        }
    }
}