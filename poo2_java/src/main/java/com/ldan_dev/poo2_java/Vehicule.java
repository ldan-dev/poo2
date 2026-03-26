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
class Vehicule {

    String marca;
    String modelo;
    int km;
    
    public Vehicule(int km){
        this.km = km;
    }
    
    public Vehicule(String marca, String modelo){
        this.marca = marca;
        this.modelo = modelo;
        this.km = 0;
    }

    public Vehicule(String marca, String modelo, int km){
        this.marca = marca;
        this.modelo = modelo;
        this.km = km;
    }

    
    public void print(){
        System.out.println("marca: " + marca);
        System.out.println("modelo: " + modelo);
        System.out.println("km: " + km);

    }
}
