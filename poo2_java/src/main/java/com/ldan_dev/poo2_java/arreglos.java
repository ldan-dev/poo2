/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.ldan_dev.poo2_java;

import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 * Universidad de Guanajuato - DICIS
 * Carrera: Licenciatura en Ingeniería de Datos e Inteligencia Artificial
 * * @author Leonardo Daniel Aviña Neri
 * @fecha Mar 5, 2026
 * @uda Programación Orientada A Objetos 2
 * @descripcion: [...]
 * 
 * Moverse a main:

git checkout main

Actualizar el código:

git pull origin main

Limpiar las referencias muertas:

git fetch --prune
 */
public class arreglos {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
            
//        int ns[] = {5,3,7,9,10};
//        
//        for(int i=0; i< 5; i++){
//            System.out.println("i = " + ns[i]);
//        }

//        String txt = JOptionPane.showInputDialog("Ingresa algo");
//        int longitud = txt.length();
//
//        char[] caracteres = new char[longitud];
//        
//        for (int i = 0; i < longitud; i++) {
//            caracteres[i] = txt.charAt(i);
//            System.out.print( caracteres[i] + " ");
//        }

    Auto jetta = new Auto();

    jetta.color = "blanco";
    jetta.modelo = 2012;
    jetta.marca = "Wolkswagen";
    jetta.velocidad = 50;
    
    jetta.meterLLave("dani");
    jetta.mando("encender");
    jetta.mando("acelerar");
    jetta.mando("frenar");
    jetta.mando("apagar");
    jetta.mando("ñ");

    }
}
