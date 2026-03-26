

package com.ldan_dev.poo2_java;

/**
 * Universidad de Guanajuato - DICIS
 * Carrera: Licenciatura en Ingeniería de Datos e Inteligencia Artificial
 * * @author Leonardo Daniel Aviña Neri
 * @fecha Mar 12, 2026
 * @uda Programacion Orientada A Objetos 2
 * @descripcion: [...]
 */

import java.util.ArrayList;

class Student {
    private String id;
    private String nombre;
    private String carrera;
    private ArrayList<Double> cals;

    //constructor 1: con todos los parámetros
    public Student(String id, String nombre, String carrera) {
        this.id = id;
        this.nombre = nombre;
        this.carrera = carrera;
        this.cals = new ArrayList<>();
    }

    // constructor 2: Sobrecarga (Carrera por defecto)
    public Student(String id, String nombre) {
        this(id, nombre, "NULL");
    }

//    version 1 (una sola)
    public void addCal(double calificacion) {
        cals.add(calificacion);
    }

    //  misma calificacion N veces
    public void addCal(double calificacion, int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            cals.add(calificacion);
        }
    }

    public double calcularPromedio() {
        if (cals.isEmpty()) return 0.0;
        
        //if (cals.size() == 1) return cals.get(0);
        
        double[] suma = {0}; // el for flecha ocupa un valor final o un array
    
        cals.forEach(c -> suma[0] += c);
        
        
        return suma[0] / cals.size();
    }

    public void print() {
        System.out.println("------------------------------------");
        System.out.println("id: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Carrera: " + carrera);
        System.out.println("Cals: " + cals);
        System.out.printf("Promedio Final: %.2f\n", calcularPromedio());
        System.out.println("------------------------------------");
    }
}