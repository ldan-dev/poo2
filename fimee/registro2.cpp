#include <iostream>
#include <fstream>
#include <sstream>
#include <vector>
#include <string>
#include <algorithm>
 
using namespace std;
 
struct Registro {
    string imageDataId;
    string subject;
    string group;
    string sex;
    string age;
    string visit;
    string modality;
    string description;
    string type;
    string acqDate;
    string format;
    string downloaded;
    string device;
    string tamano;
};
 
vector<string> splitCSVLine(const string& line) {
    vector<string> fields;
    string cur;
    bool inQuotes = false;
 
    for (size_t i = 0; i < line.size(); ++i) {
        char c = line[i];
 
        if (c == '"') {
            if (inQuotes && i + 1 < line.size() && line[i + 1] == '"') {
                cur.push_back('"');
                ++i;
            } else {
                inQuotes = !inQuotes;
            }
        } else if (c == ',' && !inQuotes) {
            fields.push_back(cur);
            cur.clear();
        } else {
            cur.push_back(c);
        }
    }
    fields.push_back(cur);
    return fields;
}
 
bool cargarCSV(vector<Registro>& regs, const string& archivo) {
    ifstream file(archivo.c_str());   // <-- AQUÍ EL CAMBIO
    if (!file.is_open()) return false;
 
    regs.clear();
 
    string headerLine;
    if (!getline(file, headerLine)) return false;
 
    string line;
    while (getline(file, line)) {
        if (line.empty()) continue;
 
        vector<string> row = splitCSVLine(line);   // <-- AQUÍ EL CAMBIO
 
        if (row.size() < 14) continue;
 
        Registro r;
        r.imageDataId  = row[0];
        r.subject      = row[1];
        r.group        = row[2];
        r.sex          = row[3];
        r.age          = row[4];
        r.visit        = row[5];
        r.modality     = row[6];
        r.description  = row[7];
        r.type         = row[8];
        r.acqDate      = row[9];
        r.format       = row[10];
        r.downloaded   = row[11];
        r.device       = row[12];
        r.tamano       = row[13];
 
        regs.push_back(r);
    }
 
    return true;
}
 
void mostrarRegistros(const vector<Registro>& regs) {
    cout << "Total registros leidos: " << regs.size() << "\n\n";
 
    for (size_t i = 0; i < regs.size(); ++i) {
        const Registro& r = regs[i];
        cout << "Registro " << (i + 1) << ":\n";
        cout << "  Image Data ID : " << r.imageDataId << "\n";
        cout << "  Subject       : " << r.subject << "\n";
        cout << "  Group         : " << r.group << "\n";
        cout << "  Sex           : " << r.sex << "\n";
        cout << "  Age           : " << r.age << "\n";
        cout << "  Visit         : " << r.visit << "\n";
        cout << "  Modality      : " << r.modality << "\n";
        cout << "  Description   : " << r.description << "\n";
        cout << "  Type          : " << r.type << "\n";
        cout << "  Acq Date      : " << r.acqDate << "\n";
        cout << "  Format        : " << r.format << "\n";
        cout << "  Downloaded    : " << r.downloaded << "\n";
        cout << "  Device        : " << r.device << "\n";
        cout << "  Tamano        : " << r.tamano << "\n";
        cout << "-------------------------------------------\n";
    }
}

