/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.ldan_dev.poo2_java;

/**
 * Universidad de Guanajuato - DICIS
 * Carrera: Licenciatura en Ingeniería de Datos e Inteligencia Artificial
 * * @author Leonardo Daniel Aviña Neri
 * @fecha Mar 12, 2026
 * @uda Programación Orientada A Objetos 2
 * @descripcion: [...]
 */
class Calculadora {
    
    public int sum(int a, int b){
        return a + b;
    }

    
    public int resta(int a, int b){
        
        if(a > b)
            return a - b;
        else
            return b - a;

    }
    
    
    public int mult(int a, int b){
        return a * b;
    }
    
    
    public int div(int a, int b) {
    //public int div(int a, int b) throws Exception{

        try {
            return a / b;
        } catch (Exception e) {
            //System.out.println("ERROR, DIVISION ENTRE 0");
            
            // throw new Exception("Error, Division entre 0");
        }
            
        return b/a; 
    }
}
