/*
LEONARDO alumEL AVIÑA NERI
Date: 05/02/2026 (DD/MM/YYYY)
MAJOR: LIDIA
Universidad de Guanajuato - Campus Irapuato-Salamanca
E-mail: ld.avinaneri@ugto.mx
UDA: ALGORITMOS Y ESTRUCTURAS DE DATOS II
DESCRIPTION: 
*/

#include <iostream>
#include <string>

using std::string;

class Alumno{

private:
    string nombre;
    int edad;

public:
    void setDatos(string n, int e){
        nombre = n;
        edad = e;
    }

    void mostrarDatos(){
        std::cout << "nombre: " << nombre << "\n";
        std::cout << "edad: " << edad << "\n";
    }

};

int main() {
    
    Alumno alum;
    string nombre;
    int edad;

    std::cout << "Ingresa tu nombre: ";
    std::getline(std::cin >> std::ws, nombre);

    std::cout << "Ingresa tu edad: ";
    std::cin >> edad;

    alum.setDatos(nombre, edad);
    alum.mostrarDatos();

    return 0;
}