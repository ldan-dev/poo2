/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.ldan_dev.clase23_03;

/**
 * Universidad de Guanajuato - DICIS
 * Carrera: Licenciatura en Ingeniería de Datos e Inteligencia Artificial
 * * @author Leonardo Daniel Aviña Neri
 * @fecha Mar 23, 2026
 * @uda Programación Orientada A Objetos 2
 * @descripcion: [...]
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArchivoService {

    public List<Vehiculo> obtenerTodosLosVehiculos() {
        List<Vehiculo> vehiculos = new ArrayList<>();
        File archivo = new File(Constantes.ARCHIVO_VEHICULOS_CSV);

        if (!archivo.exists()) {
            return vehiculos;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            boolean primeraLinea = true;
            int indiceSecuencial = 1;

            while ((linea = reader.readLine()) != null) {
                if (primeraLinea) {
                    primeraLinea = false;
                    continue;
                }

                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] partes = linea.split(",", -1);
                Vehiculo vehiculo = leerVehiculoDesdePartes(partes, indiceSecuencial);
                if (vehiculo != null) {
                    vehiculos.add(vehiculo);
                }
                indiceSecuencial++;
            }
        } catch (IOException e) {
            return vehiculos;
        }

        return vehiculos;
    }

    public List<String> obtenerVehiculosRegistrados() {
        List<String> vehiculos = new ArrayList<>();
        for (Vehiculo vehiculo : obtenerTodosLosVehiculos()) {
            vehiculos.add("ID " + vehiculo.getId() + " - " + vehiculo.getMarca() + " " + vehiculo.getModelo());
        }

        Collections.sort(vehiculos, String.CASE_INSENSITIVE_ORDER);
        return vehiculos;
    }

    public int obtenerSiguienteIdVehiculo() {
        int maximo = 0;
        for (Vehiculo vehiculo : obtenerTodosLosVehiculos()) {
            maximo = Math.max(maximo, vehiculo.getId());
        }
        return maximo + 1;
    }

    public void guardarVehiculo(Vehiculo vehiculo) throws IOException {
        if (vehiculo.getId() <= 0) {
            vehiculo.setId(obtenerSiguienteIdVehiculo());
        }

        File archivo = new File(Constantes.ARCHIVO_VEHICULOS_CSV);
        boolean existe = archivo.exists();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo, true))) {
            if (!existe) {
                writer.write("Identificador,Marca,Modelo,Version,Operador,Kilometraje,RendimientoKm,Combustible");
                writer.newLine();
            }

            writer.write(vehiculo.toLine());
            writer.newLine();
        }
    }

    public Vehiculo buscarVehiculoPorId(int idBuscado) {
        for (Vehiculo vehiculo : obtenerTodosLosVehiculos()) {
            if (vehiculo.getId() == idBuscado) {
                return vehiculo;
            }
        }
        return null;
    }

    public boolean actualizarVehiculo(Vehiculo vehiculoActualizado) throws IOException {
        List<Vehiculo> vehiculos = obtenerTodosLosVehiculos();
        boolean encontrado = false;

        for (int i = 0; i < vehiculos.size(); i++) {
            if (vehiculos.get(i).getId() == vehiculoActualizado.getId()) {
                vehiculos.set(i, vehiculoActualizado);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            return false;
        }

        escribirTodosLosVehiculos(vehiculos);
        return true;
    }

    public boolean eliminarVehiculoPorId(int idBuscado) throws IOException {
        List<Vehiculo> vehiculos = obtenerTodosLosVehiculos();
        boolean eliminado = vehiculos.removeIf(vehiculo -> vehiculo.getId() == idBuscado);

        if (!eliminado) {
            return false;
        }

        escribirTodosLosVehiculos(vehiculos);
        return true;
    }

    private Vehiculo leerVehiculoDesdePartes(String[] partes, int indiceSecuencial) {
        if (partes == null || partes.length < 8) {
            return null;
        }

        int id = parseEnteroSeguro(partes[0], indiceSecuencial);
        String marca = partes[1].trim();
        String modelo = partes[2].trim();
        String version = partes[3].trim();
        String operador = partes[4].trim();
        double kilometraje = parseDoubleSeguro(partes[5]);
        double rendimiento = parseDoubleSeguro(partes[6]);
        String combustible = partes[7].trim();

        return new Vehiculo(id, marca, modelo, version, kilometraje, rendimiento, operador, combustible);
    }

    private void escribirTodosLosVehiculos(List<Vehiculo> vehiculos) throws IOException {
        File archivo = new File(Constantes.ARCHIVO_VEHICULOS_CSV);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo, false))) {
            writer.write("Identificador,Marca,Modelo,Version,Operador,Kilometraje,RendimientoKm,Combustible");
            writer.newLine();

            for (Vehiculo vehiculo : vehiculos) {
                writer.write(vehiculo.toLine());
                writer.newLine();
            }
        }
    }

    private int parseEnteroSeguro(String valor, int valorPorDefecto) {
        try {
            String limpio = valor == null ? "" : valor.trim();
            if (limpio.isEmpty()) {
                return valorPorDefecto;
            }
            return Integer.parseInt(limpio);
        } catch (NumberFormatException e) {
            return valorPorDefecto;
        }
    }

    private double parseDoubleSeguro(String valor) {
        try {
            String limpio = valor == null ? "" : valor.trim();
            if (limpio.isEmpty()) {
                return 0.0;
            }
            return Double.parseDouble(limpio);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}