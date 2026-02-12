/*
LEONARDO DANIEL AVIÑA NERI
Date: 12/02/2026 (DD/MM/YYYY)
MAJOR: LIDIA
Universidad de Guanajuato - Campus Irapuato-Salamanca
E-mail: ld.avinaneri@ugto.mx
UDA: ALGORITMOS Y ESTRUCTURAS DE DATOS II
DESCRIPTION: 

Clase 3: base de datos de alumnos
-Agregar alumno
-Modificar elementos de cada alumno
-Eliminar alumno
-Consultar alumno por id
-Mostrar listado de alumnos
-Salir del programa
*/

#include <iostream>
#include <fstream>
#include <sstream>
#include <vector>
#include <cstdlib>
#include <string>

#define N_MATERIAS 7

using namespace std;
 
class Alumno {

private:
    int id;
    string nombre;
    int algebra;
    int calculo;
    int fisica;
    int quimica;
    int programacion;
    int estadistica;
    int electronicaDigital;
 
public:

    Alumno(): id(0), algebra(0), calculo(0), fisica(0), quimica(0),
          programacion(0), estadistica(0), electronicaDigital(0) {}
 
    void setDatos(int _id, const string& _nombre,
                  int alg, int calc, int fis, int quim,
                  int prog, int estad, int elec) {

        id = _id;
        nombre = _nombre;
        algebra = alg;
        calculo = calc;
        fisica = fis;
        quimica = quim;
        programacion = prog;
        estadistica = estad;
        electronicaDigital = elec;
    }
 
    int getId() const {

        return id;

    }
 
    void mostrarDatos() const {

        cout << "ID: " << id << "\n";
        cout << "Nombre: " << nombre << "\n";
        cout << "Algebra: " << algebra << "\n";
        cout << "Calculo: " << calculo << "\n";
        cout << "Fisica: " << fisica << "\n";
        cout << "Quimica: " << quimica << "\n";
        cout << "Programacion: " << programacion << "\n";
        cout << "Estadistica: " << estadistica << "\n";
        cout << "Electronica Digital: " << electronicaDigital << "\n";
    }
 
    string toCSV() const {

        stringstream ss;

        ss << id << ","
            << nombre << ","
            << algebra << ","
            << calculo << ","
            << fisica << ","
            << quimica << ","
            << programacion << ","
            << estadistica << ","
            << electronicaDigital;

        return ss.str();

    }
 
    static Alumno fromCSVLine(const string& line) {

        Alumno a;

        stringstream ss(line);

        string campo;
 
        getline(ss, campo, ',');
        a.id = atoi(campo.c_str());
 
        getline(ss, a.nombre, ',');
        getline(ss, campo, ',');

        a.algebra = atoi(campo.c_str());
        getline(ss, campo, ',');

        a.calculo = atoi(campo.c_str());
        getline(ss, campo, ',');

        a.fisica = atoi(campo.c_str());
        getline(ss, campo, ',');

        a.quimica = atoi(campo.c_str());
        getline(ss, campo, ',');

        a.programacion = atoi(campo.c_str());
        getline(ss, campo, ',');

        a.estadistica = atoi(campo.c_str());
        getline(ss, campo, ',');

        a.electronicaDigital = atoi(campo.c_str());
 
        return a;
    }

    const string& getNombre() const { return nombre; }
    int getAlgebra() const { return algebra; }
    int getCalculo() const { return calculo; }
    int getFisica() const { return fisica; }
    int getQuimica() const { return quimica; }
    int getProgramacion() const { return programacion; }
    int getEstadistica() const { return estadistica; }
    int getElectronicaDigital() const { return electronicaDigital; }
};
 


void cargarDesdeCSV(vector<Alumno>& alumnos, const string& nombreArchivo) {

    ifstream file(nombreArchivo.c_str());

    if (!file.is_open()) {

        cout << "No se pudo abrir el archivo para lectura: " << nombreArchivo << "\n";
        cout << "Se iniciara con la lista de alumnos vacia.\n";
        return;
    }
 
    alumnos.clear();

    string line;
 
    getline(file, line);
 
    while (getline(file, line)) {

        if (line.empty()) continue;

        Alumno a = Alumno::fromCSVLine(line);

        alumnos.push_back(a);

    }
 
    file.close();

}
 
void guardarEnCSV(const vector<Alumno>& alumnos, const string& nombreArchivo) {

    ofstream file(nombreArchivo.c_str());

    if (!file.is_open()) {

        cout << "No se pudo abrir el archivo para escritura: " << nombreArchivo << "\n";

        return;

    }
 
    file << "id,nombre,algebra,calculo,fisica,quimica,programacion,estadistica,electronica_digital\n";
 
    for (size_t i = 0; i < alumnos.size(); ++i) {

        file << alumnos[i].toCSV() << "\n";

    }
 
    file.close();

}
 
