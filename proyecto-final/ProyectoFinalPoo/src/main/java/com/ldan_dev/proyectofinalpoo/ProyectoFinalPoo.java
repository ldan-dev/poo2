/*
 * AVIÑA NERI LEONARDO DANIEL
 * Fecha: 30/05/2026  (dd/mm/aaaa)
 * MAJOR: LIDIA
 * Universidad de Guanajuato - Campus Irapuato-Salamanca
 * Email: ld.avinaneri@ugto.mx
 * UDA: Programación Orientada A Objetos 2
 * DESCRIPTION: Clase principal que inicia la aplicacion y configura la escala grafica (HiDPI).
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
