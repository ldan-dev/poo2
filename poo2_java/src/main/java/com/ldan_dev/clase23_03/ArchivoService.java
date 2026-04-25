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
import java.io.FileWriter;
import java.io.IOException;
 
public class ArchivoService {
 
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