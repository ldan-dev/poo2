/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.ldan_dev.poo2_java;

import java.util.Scanner;
import javax.swing.JOptionPane;

/**
 *
 * Universidad de Guanajuato - DICIS
 * Carrera: Licenciatura en Ingeniería de Datos e Inteligencia Artificial
 * * @author Leonardo Daniel Aviña Neri
 * @fecha Feb 26, 2026
 * @uda Programación Orientada A Objetos 2
 * @descripcion: Valores primitivos
 * 
 */
public class Poo2_java {

    public static void main(String[] args) {
        
//        // datos primitivos
//        
//        byte dato1;
//        dato1 = 126;
//        // dato1 = 226; // error
//        
//        short dato2;
//        dato2 = 3200;
//        
//        int dato3;
//        dato3=3200;
//        
//        long dato4;
//        dato4=3200;
//        
//        
//        float dato5;
//        dato5= 3200.3f;
////        dato5= (float) 3200.3;
//
//        double dato6;
//        dato6=1200.5;
//        
//        char dato7;
//        dato7 = 'v';
//        
//        boolean dato8;
//        dato8 = true;
//
//        System.out.println("dato1 = " + dato1);
//        System.out.println("dato2 = " + dato2);
//        System.out.println("dato3 = " + dato3);
//        System.out.println("dato4 = " + dato4);
//        System.out.println("dato5 = " + dato5);
//        System.out.println("dato6 = " + dato6);
//        System.out.println("dato7 = " + dato7);
//        System.out.println("dato8 = " + dato8);
//
//        
//        // datos wrapped (No primitivos)
//          
//        Byte dato11;
//        // dato11.byteValue()
//        //dato1 = 226; // error
//        
//        Short dato21;
//        dato2 = 3200;
//        
//        Integer dato31;
//        dato31=3200;
//        
//        Long dato41;
//        dato4=3200;
//        
//        
//        Float dato51;
//        dato5= dato31.floatValue(); // conversion
//
//        Double dato61;
//        dato6=1200.5;
//        
//        Character dato71;
//        dato7 = 'v';
//        
//        boolean dato81;
//        dato8 = true;
//        
//        String dato9 = "hola";
//
//        System.out.println("dato1 = " + dato11);
//        System.out.println("dato2 = " + dato21);
//        System.out.println("dato3 = " + dato31);
//        System.out.println("dato4 = " + dato41);
//        System.out.println("dato5 = " + dato51);
//        System.out.println("dato6 = " + dato61);
//        System.out.println("dato7 = " + dato71);
//        System.out.println("dato8 = " + dato81);
//        System.out.println("dato9 = " + dato9);



        // Constantes
//        
//        final float pi = 3.141516f;
//        
//        float res = pi*2;
//        
//        System.out.println("res = " + res);
        
//        Scanner teclado = new Scanner(System.in);
//        
//        int entero;
//        float flotante;
//        String nombre;
//        
//        System.out.print("Ingresa un numero entero: ");
//        entero = teclado.nextInt();
//        System.out.println("Ingresaste un " + entero);
//    
//        //////////////////////////////
//        
//        System.out.print("Ingresa un float: ");
//        flotante = teclado.nextFloat();
//        System.out.println("Ingresaste " + flotante);
//        
//        teclado.nextLine(); // limpiar el salto de linea
//        
//        System.out.println("Ingresa tu nombre: ");
//        nombre = teclado.nextLine();
//        System.out.println("hola " + nombre);
        
        ///////////
//        
//        String cadena2;
//        
//        cadena2 = JOptionPane.showInputDialog("ingresa una cadena ");
//        JOptionPane.showMessageDialog(null, "tu cadena es "+cadena2);
//        
//        int entero =  Integer.parseInt(JOptionPane.showInputDialog("ingresa un entero "));
//        JOptionPane.showMessageDialog(null, "tu entero es "+ entero);
//
//        
//        float flotante =  Float.parseFloat(JOptionPane.showInputDialog("ingresa un flotante "));
//        JOptionPane.showMessageDialog(null, "tu flotante es "+ flotante);
//                  
//        double doble =  Double.parseDouble(JOptionPane.showInputDialog("ingresa un doble "));
//        JOptionPane.showMessageDialog(null, "tu flotante es "+ doble);
//        
//        char car = JOptionPane.showInputDialog("ingresa un caracter ").charAt(0);
//        JOptionPane.showMessageDialog(null, "tu char es "+ car);
//        
        
        
        ////////////
        Scanner teclado = new Scanner(System.in);

        float n1, n2, suma, resta, mult, div, resi;
        System.out.println("Ingresa 2 numeros");
        
        n1 = teclado.nextFloat();
        n2 = teclado.nextFloat();
        
        suma = n1 + n2;
        resta = n1 - n2;
        mult = n1 * n2;
        div = n1 / n2;
        resi = n1 % n2;

        System.out.println("suma: " + suma);
        System.out.println("resta: " + resta);
        System.out.println("mult: " + mult);
        System.out.println("resi: " + resi);
    }
}