void mostrarMenu() {
// PROMEDIO: 
// por alumno, por materia, general

    cout << "\n================ MENU ================\n";

    cout << "1. Agregar alumno\n";
    cout << "2. Modificar alumno\n";
    cout << "3. Eliminar alumno\n";
    cout << "4. Consultar alumno por ID\n";
    cout << "5. Mostrar todos los alumnos\n";
    
    cout << "6. Calcular promedio por alumno\n";
    cout << "7. Calcular promedio por materia\n";
    cout << "8. Calcular general\n";
    
    cout << "0. Salir\n";

    cout << "=====================================\n";

}
 
int buscarIndicePorId(const vector<Alumno>& alumnos, int idBuscado) {
    for (size_t i = 0; i < alumnos.size(); ++i) {
        if (alumnos[i].getId() == idBuscado) {
            return (int)i;
        }
    }
    return -1;
}
 
void agregarAlumno(vector<Alumno>& alumnos, const string& nombreArchivo) {

    int id;
    string nombre;
    int alg, calc, fis, quim, prog, estad, elec;
 
    cout << "=== Agregar alumno ===\n";

    cout << "ID del alumno: ";

    cin >> id;
 
    if (buscarIndicePorId(alumnos, id) != -1) {

        cout << "Ya existe un alumno con ese ID. Operacion cancelada.\n";

        return;

    }
 
    cout << "Nombre del alumno (sin espacios): ";

    cin >> nombre;
 
    cout << "Calificacion Algebra (4-10): ";

    cin >> alg;

    cout << "Calificacion Calculo (4-10): ";

    cin >> calc;

    cout << "Calificacion Fisica (4-10): ";

    cin >> fis;

    cout << "Calificacion Quimica (4-10): ";

    cin >> quim;

    cout << "Calificacion Programacion (4-10): ";

    cin >> prog;

    cout << "Calificacion Estadistica (4-10): ";

    cin >> estad;

    cout << "Calificacion Electronica Digital (4-10): ";

    cin >> elec;
 
    Alumno a;

    a.setDatos(id, nombre, alg, calc, fis, quim, prog, estad, elec);

    alumnos.push_back(a);
 
    guardarEnCSV(alumnos, nombreArchivo);
 
    cout << "Alumno agregado y guardado en el archivo.\n";

}
 
void modificarAlumno(vector<Alumno>& alumnos, const string& nombreArchivo) {

    int id;

    cout << "=== Modificar alumno ===\n";

    cout << "Ingrese el ID del alumno a modificar: ";

    cin >> id;
 
    int indice = buscarIndicePorId(alumnos, id);

    if (indice == -1) {

        cout << "No se encontro un alumno con ese ID.\n";

        return;

    }
 
    string nombre;

    int alg, calc, fis, quim, prog, estad, elec;
 
    cout << "Ingrese los nuevos datos.\n";

    cout << "Nombre (sin espacios): ";

    cin >> nombre;
 
    cout << "Calificacion Algebra (4-10): ";

    cin >> alg;

    cout << "Calificacion Calculo (4-10): ";

    cin >> calc;

    cout << "Calificacion Fisica (4-10): ";

    cin >> fis;

    cout << "Calificacion Quimica (4-10): ";

    cin >> quim;

    cout << "Calificacion Programacion (4-10): ";

    cin >> prog;

    cout << "Calificacion Estadistica (4-10): ";

    cin >> estad;

    cout << "Calificacion Electronica Digital (4-10): ";

    cin >> elec;
 
    alumnos[indice].setDatos(id, nombre, alg, calc, fis, quim, prog, estad, elec);
 
    guardarEnCSV(alumnos, nombreArchivo);

    cout << "Alumno modificado y archivo actualizado.\n";

}
 
void eliminarAlumno(vector<Alumno>& alumnos, const string& nombreArchivo) {

    int id;

    cout << "=== Eliminar alumno ===\n";

    cout << "Ingrese el ID del alumno a eliminar: ";

    cin >> id;
 
    int indice = buscarIndicePorId(alumnos, id);

    if (indice == -1) {

        cout << "No se encontro un alumno con ese ID.\n";

        return;

    }
 
    alumnos.erase(alumnos.begin() + indice);

    guardarEnCSV(alumnos, nombreArchivo);

    cout << "Alumno eliminado y archivo actualizado.\n";

}
 
