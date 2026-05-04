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
public class ConsultaService {

	private static final String ARCHIVO_CONSULTAS = Constantes.ARCHIVO_CONSULTA;
	private static final String HOJA_CONSULTAS = Constantes.HOJA_CONSULTA;

	public void guardarConsulta(Consulta consulta) throws IOException {
		File archivo = new File(ARCHIVO_CONSULTAS);

		if (archivo.exists()) {
			try (FileInputStream entrada = new FileInputStream(archivo);
				 XSSFWorkbook libro = new XSSFWorkbook(entrada);
				 FileOutputStream salida = new FileOutputStream(archivo)) {
				Sheet hoja = libro.getSheet(HOJA_CONSULTAS);

				if (hoja == null) {
					hoja = libro.createSheet(HOJA_CONSULTAS);
					crearEncabezados(hoja);
				}

				if (buscarFilaPorId(hoja, consulta.getId()) != -1) {
					throw new IOException("Ya existe una consulta con ese ID.");
				}

				escribirConsultaEnHoja(libro, hoja, consulta, salida);
			}
		} else {
			try (XSSFWorkbook libro = new XSSFWorkbook();
				 FileOutputStream salida = new FileOutputStream(archivo)) {
				Sheet hoja = libro.createSheet(HOJA_CONSULTAS);
				crearEncabezados(hoja);
				escribirConsultaEnHoja(libro, hoja, consulta, salida);
			}
		}
	}

	public int obtenerSiguienteId() {
		File archivo = new File(ARCHIVO_CONSULTAS);
		if (!archivo.exists()) {
			return 1;
		}

		try (FileInputStream entrada = new FileInputStream(archivo);
			 XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
			Sheet hoja = libro.getSheet(HOJA_CONSULTAS);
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

	public Consulta buscarConsultaPorId(int idBuscado) {
		File archivo = new File(ARCHIVO_CONSULTAS);
		if (!archivo.exists()) {
			return null;
		}

		try (FileInputStream entrada = new FileInputStream(archivo);
			 XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
			Sheet hoja = libro.getSheet(HOJA_CONSULTAS);
			if (hoja == null) {
				return null;
			}

			int filaEncontrada = buscarFilaPorId(hoja, idBuscado);
			if (filaEncontrada == -1) {
				return null;
			}

			return leerConsultaDesdeFila(hoja.getRow(filaEncontrada));
		} catch (IOException | NumberFormatException e) {
			return null;
		}
	}

	public List<String> obtenerConsultasRegistradas() {
		List<String> consultas = new ArrayList<>();
		File archivo = new File(ARCHIVO_CONSULTAS);

		if (!archivo.exists()) {
			return consultas;
		}

		try (FileInputStream entrada = new FileInputStream(archivo);
			 XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
			Sheet hoja = libro.getSheet(HOJA_CONSULTAS);
			if (hoja == null) {
				return consultas;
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
				String fecha = formatter.formatCellValue(fila.getCell(3)).trim();
				if (!id.isEmpty()) {
					consultas.add(id + " - " + folioPaciente + " - " + folioMedico + " - " + fecha);
				}
			}
		} catch (IOException e) {
			return consultas;
		}

		Collections.sort(consultas, String.CASE_INSENSITIVE_ORDER);
		return consultas;
	}

	public List<Consulta> obtenerTodasLasConsultas() {
		List<Consulta> consultas = new ArrayList<>();
		File archivo = new File(ARCHIVO_CONSULTAS);

		if (!archivo.exists()) {
			return consultas;
		}

		try (FileInputStream entrada = new FileInputStream(archivo);
			 XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
			Sheet hoja = libro.getSheet(HOJA_CONSULTAS);
			if (hoja == null) {
				return consultas;
			}

			DataFormatter formatter = new DataFormatter();
			for (int i = 1; i <= hoja.getLastRowNum(); i++) {
				Row fila = hoja.getRow(i);
				Consulta consulta = leerConsultaDesdeFila(fila);
				if (consulta != null) {
					consultas.add(consulta);
				}
			}
		} catch (IOException e) {
			return consultas;
		}

		return consultas;
	}

	public boolean actualizarConsulta(Consulta consultaActualizada) throws IOException {
		List<Consulta> consultas = obtenerTodasLasConsultas();
		boolean encontrado = false;

		for (int i = 0; i < consultas.size(); i++) {
			if (consultas.get(i).getId() == consultaActualizada.getId()) {
				consultas.set(i, consultaActualizada);
				encontrado = true;
				break;
			}
		}

		if (!encontrado) {
			return false;
		}

		reescribirArchivo(consultas);
		return true;
	}

	public boolean eliminarConsultaPorId(int idBuscado) throws IOException {
		List<Consulta> consultas = obtenerTodasLasConsultas();
		boolean eliminado = consultas.removeIf(consulta -> consulta.getId() == idBuscado);

		if (!eliminado) {
			return false;
		}

		reescribirArchivo(consultas);
		return true;
	}

	private void crearEncabezados(Sheet hoja) {
		Row encabezado = hoja.createRow(0);
		encabezado.createCell(0).setCellValue("ID");
		encabezado.createCell(1).setCellValue("FolioPaciente");
		encabezado.createCell(2).setCellValue("FolioMedico");
		encabezado.createCell(3).setCellValue("Fecha");
	}

	private void escribirConsultaEnHoja(XSSFWorkbook libro, Sheet hoja, Consulta consulta, FileOutputStream salida) throws IOException {
		int siguienteFila = hoja.getRow(0) == null ? 0 : hoja.getLastRowNum() + 1;
		Row fila = hoja.createRow(siguienteFila);
		escribirEnFila(fila, consulta);

		for (int i = 0; i <= 3; i++) {
			hoja.autoSizeColumn(i);
		}

		libro.write(salida);
	}

	private void escribirEnFila(Row fila, Consulta consulta) {
		fila.createCell(0).setCellValue(consulta.getId());
		fila.createCell(1).setCellValue(consulta.getFolio_paciente());
		fila.createCell(2).setCellValue(consulta.getFolio_medico());
		fila.createCell(3).setCellValue(consulta.getFecha());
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

	private Consulta leerConsultaDesdeFila(Row fila) {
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
			String fecha = formatter.formatCellValue(fila.getCell(3)).trim();
			return new Consulta(id, folioPaciente, folioMedico, fecha);
		} catch (NumberFormatException ex) {
			return null;
		}
	}

	private void reescribirArchivo(List<Consulta> consultas) throws IOException {
		File archivo = new File(ARCHIVO_CONSULTAS);

		try (XSSFWorkbook libro = new XSSFWorkbook();
			 FileOutputStream salida = new FileOutputStream(archivo)) {
			Sheet hoja = libro.createSheet(HOJA_CONSULTAS);
			crearEncabezados(hoja);

			int filaIndex = 1;
			for (Consulta consulta : consultas) {
				Row fila = hoja.createRow(filaIndex++);
				escribirEnFila(fila, consulta);
			}

			for (int i = 0; i <= 3; i++) {
				hoja.autoSizeColumn(i);
			}

			libro.write(salida);
		}
	}
}