void AddRegistro(){
    Registro nuevoRegistro;

    cout << "Ingrese Image Data ID: ";
    cin >> nuevoRegistro.imageDataId;
    cout << "Ingrese Subject: ";
    cin >> nuevoRegistro.subject;
    cout << "Ingrese Group: ";
    cin >> nuevoRegistro.group;
    cout << "Ingrese Sex: ";
    cin >> nuevoRegistro.sex;
    cout << "Ingrese Age: ";
    cin >> nuevoRegistro.age;
    cout << "Ingrese Visit: ";
    cin >> nuevoRegistro.visit;
    cout << "Ingrese Modality: ";
    cin >> nuevoRegistro.modality;
    cout << "Ingrese Description: ";
    cin.ignore();
    getline(cin, nuevoRegistro.description);
    // std::getline(std::cin >> std::ws, variable);

    cout << "Ingrese Type: ";
    cin >> nuevoRegistro.type;
    cout << "Ingrese Acq Date: ";
    cin >> nuevoRegistro.acqDate;
    cout << "Ingrese Format: ";
    cin >> nuevoRegistro.format;
    cout << "Ingrese Downloaded: ";
    cin >> nuevoRegistro.downloaded;
    cout << "Ingrese Device: ";
    cin >> nuevoRegistro.device;
    cout << "Ingrese Tamano: ";
    cin >> nuevoRegistro.tamano;

    ofstream file("fimee/csv/TEX_SDH.csv", ios::app); // output file, ios::app -> ir al final
    if (file.is_open()) {
        file << nuevoRegistro.imageDataId << ","
             << nuevoRegistro.subject << ","
             << nuevoRegistro.group << ","
             << nuevoRegistro.sex << ","
             << nuevoRegistro.age << ","
             << nuevoRegistro.visit << ","
             << nuevoRegistro.modality << ","
             << nuevoRegistro.description << ","
             << nuevoRegistro.type << ","
             << nuevoRegistro.acqDate << ","
             << nuevoRegistro.format << ","
             << nuevoRegistro.downloaded << ","
             << nuevoRegistro.device << ","
             << nuevoRegistro.tamano << "\n";
        file.close();
        cout << "Registro agregado exitosamente\n";
    } else {
        cout << "No se pudo abrir el archivo para escritura\n";
    }
}

void deleteRegistro(){
    vector<Registro> regs;
    const string archivo = "fimee/csv/TEX_SDH.csv";

    if (!cargarCSV(regs, archivo)) {
        cout << "No se pudo cargar el archivo: " << archivo << "\n";
        return;
    }

    string idEliminar;
    cout << "Ingrese el Image Data ID del registro a eliminar: ";
    cin >> idEliminar;

    bool encontrado = false;
    vector<Registro> registrosActualizados;

    for (const auto& r : regs) {
        if (r.imageDataId == idEliminar) {
            encontrado = true;
        } else {
            registrosActualizados.push_back(r);
        }
    }

    if (encontrado) {
        ofstream file(archivo);
        if (file.is_open()) {
            file << "Image Data ID,Subject,Group,Sex,Age,Visit,Modality,Description,Type,Acq Date,Format,Downloaded,Device,Tamano\n";
            for (const auto& r : registrosActualizados) {
                file << r.imageDataId << ","
                     << r.subject << ","
                     << r.group << ","
                     << r.sex << ","
                     << r.age << ","
                     << r.visit << ","
                     << r.modality << ","
                     << r.description << ","
                     << r.type << ","
                     << r.acqDate << ","
                     << r.format << ","
                     << r.downloaded << ","
                     << r.device << ","
                     << r.tamano << "\n";
            }
            file.close();
            cout << "Registro eliminado exitosamente.\n";
        } else {
            cout << "No se pudo abrir el archivo para escritura.\n";
        }
    } else {
        cout << "No se encontró un registro con el Image Data ID proporcionado.\n";
    }
}
 
void mostrarMenu(const vector<Registro>& regs){
    bool mostrar = true;
    while (mostrar)
    {
        int opcion;
        std::cout << "Seleccione una opcion:\n";
        std::cout << "1. mostrar todos los registros\n";
        std::cout << "2. añadir un registro\n";
        std::cout << "3. eliminar un registro\n";
        std::cout << "4. Salir" << "\n";
        std::cin >> opcion;

        switch (opcion)
        {
        case 1:
            mostrarRegistros(regs);
            break;
        case 2:
            AddRegistro();
            break;
        case 3:
            deleteRegistro();
            break;

        default:
            mostrar = false;
            break;
        }
    }
    
}

int main() {

// desde la raiz:
    // g++ -std=c++17 -Wall -Wextra -o registro2 fimee/registro2.cpp
    // ./registro2

    const string archivo = "fimee/csv/TEX_SDH.csv"; // ruta desde la raiz
    vector<Registro> regs;

    // string archivo = "TEX_SDH.CSV";
 
    if (!cargarCSV(regs, archivo)) {
        cout << "No se pudo abrir el archivo: " << archivo << "\n";
        return 0;
    }
 
    mostrarMenu(regs);
    // mostrarRegistros(regs);
 
    // AddRegistro();
    // deleteRegistro();

    return 0;
}
// Tamañotamañoleídos