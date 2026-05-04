/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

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

/**
 * Universidad de Guanajuato - DICIS
 * Carrera: Licenciatura en Ingeniería de Datos e Inteligencia Artificial
 * * @author Leonardo Daniel Aviña Neri
 * @fecha Apr 30, 2026
 * @uda Programación Orientada A Objetos 2
 * @descripcion: [...]
 */
public class UrgenciaService {

	private static final String ARCHIVO_URGENCIAS = Constantes.ARCHIVO_URGENCIA;
	private static final String HOJA_URGENCIAS = Constantes.HOJA_URGENCIA;

	public void guardarUrgencia(Urgencia urgencia) throws IOException {
		File archivo = new File(ARCHIVO_URGENCIAS);

		if (archivo.exists()) {
			try (FileInputStream entrada = new FileInputStream(archivo);
				 XSSFWorkbook libro = new XSSFWorkbook(entrada);
				 FileOutputStream salida = new FileOutputStream(archivo)) {
				Sheet hoja = libro.getSheet(HOJA_URGENCIAS);

				if (hoja == null) {
					hoja = libro.createSheet(HOJA_URGENCIAS);
					crearEncabezados(hoja);
				}

				if (buscarFilaPorId(hoja, urgencia.getId()) != -1) {
					throw new IOException("Ya existe una urgencia con ese ID.");
				}

				escribirUrgenciaEnHoja(libro, hoja, urgencia, salida);
			}
		} else {
			try (XSSFWorkbook libro = new XSSFWorkbook();
				 FileOutputStream salida = new FileOutputStream(archivo)) {
				Sheet hoja = libro.createSheet(HOJA_URGENCIAS);
				crearEncabezados(hoja);
				escribirUrgenciaEnHoja(libro, hoja, urgencia, salida);
			}
		}
	}