void consultarAlumno(const vector<Alumno>& alumnos) {

    int id;

    cout << "=== Consultar alumno ===\n";
    cout << "Ingrese el ID del alumno a consultar: ";
    cin >> id;
 
    int indice = buscarIndicePorId(alumnos, id);

    if (indice == -1) {
        cout << "No se encontro un alumno con ese ID.\n";
        return;

    }
 
    alumnos[indice].mostrarDatos();

}
 

void promedioAlumno(const vector<Alumno>& alumnos){
    int buscado, actual;
    std::cout << "   Ingresa el id del alumno: ";
    std::cin >> buscado;

    actual = buscarIndicePorId(alumnos, buscado);

    if (actual != -1) {
        double suma_alumno = alumnos[actual].getAlgebra() +
                                alumnos[actual].getCalculo() +
                                alumnos[actual].getElectronicaDigital() +
                                alumnos[actual].getEstadistica() +
                                alumnos[actual].getFisica() +
                                alumnos[actual].getProgramacion() +
                                alumnos[actual].getQuimica();

        double mean = suma_alumno / (double)N_MATERIAS;

        std::cout << "El promedio del alumno con id = " << alumnos[actual].getId() << " es " << mean << "\n";

    } else {
        std::cout << " ERROR: indice invalido" << "\n";
    }
}


void promedioMateria(const vector<Alumno>& alumnos){
    int materia;
    std::cout << "   Ingresa el numero del nombre de la materia: \n";
    std::cout << "1. Algebra\n2. Calculo\n3. Fisica\n4. Quimica\n5. Programacion\n6. Estadistica\n7. Electronica Digital\n";
    std::cout << "Opcion: \n";

    std::cin >> materia;

    if (materia < 1 || materia > 7) {
        std::cout << "Opcion invalida.\n";
    }

    if (alumnos.empty()) {
        std::cout << "No hay alumnos registrados.\n";
    }

    double suma = 0.0;
    for (const auto &al : alumnos) {
        switch (materia) {
            case 1: suma += al.getAlgebra(); break;
            case 2: suma += al.getCalculo(); break;
            case 3: suma += al.getFisica(); break;
            case 4: suma += al.getQuimica(); break;
            case 5: suma += al.getProgramacion(); break;
            case 6: suma += al.getEstadistica(); break;
            case 7: suma += al.getElectronicaDigital(); break;
        }
    }

    double promedio = suma / (double)alumnos.size();
    std::cout << "Promedio de la materia seleccionada: " << promedio << "\n";

}

void promedioGeneral(const vector<Alumno>& alumnos){
    if (alumnos.empty()) {
        std::cout << "No hay alumnos registrados.\n";
    }

    double suma_total = 0.0;
    for (const auto &al : alumnos) {
        suma_total += al.getAlgebra();
        suma_total += al.getCalculo();
        suma_total += al.getFisica();
        suma_total += al.getQuimica();
        suma_total += al.getProgramacion();
        suma_total += al.getEstadistica();
        suma_total += al.getElectronicaDigital();
    }

    double promedio_general = suma_total / ((double)alumnos.size() * (double)N_MATERIAS);
    std::cout << "Promedio general (todas las materias, todos los alumnos): " << promedio_general << "\n";
}

int main() {

    vector<Alumno> alumnos;
    string nombreArchivo = "csv/alumnos.csv";

    cout << "Usando archivo: " << nombreArchivo << "\n";
 
    cargarDesdeCSV(alumnos, nombreArchivo);
 
    int opcion;

    do {
        mostrarMenu();

        cout << "Opcion: ";
        cin >> opcion;
 
        switch (opcion) {
        case 1:
            agregarAlumno(alumnos, nombreArchivo);
            break;
        case 2:
            modificarAlumno(alumnos, nombreArchivo);
            break;
        case 3:
            eliminarAlumno(alumnos, nombreArchivo);
            break;
        case 4:
            consultarAlumno(alumnos);
            break;

        case 5:
            cout << "\n=== Lista de alumnos ===\n";
            if (alumnos.empty()) {
                cout << "No hay alumnos registrados.\n";
            } else {

                for (size_t i = 0; i < alumnos.size(); ++i) {

                    cout << "\nAlumno " << (i + 1) << ":\n";

                    alumnos[i].mostrarDatos();
                }
            }
            break;

        case 0:
            cout << "Saliendo del programa...\n";
            break;

        case 6: {
            promedioAlumno(alumnos);
            break;
        }

        case 7: {
           promedioMateria(alumnos);
           break;
        }
        
        case 8: {
            promedioGeneral(alumnos);
            break;
        }
        
        default:
            cout << "Opcion no valida.\n";
            break;
        }
 
    } while (opcion != 0);
 
    return 0;

}

 