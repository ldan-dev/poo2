/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.ldan_dev.proyectofinalpoo;

/**
 *
 * @author Leonardo Daniel Aviña Neri
 */
public class ProyectoFinalPoo {

    public static void main(String[] args) {
        // Escalar la interfaz de usuario para sistemas Linux/Fedora con HiDPI (150% de zoom)
        // Esto aumenta el tamaño de TODA la interfaz de Swing cuidando las proporciones originales.
        System.setProperty("sun.java2d.uiScale", "2.5");
        
        // Llamar a la ventana de login para arrancar la aplicacion
        LoginUi.main(args);
    }
}
