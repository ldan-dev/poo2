/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.ldan_dev.poo2_java;

import java.util.Random;
import java.util.Scanner;

/**
 * Universidad de Guanajuato - DICIS
 * Carrera: Licenciatura en Ingeniería de Datos e Inteligencia Artificial
 * * @author Leonardo Daniel Aviña Neri
 * @fecha Mar 2, 2026
 * @uda Programación Orientada A Objetos 2
 * @descripcion: [...]
 */
public class SentenciasControl {
    public static void main(String[] args) {
        
        Scanner entrada = new Scanner(System.in);
//        int n, i, aleatorio ;

        System.out.println("selecciona una opción:\n1: acceso\n2: configuracion\n3: ayuda");
        int seleccion = entrada.nextLine().charAt(0);
       
        switch (seleccion) {
            case 1:
                System.out.println("acceso");
                break;
            case 2:
                System.out.println("configuracion");
                break;
            case 3:
                System.out.println("ayuda");
                break;
                
            default:
                System.out.println("invalida!");;
        }
        
//        Random rand = new Random();
//        aleatorio = rand.nextInt(5) + 1;
//
//        System.out.println("aleatorio: " + aleatorio);
//        
//        i = 1;
//        do{
//            System.out.println("i = " + i);
//            i++;
//        }while( i < aleatorio);
        
//        System.out.println("Ingresa el numero de repeticiones");
//        n = entrada.nextInt();
        
//        for (i = 0; i < n; i++) {
//            System.out.println("i = " + i);
//        }
//        
//        System.out.println("---------------\n");
//
//        i=0;
//        while (i < n) {            
//            System.out.println("i = " + i);
//            i++;
//        }
//        
//        System.out.println("---------------\n");
//
//        i = 0;
//        do{
//            System.out.println("i = " + i);
//            i++;
//        } while(i < n);
        
//        comparar strings

//        System.out.println("Ingresa una cadena:");
//        String comparar = entrada.nextLine();
//        
//        if (comparar.equals("universidad"))
//            System.out.println("Son iguales");
//        else
//            System.out.println("NO son iguales");
////        int numUser, numSist, max=10, min=6;
//        
//        // rand() % (b - a + 1) + a;
//        
//        //numSist = (int) (Math.random() * (max - min + 1) + min);
//        numSist = (int) (Math.random() * max);
//
//        System.out.print("Ingresa un numero: ");
//        numUser = entrada.nextInt();
//        
//        if(numSist == numUser){
//            System.out.println("Numeros iguales");
//        }
//        else if(numSist > numUser){
//            System.out.println("numSist es mayor");
//        }else{
//            System.out.println("numUser es mayor");
//        }
//                
//        System.out.println("numSist = " + numSist );
//        System.out.println("numUser = " + numUser);
    }
}
