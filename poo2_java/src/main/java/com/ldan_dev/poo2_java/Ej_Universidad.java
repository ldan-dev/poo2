package com.ldan_dev.poo2_java;

/**
 * Universidad de Guanajuato - DICIS
 * Carrera: Licenciatura en Ingeniería de Datos e Inteligencia Artificial
 * * @author Leonardo Daniel Aviña Neri
 * @fecha Mar 19, 2026
 * @uda Programación Orientada A Objetos 2
 * @descripcion: 
 * Una universidad quiere desarrollar un pequeño programa en Java para llevar el registro básico de algunos estudiantes y 
 * poder calcular su promedio de calificaciones. 
Para esto, se debe crear una clase llamada Estudiante donde se almacene la información principal de cada alumno, como su ID, su nombre,
* la carrera que estudia 
y varias calificaciones que irá obteniendo a lo largo del curso. 
Estos datos deben declararse como atributos privados, para que solo puedan ser modificados a través de los métodos de la clase.
 
La clase debe tener un constructor que permita crear un estudiante indicando su ID, nombre y carrera. 
Además, se debe incluir una sobrecarga de constructores, de manera que también sea posible crear un estudiante proporcionando
* únicamente el ID y el nombre; en ese caso, 
la carrera deberá asignarse automáticamente como “No asignada”.
 
El programa también debe permitir agregar calificaciones a cada estudiante mediante un método llamado addCal.
* Este método debe tener sobrecarga,
 es decir, una versión que permita agregar una sola calificación
  y otra que permita agregar la misma calificación varias veces, indicando cuántas evaluaciones se quieren registrar.
 
También se debe crear un método llamado calcularPromedio, que se encargue de calcular el promedio de todas las calificaciones registradas. 
Este método debe regresar el resultado, por lo que debe ser un método con retorno.
 Además, la clase debe incluir un método que permita mostrar en pantalla la información del estudiante, incluyendo su ID, nombre, 
 * carrera, las calificaciones que tiene registradas y su promedio final.
 
Finalmente, se debe crear una clase pública con el método main, desde donde se deberán crear al menos dos estudiantes,
 agregar varias calificaciones utilizando los métodos creados
  y mostrar en pantalla la información completa de cada uno junto con su promedio.
 */

public class Ej_Universidad {
    public static void main(String[] args) {
        // crear Student 1 con carrera
        Student est1 = new Student("2026-001", "Dani Neri", "Ingeniería de Datos e IA");
        
        // agregar calificaciones una por una
        est1.addCal(9.5);
        est1.addCal(10.0);
        est1.addCal(9.8);
        
        //  sobrecarga de constructor
        Student est2 = new Student("2026-002", "Juan Lucas");
        
        est2.addCal(9.0, 3);
        est2.addCal(7.5);

        System.out.println("REGISTRO");
        est1.print();
        est2.print();
    }
}