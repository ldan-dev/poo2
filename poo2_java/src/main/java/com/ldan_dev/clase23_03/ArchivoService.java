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
 
import java.io.BufferedWriter;
import java.io.File;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
 
public class ArchivoService {

    public List<String> obtenerVehiculosRegistrados() {
        List<String> vehiculos = new ArrayList<>();
        File archivo = new File(Constantes.ARCHIVO_VEHICULOS_CSV);

        if (!archivo.exists()) {
            return vehiculos;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            boolean primeraLinea = true;

            while ((linea = reader.readLine()) != null) {
                if (primeraLinea) {
                    primeraLinea = false;
                    continue;
                }

                if (linea.trim().isEmpty()) {
                    continue;
                }

                String[] partes = linea.split(",", -1);
                if (partes.length < 3) {
                    continue;
                }

                String identificador = partes[0].trim();
                String marca = partes[1].trim();
                String modelo = partes[2].trim();
                String resumen = (identificador.isEmpty() ? "" : "ID " + identificador + " - ") + marca + " " + modelo;
                vehiculos.add(resumen.trim());
            }
        } catch (IOException e) {
            return vehiculos;
        }

        Collections.sort(vehiculos, String.CASE_INSENSITIVE_ORDER);
        return vehiculos;
    }
 
    public void guardarVehiculo(Vehiculo vehiculo) throws IOException {
 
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
}