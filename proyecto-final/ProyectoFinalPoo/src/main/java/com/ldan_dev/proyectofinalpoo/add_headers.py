import os
import re

header_template = """/*
 * AVIÑA NERI LEONARDO DANIEL
 * Fecha: 30/05/2026  (dd/mm/aaaa)
 * MAJOR: LIDIA
 * Universidad de Guanajuato - Campus Irapuato-Salamanca
 * Email: ld.avinaneri@ugto.mx
 * UDA: Programación Orientada A Objetos 2
 * DESCRIPTION: {description}
 */
"""

descriptions = {
    "ProyectoFinalPoo.java": "Clase principal que inicia la aplicacion y configura la escala grafica (HiDPI).",
    "SistemaTransporteUI3.java": "Interfaz principal que aloja el Dashboard, formularios y tablas para administrar todos los modulos.",
    "LoginUi.java": "Ventana de inicio de sesion que valida credenciales y asigna roles de seguridad.",
    "Vehiculo.java": "Clase modelo que representa las propiedades de un vehiculo de transporte.",
    "Operador.java": "Clase modelo que define los atributos de un empleado o chofer.",
    "Viaje.java": "Clase modelo que encapsula la informacion de un despacho de viaje logistico.",
    "Combustible.java": "Clase modelo que estructura los datos de cargas de gasolina y rendimiento.",
    "Mantenimiento.java": "Clase modelo que define una orden de servicio mecanico en taller.",
    "ExcelVehiculoUtil.java": "Clase de servicio que lee y escribe objetos Vehiculo en el documento de Excel.",
    "ExcelOperadorUtil.java": "Servicio de persistencia para operadores y validacion de roles en Excel.",
    "ExcelViajeUtil.java": "Controlador de persistencia de viajes logisticos usando Apache POI.",
    "ExcelCombustibleUtil.java": "Manejador de archivos Excel para insertar y consultar historial de combustible.",
    "ExcelMantenimientoUtil.java": "Logica de lectura/escritura de Excel para las ordenes de servicio mecanico.",
    "Constantes.java": "Contiene valores estaticos de configuracion y rutas del sistema.",
    "UsuarioSistema.java": "Clase abstracta o entidad base para herencia de usuarios del sistema.",
    "Validaciones.java": "Metodos de apoyo y expresiones regulares para sanear entradas de texto.",
    "VentanaViajes.java": "Prototipo de modulo de viajes (version antigua).",
    "ConsultaVehiculosUI.java": "Prototipo de modulo de consulta de vehiculos (version antigua).",
    "SolicitudVehiculoUI.java": "Prototipo de modulo de asignacion (version antigua)."
}

directory = "/home/ldan/Documents/0_uni/4to_sem/poo2/proyecto-final/ProyectoFinalPoo/src/main/java/com/ldan_dev/proyectofinalpoo"

for filename in os.listdir(directory):
    if filename.endswith(".java") and filename in descriptions:
        filepath = os.path.join(directory, filename)
        with open(filepath, 'r', encoding='utf-8') as f:
            content = f.read()
        
        # Remove existing header comment if it starts with /*
        # Note: simplistic regex to match block comment at the very beginning of the file
        content = re.sub(r'^\s*/\*.*?\*/\s*', '', content, flags=re.DOTALL)
        
        # Insert new header
        new_header = header_template.format(description=descriptions[filename])
        new_content = new_header + "\n" + content
        
        with open(filepath, 'w', encoding='utf-8') as f:
            f.write(new_content)
        print(f"Updated {filename}")
