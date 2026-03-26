/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.ldan_dev.poo2_java;

/**
 * Universidad de Guanajuato - DICIS
 * Carrera: Licenciatura en Ingeniería de Datos e Inteligencia Artificial
 * * @author Leonardo Daniel Aviña Neri
 * @fecha Mar 5, 2026
 * @uda Programación Orientada A Objetos 2
 * @descripcion: [...]
 */
class Auto {
    String marca;
    int modelo;
    String color;
    boolean acceso;
    float velocidad;
    
    public void meterLLave(String clave){
//         acceso = clave.equals("dani");
    if(clave.equals("dani")){
        acceso = true;
        }else{
            System.out.println("Clave incorrecta");
        }
    }
    
    public void mando(String accion){
        
        if(!acceso){
            System.out.println("No tienes acceso");
            return;
        }
        
        
        switch (accion.toLowerCase()) {
            case "encender":
                enciende();
                break;
                
            case "acelerar":
                if ( 10 < velocidad && velocidad < 100) {
                    acelerar();
                }else{
                    System.out.println("Velocidad invalida");
                }
                break;
                
            case "frenar":
                if (velocidad < 40){
                    frenar();
                }else{
                    System.out.println("Chocaste");
                }
                break;
                
            case "apagar":
                apagar();
                break;
                
            default:
                System.out.println("Accion invalida");
        }
        
    }
    
    private void acelerar(){        
        System.out.println("run run...");
    }
    
    private void frenar(){       
        velocidad--;
        System.out.println("frenando...");
    }
    
    private void apagar(){
        velocidad = 0;
        System.out.println("apagado...");
    }  

    private void enciende(){
        System.out.println("encendido");
    }
    
      
    public void print(){
        System.out.println("Marca: " + marca +", modelo: " + modelo + ", color: " +color);
    }
}
