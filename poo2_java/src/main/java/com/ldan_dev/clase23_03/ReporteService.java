package com.ldan_dev.clase23_03;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReporteService {

    public ResumenReporte obtenerResumen() {
        ResumenReporte resumen = new ResumenReporte();
        resumen.totalVehiculos = contarVehiculos();
        resumen.totalOperadores = contarOperadores();
        resumen.totalViajes = contarViajes();
        resumen.totalCombustible = contarCombustible();
        resumen.totalMantenimientos = contarMantenimientos();
        resumen.ingresoViajes = sumarIngresosViajes();
        resumen.gastoCombustible = sumarGastosCombustible();
        resumen.gastoMantenimiento = sumarGastosMantenimiento();
        resumen.balanceOperativo = resumen.ingresoViajes - (resumen.gastoCombustible + resumen.gastoMantenimiento);
        resumen.operadoresConFoto = contarOperadoresConFoto();
        return resumen;
    }

    public String generarDetalleTexto() {
        StringBuilder builder = new StringBuilder();
        ResumenReporte resumen = obtenerResumen();

        builder.append("RESUMEN GENERAL\n");
        builder.append("Vehiculos: ").append(resumen.totalVehiculos).append('\n');
        builder.append("Operadores: ").append(resumen.totalOperadores).append(" (con foto: ").append(resumen.operadoresConFoto).append(")\n");
        builder.append("Viajes: ").append(resumen.totalViajes).append('\n');
        builder.append("Combustible: ").append(resumen.totalCombustible).append('\n');
        builder.append("Mantenimientos: ").append(resumen.totalMantenimientos).append('\n');
        builder.append("Ingresos por viajes: $").append(formato(resumen.ingresoViajes)).append('\n');
        builder.append("Gasto en combustible: $").append(formato(resumen.gastoCombustible)).append('\n');
        builder.append("Gasto en mantenimiento: $").append(formato(resumen.gastoMantenimiento)).append('\n');
        builder.append("Balance operativo: $").append(formato(resumen.balanceOperativo)).append('\n');
        builder.append('\n');

        builder.append("ULTIMOS VIAJES\n");
        for (String linea : ultimosViajes(5)) {
            builder.append(linea).append('\n');
        }
        builder.append('\n');

        builder.append("ULTIMOS REGISTROS DE COMBUSTIBLE\n");
        for (String linea : ultimosCombustible(5)) {
            builder.append(linea).append('\n');
        }
        builder.append('\n');

        builder.append("ULTIMOS MANTENIMIENTOS\n");
        for (String linea : ultimosMantenimiento(5)) {
            builder.append(linea).append('\n');
        }

        return builder.toString();
    }

    public void exportarReporte(String contenido) throws IOException {
        File archivo = new File(Constantes.ARCHIVO_REPORTE_TXT);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {
            writer.write(contenido);
        }
    }

    private int contarVehiculos() {
        return new ArchivoService().obtenerVehiculosRegistrados().size();
    }

    private int contarOperadores() {
        return new OperadorService().obtenerOperadoresRegistrados().size();
    }

    private int contarOperadoresConFoto() {
        return leerFilasExcel(Constantes.ARCHIVO_OPERADORES_EXCEL, Constantes.HOJA_OPERADORES, fila -> {
            String rutaFoto = valorCelda(fila, 6);
            return !rutaFoto.isEmpty();
        });
    }

    private int contarViajes() {
        return leerFilasExcel(Constantes.ARCHIVO_VIAJES_EXCEL, Constantes.HOJA_VIAJES, fila -> true);
    }

    private int contarCombustible() {
        return leerFilasExcel(Constantes.ARCHIVO_COMBUSTIBLE_EXCEL, Constantes.HOJA_COMBUSTIBLE, fila -> true);
    }

    private int contarMantenimientos() {
        return leerFilasExcel(Constantes.ARCHIVO_MANTENIMIENTO_EXCEL, Constantes.HOJA_MANTENIMIENTO, fila -> true);
    }

    private double sumarIngresosViajes() {
        return sumarExcel(Constantes.ARCHIVO_VIAJES_EXCEL, Constantes.HOJA_VIAJES, fila -> {
            double distancia = parseDoubleSeguro(valorCelda(fila, 6));
            double tarifa = parseDoubleSeguro(valorCelda(fila, 7));
            return distancia * tarifa;
        });
    }

    private double sumarGastosCombustible() {
        return sumarExcel(Constantes.ARCHIVO_COMBUSTIBLE_EXCEL, Constantes.HOJA_COMBUSTIBLE, fila -> {
            double litros = parseDoubleSeguro(valorCelda(fila, 5));
            double precio = parseDoubleSeguro(valorCelda(fila, 6));
            return litros * precio;
        });
    }

    private double sumarGastosMantenimiento() {
        return sumarExcel(Constantes.ARCHIVO_MANTENIMIENTO_EXCEL, Constantes.HOJA_MANTENIMIENTO, fila -> parseDoubleSeguro(valorCelda(fila, 6)));
    }

    private List<String> ultimosViajes(int limite) {
        return ultimosRegistrosExcel(Constantes.ARCHIVO_VIAJES_EXCEL, Constantes.HOJA_VIAJES, limite, fila -> {
            String fecha = valorCelda(fila, 1);
            String origen = valorCelda(fila, 2);
            String destino = valorCelda(fila, 3);
            String operador = valorCelda(fila, 4);
            String vehiculo = valorCelda(fila, 5);
            double total = parseDoubleSeguro(valorCelda(fila, 8));
            return "#" + valorCelda(fila, 0) + " | " + fecha + " | " + origen + " -> " + destino + " | " + operador + " | " + vehiculo + " | Total: $" + formato(total);
        });
    }

    private List<String> ultimosCombustible(int limite) {
        return ultimosRegistrosExcel(Constantes.ARCHIVO_COMBUSTIBLE_EXCEL, Constantes.HOJA_COMBUSTIBLE, limite, fila -> {
            String fecha = valorCelda(fila, 1);
            String vehiculo = valorCelda(fila, 2);
            String operador = valorCelda(fila, 3);
            String tipo = valorCelda(fila, 4);
            double litros = parseDoubleSeguro(valorCelda(fila, 5));
            double total = parseDoubleSeguro(valorCelda(fila, 7));
            return "#" + valorCelda(fila, 0) + " | " + fecha + " | " + vehiculo + " | " + operador + " | " + tipo + " | " + formato(litros) + " L | $" + formato(total);
        });
    }

    private List<String> ultimosMantenimiento(int limite) {
        return ultimosRegistrosExcel(Constantes.ARCHIVO_MANTENIMIENTO_EXCEL, Constantes.HOJA_MANTENIMIENTO, limite, fila -> {
            String fecha = valorCelda(fila, 1);
            String vehiculo = valorCelda(fila, 2);
            String operador = valorCelda(fila, 3);
            String tipo = valorCelda(fila, 4);
            double costo = parseDoubleSeguro(valorCelda(fila, 6));
            return "#" + valorCelda(fila, 0) + " | " + fecha + " | " + vehiculo + " | " + operador + " | " + tipo + " | $" + formato(costo);
        });
    }

    private List<String> ultimosRegistrosExcel(String archivoPath, String hojaNombre, int limite, FilaFormateador formateador) {
        List<String> registros = new ArrayList<>();
        File archivo = new File(archivoPath);
        if (!archivo.exists()) {
            return registros;
        }

        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(hojaNombre);
            if (hoja == null) {
                return registros;
            }

            int inicio = Math.max(1, hoja.getLastRowNum() - limite + 1);
            for (int i = hoja.getLastRowNum(); i >= inicio; i--) {
                Row fila = hoja.getRow(i);
                if (fila == null) {
                    continue;
                }
                registros.add(formateador.formatear(fila));
            }
        } catch (IOException e) {
            return registros;
        }

        return registros;
    }

    private int leerFilasExcel(String archivoPath, String hojaNombre, FilaPredicate predicate) {
        File archivo = new File(archivoPath);
        if (!archivo.exists()) {
            return 0;
        }

        int total = 0;
        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(hojaNombre);
            if (hoja == null) {
                return 0;
            }

            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                if (fila != null && predicate.aceptar(fila)) {
                    total++;
                }
            }
        } catch (IOException e) {
            return 0;
        }

        return total;
    }

    private double sumarExcel(String archivoPath, String hojaNombre, FilaAcumulador acumulador) {
        File archivo = new File(archivoPath);
        if (!archivo.exists()) {
            return 0.0;
        }

        double total = 0.0;
        try (FileInputStream entrada = new FileInputStream(archivo);
             XSSFWorkbook libro = new XSSFWorkbook(entrada)) {
            Sheet hoja = libro.getSheet(hojaNombre);
            if (hoja == null) {
                return 0.0;
            }

            for (int i = 1; i <= hoja.getLastRowNum(); i++) {
                Row fila = hoja.getRow(i);
                if (fila != null) {
                    total += acumulador.calcular(fila);
                }
            }
        } catch (IOException e) {
            return 0.0;
        }

        return total;
    }

    private String valorCelda(Row fila, int indice) {
        DataFormatter formatter = new DataFormatter();
        if (fila.getCell(indice) == null) {
            return "";
        }
        return formatter.formatCellValue(fila.getCell(indice)).trim();
    }

    private double parseDoubleSeguro(String valor) {
        try {
            if (valor == null || valor.trim().isEmpty()) {
                return 0.0;
            }
            return Double.parseDouble(valor.trim());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private String formato(double valor) {
        return String.format("%.2f", valor);
    }

    @FunctionalInterface
    private interface FilaPredicate {
        boolean aceptar(Row fila);
    }

    @FunctionalInterface
    private interface FilaAcumulador {
        double calcular(Row fila);
    }

    @FunctionalInterface
    private interface FilaFormateador {
        String formatear(Row fila);
    }

    public static class ResumenReporte {
        int totalVehiculos;
        int totalOperadores;
        int totalViajes;
        int totalCombustible;
        int totalMantenimientos;
        int operadoresConFoto;
        double ingresoViajes;
        double gastoCombustible;
        double gastoMantenimiento;
        double balanceOperativo;
    }
}