	public int obtenerSiguienteId() {
		File archivo = new File(ARCHIVO_URGENCIAS);
		if (!archivo.exists()) {
			return 1;
		}

		try (FileInputStream entrada = new FileInputStream(archivo);
			 XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
			Sheet hoja = libro.getSheet(HOJA_URGENCIAS);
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

	public Urgencia buscarUrgenciaPorId(int idBuscado) {
		File archivo = new File(ARCHIVO_URGENCIAS);
		if (!archivo.exists()) {
			return null;
		}

		try (FileInputStream entrada = new FileInputStream(archivo);
			 XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
			Sheet hoja = libro.getSheet(HOJA_URGENCIAS);
			if (hoja == null) {
				return null;
			}

			int filaEncontrada = buscarFilaPorId(hoja, idBuscado);
			if (filaEncontrada == -1) {
				return null;
			}

			return leerUrgenciaDesdeFila(hoja.getRow(filaEncontrada));
		} catch (IOException | NumberFormatException e) {
			return null;
		}
	}

	public List<String> obtenerUrgenciasRegistradas() {
		List<String> urgencias = new ArrayList<>();
		File archivo = new File(ARCHIVO_URGENCIAS);

		if (!archivo.exists()) {
			return urgencias;
		}

		try (FileInputStream entrada = new FileInputStream(archivo);
			 XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
			Sheet hoja = libro.getSheet(HOJA_URGENCIAS);
			if (hoja == null) {
				return urgencias;
			}

			DataFormatter formatter = new DataFormatter();
			for (int i = 1; i <= hoja.getLastRowNum(); i++) {
				Row fila = hoja.getRow(i);
				if (fila == null) {
					continue;
				}

				String id = formatter.formatCellValue(fila.getCell(0)).trim();
				String folioPaciente = formatter.formatCellValue(fila.getCell(1)).trim();
				String folioMedico = formatter.formatCellValue(fila.getCell(2)).trim();
				String tipoUrgencia = formatter.formatCellValue(fila.getCell(3)).trim();
				String fecha = formatter.formatCellValue(fila.getCell(4)).trim();
				if (!id.isEmpty()) {
					urgencias.add(id + " - " + folioPaciente + " - " + folioMedico + " - " + tipoUrgencia + " - " + fecha);
				}
			}
		} catch (IOException e) {
			return urgencias;
		}

		Collections.sort(urgencias, String.CASE_INSENSITIVE_ORDER);
		return urgencias;
	}

	public List<Urgencia> obtenerTodasLasUrgencias() {
		List<Urgencia> urgencias = new ArrayList<>();
		File archivo = new File(ARCHIVO_URGENCIAS);

		if (!archivo.exists()) {
			return urgencias;
		}

		try (FileInputStream entrada = new FileInputStream(archivo);
			 XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
			Sheet hoja = libro.getSheet(HOJA_URGENCIAS);
			if (hoja == null) {
				return urgencias;
			}

			DataFormatter formatter = new DataFormatter();
			for (int i = 1; i <= hoja.getLastRowNum(); i++) {
				Row fila = hoja.getRow(i);
				Urgencia urgencia = leerUrgenciaDesdeFila(fila);
				if (urgencia != null) {
					urgencias.add(urgencia);
				}
			}
		} catch (IOException e) {
			return urgencias;
		}

		return urgencias;
	}

	public boolean actualizarUrgencia(Urgencia urgenciaActualizada) throws IOException {
		List<Urgencia> urgencias = obtenerTodasLasUrgencias();
		boolean encontrado = false;

		for (int i = 0; i < urgencias.size(); i++) {
			if (urgencias.get(i).getId() == urgenciaActualizada.getId()) {
				urgencias.set(i, urgenciaActualizada);
				encontrado = true;
				break;
			}
		}

		if (!encontrado) {
			return false;
		}

		reescribirArchivo(urgencias);
		return true;
	}

	public boolean eliminarUrgenciaPorId(int idBuscado) throws IOException {
		List<Urgencia> urgencias = obtenerTodasLasUrgencias();
		boolean eliminado = urgencias.removeIf(urgencia -> urgencia.getId() == idBuscado);

		if (!eliminado) {
			return false;
		}

		reescribirArchivo(urgencias);
		return true;
	}

	private void crearEncabezados(Sheet hoja) {
		Row encabezado = hoja.createRow(0);
		encabezado.createCell(0).setCellValue("ID");
		encabezado.createCell(1).setCellValue("FolioPaciente");
		encabezado.createCell(2).setCellValue("FolioMedico");
		encabezado.createCell(3).setCellValue("TipoUrgencia");
		encabezado.createCell(4).setCellValue("Fecha");
	}

	private void escribirUrgenciaEnHoja(XSSFWorkbook libro, Sheet hoja, Urgencia urgencia, FileOutputStream salida) throws IOException {
		int siguienteFila = hoja.getRow(0) == null ? 0 : hoja.getLastRowNum() + 1;
		Row fila = hoja.createRow(siguienteFila);
		escribirEnFila(fila, urgencia);

		for (int i = 0; i <= 4; i++) {
			hoja.autoSizeColumn(i);
		}

		libro.write(salida);
	}

	private void escribirEnFila(Row fila, Urgencia urgencia) {
		fila.createCell(0).setCellValue(urgencia.getId());
		fila.createCell(1).setCellValue(urgencia.getFolio_paciente());
		fila.createCell(2).setCellValue(urgencia.getFolio_medico());
		fila.createCell(3).setCellValue(urgencia.getTipo_urgencia());
		fila.createCell(4).setCellValue(urgencia.getFecha());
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

	private Urgencia leerUrgenciaDesdeFila(Row fila) {
		if (fila == null) {
			return null;
		}

		DataFormatter formatter = new DataFormatter();

		try {
			String valorId = formatter.formatCellValue(fila.getCell(0)).trim();
			if (valorId.isEmpty()) {
				return null;
			}

			int id = Integer.parseInt(valorId);
			int folioPaciente = Integer.parseInt(formatter.formatCellValue(fila.getCell(1)).trim());
			int folioMedico = Integer.parseInt(formatter.formatCellValue(fila.getCell(2)).trim());
			int tipoUrgencia = Integer.parseInt(formatter.formatCellValue(fila.getCell(3)).trim());
			String fecha = formatter.formatCellValue(fila.getCell(4)).trim();
			return new Urgencia(id, folioPaciente, folioMedico, tipoUrgencia, fecha);
		} catch (NumberFormatException ex) {
			return null;
		}
	}

	private void reescribirArchivo(List<Urgencia> urgencias) throws IOException {
		File archivo = new File(ARCHIVO_URGENCIAS);

		try (XSSFWorkbook libro = new XSSFWorkbook();
			 FileOutputStream salida = new FileOutputStream(archivo)) {
			Sheet hoja = libro.createSheet(HOJA_URGENCIAS);
			crearEncabezados(hoja);

			int filaIndex = 1;
			for (Urgencia urgencia : urgencias) {
				Row fila = hoja.createRow(filaIndex++);
				escribirEnFila(fila, urgencia);
			}

			for (int i = 0; i <= 4; i++) {
				hoja.autoSizeColumn(i);
			}

			libro.write(salida);
		}
	}
}
