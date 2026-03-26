/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.ldan_dev.poo2_java;

/**
 * Universidad de Guanajuato - DICIS
 * Carrera: Licenciatura en Ingeniería de Datos e Inteligencia Artificial
 * * @author Leonardo Daniel Aviña Neri
 * @fecha Mar 19, 2026
 * @uda Programación Orientada A Objetos 2
 * @descripcion: [...]
 */
class Empleado {
//    private int edad;
//    private final String nombre;
    private String nombre;
    private float salario;

    public float getSalario() {
        return salario;
    }

    public void setSalario(float salario) {
        this.salario = salario;
    }
    
    public Empleado(float _sal){setSalario(_sal);}
    
    public Empleado(String _nombre){
        this.nombre = _nombre;
    }

    public Empleado(float _sal, String _nombre){
        setSalario(_sal);
        this.nombre = _nombre;
    }
    
    public void print(){
        System.out.println("Salario: " + salario);
        System.out.println("Nombre: " + nombre);
    }
    
//    constructores
//    public Empleado(){}
    
//    public Empleado(int _edad){setEdad(_edad);}
//    public Empleado(float _sal){setSalario(_sal);}
//    
//    public Empleado(String _nombre){setNombre(_nombre);}
//
//    public Empleado(int _edad, String _nombre){
//        setEdad(_edad);
//        setNombre(_nombre);
//    }
//
//    // SETTERS
//    public void setEdad(int _edad){
//        
//        if(_edad > 18 && _edad <50)
//            this.edad = _edad;
//        else
//            System.out.println("EDAD FUERA DE RANGO");
//    }
//    
//    public int setSalario(float _sal){
//        return this.edad;
//    }
//    
////    public void setNombre(String _nombre){
////        this.nombre = _nombre;
////    }
//    
//    // getters
//    public int getEdad(){
//        return this.edad;
//    }
//    
//    
//    public String getNombre(){
//        return this.nombre;
//    }
// 
}
