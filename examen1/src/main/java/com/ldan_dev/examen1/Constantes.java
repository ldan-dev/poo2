package com.ldan_dev.examen_1;

import java.io.File;

public final class Constantes {
    public static final String RUTA_BASE_PROYECTO = System.getProperty("user.dir", ".");
    
    public static final String ARCHIVO_PACIENTE = RUTA_BASE_PROYECTO + File.separator + "paciente.xlsx";
    public static final String ARCHIVO_CONSULTA = RUTA_BASE_PROYECTO + File.separator + "consulta.xlsx";
    public static final String ARCHIVO_URGENCIA = RUTA_BASE_PROYECTO + File.separator + "urg.xlsx";

    public static final String HOJA_PACIENTE = "paciente";
    public static final String HOJA_CONSULTA= "consulta";
    public static final String HOJA_URGENCIA = "urgencia";
    
    
    public static final String ARCHIVO_VEHICULOS_CSV = RUTA_BASE_PROYECTO + File.separator + "vehiculos_simple.csv";
    public static final String ARCHIVO_VEHICULOS_EXCEL = RUTA_BASE_PROYECTO + File.separator + "vehiculos.xlsx";
    public static final String ARCHIVO_OPERADORES_EXCEL = RUTA_BASE_PROYECTO + File.separator + "operadores.xlsx";
    public static final String ARCHIVO_VIAJES_EXCEL = RUTA_BASE_PROYECTO + File.separator + "viajes.xlsx";
    public static final String ARCHIVO_COMBUSTIBLE_EXCEL = RUTA_BASE_PROYECTO + File.separator + "combustible.xlsx";
    public static final String ARCHIVO_MANTENIMIENTO_EXCEL = RUTA_BASE_PROYECTO + File.separator + "mantenimiento.xlsx";
    public static final String ARCHIVO_USUARIOS_EXCEL = RUTA_BASE_PROYECTO + File.separator + "usuarios.xlsx";
    public static final String ARCHIVO_REPORTES_EXCEL = RUTA_BASE_PROYECTO + File.separator + "reportes.xlsx";
    public static final String HOJA_VEHICULOS = "Registros";
    public static final String HOJA_OPERADORES = "Operadores";
    public static final String HOJA_VIAJES = "Viajes";
    public static final String HOJA_COMBUSTIBLE = "Combustible";
    public static final String HOJA_MANTENIMIENTO = "Mantenimiento";
    public static final String HOJA_USUARIOS = "Usuarios";
    public static final String HOJA_REPORTES = "Reportes";
    public static final String CARPETA_FOTOS_OPERADORES = RUTA_BASE_PROYECTO + File.separator + "operadores";
    
    public static final String TITULO_VENTANA = "Registro de Pacientes";
    public static final String MENSAJE_EXITO = "Registro guardado correctamente.";
    public static final String MENSAJE_ERROR = "Ocurrió un error al procesar la información.";
    public static final String MENSAJE_OPERADOR_EXITO = "Operador guardado correctamente.";
    public static final String MENSAJE_OPERADOR_ERROR = "Ocurrió un error al guardar el operador.";
    public static final String MENSAJE_VIAJE_EXITO = "Viaje guardado correctamente.";
    public static final String MENSAJE_VIAJE_ERROR = "Ocurrió un error al guardar el viaje.";
    public static final String MENSAJE_COMBUSTIBLE_EXITO = "Registro de combustible guardado correctamente.";
    public static final String MENSAJE_COMBUSTIBLE_ERROR = "Ocurrió un error al guardar el combustible.";
    public static final String MENSAJE_MANTENIMIENTO_EXITO = "Mantenimiento guardado correctamente.";
    public static final String MENSAJE_MANTENIMIENTO_ERROR = "Ocurrió un error al guardar el mantenimiento.";
    public static final String MENSAJE_USUARIO_EXITO = "Usuario guardado correctamente.";
    public static final String MENSAJE_USUARIO_ERROR = "Ocurrió un error al guardar el usuario.";
    public static final String MENSAJE_REPORTE_EXITO = "Reporte guardado correctamente.";
    public static final String MENSAJE_REPORTE_ERROR = "Ocurrió un error al guardar el reporte.";
    public static final String MENSAJE_REPORTE_ACTUALIZADO = "Reporte actualizado correctamente.";
    public static final String MENSAJE_REPORTE_ELIMINADO = "Reporte eliminado correctamente.";
    public static final String MENSAJE_REPORTE_NO_ENCONTRADO = "No se encontró el reporte.";
    public static final String COMBUSTIBLE_GASOLINA = "Gasolina";
    public static final String COMBUSTIBLE_DIESEL = "Diésel";
    public static final String COMBUSTIBLE_HIBRIDO = "Híbrido";
    public static final double IVA = 0.16;
    public static final int ANCHO_VENTANA = 700;
    public static final int ALTO_VENTANA = 500;

    private Constantes() {
    }
}
