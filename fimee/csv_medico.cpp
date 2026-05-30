/*
LEONARDO DANIEL AVIÑA NERI
Date: 16/02/2026 (DD/MM/YYYY)
MAJOR: LIDIA
Universidad de Guanajuato - Campus Irapuato-Salamanca
E-mail: ld.avinaneri@ugto.mx
UDA: ALGORITMOS Y ESTRUCTURAS DE DATOS II
DESCRIPTION: 
*/

#include <iostream>
#include <fstream>
#include <sstream>
#include <vector>
#include <string>

using namespace std;

struct Registro
{
    string imageDataID;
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

// dividir el csv en columnas
vector <string> leerLineas(const string& line){
vector <string> fields;
string cur;
bool inComa = false; // nombre confuso: indica si estamos dentro de comillas
    // Problemas previos:
    // - No se añadían los caracteres normales a cur, por eso todas las columnas quedaban vacías.
    // - El nombre inComa es confuso; inComillas sería más claro.
    for (size_t i = 0; i < line.size(); i++)
    {
        char c = line[i];
        if (c == '"')   // caso especial: comillas dentro del texto
        {
            if (inComa && i+1 < line.size() && line[i+1] == '"')
            {
                // comillas escapadas "" -> añadir una comilla a la celda
                cur.push_back('"');
                i++;
            }
            else{
                inComa = !inComa;
            }
        }
        else if (c == ',' && !inComa)
        {
            // separador de campos (solo si no estamos dentro de comillas)
            fields.push_back(cur);
            cur.clear();
        }
        else
        {
            // faltaba cur.push_back(c); para acumular caracteres normales
            cur.push_back(c);
        }
    }
    // añadir el último campo
    fields.push_back(cur);
    return fields;
}


bool cargarArchivo(vector<Registro>& registro, const string& archivo){
    // abrir el archivo
    ifstream file(archivo);
    if (!file.is_open())
    {
        cerr << "Error: no se pudo abrir el archivo: " << archivo << endl;
        return false;
    }

    string firstLine;
    // Leer línea por línea
    // antes se usaba while (!getline(file, firstLine)) — (condicion invertida)
    while (getline(file, firstLine))
    {
        if (firstLine.empty())
        {
            continue;
        }

        auto row = leerLineas(firstLine);

        if(row.size() < 14) continue;

        Registro r; // crear nuevo registro
        // asignar cada columna a su varable correspondiente

        r.imageDataID = row[0];
        r.subject = row[1];
        r.group = row[2];
        r.sex = row[3];
        r.age = row[4];
        r.visit = row[5];
        r.modality = row[6];
        r.description = row[7];
        r.type = row[8];
        r.acqDate = row[9];
        r.format = row[10];
        r.downloaded = row[11];
        r.device = row[12];
        r.tamano = row[13];

        registro.push_back(r);
    }

    file.close();
    return true;
}

void mostrarRegistro(const vector<Registro>& regs){
    std::cout << "Total de registro leidos: "<< regs.size() << "\n";

    // recorremos todos los registros:
    for (size_t i = 0; i < regs.size(); i++)
    {
        const auto& r = regs[i];
        
        std::cout << "Registro: " << (i+1) << "\n";
        std::cout << "ImageDataID: " << r.imageDataID << "\n";
        std::cout << "Subject: " << r.subject << "\n";
        std::cout << "Group: " << r.group << "\n";
        std::cout << "Sex: " << r.sex << "\n";
        std::cout << "Age: " << r.age << "\n";
        std::cout << "Visit: " << r.visit << "\n";
        std::cout << "Modality: " << r.modality << "\n";
        std::cout << "Description: " << r.description << "\n";
        std::cout << "Type: " << r.type << "\n";
        std::cout << "AcqDate: " << r.acqDate << "\n";
        std::cout << "Format: " << r.format << "\n";
        std::cout << "Downloaded: " << r.downloaded << "\n";
        std::cout << "Device: " << r.device << "\n";
        std::cout << "Tamano: " << r.tamano << "\n";
        std::cout << "-----------------------------\n";
    }
    
}

int main() {
    // desde la raiz:
    // g++ -std=c++17 -Wall -Wextra -o csv_medico fimee/csv_medico.cpp
    // ./csv_medico

    const string archivo = "fimee/csv/TEX_SDH.csv"; // ruta desde la raiz
    vector<Registro> registros;

    if (!cargarArchivo(registros, archivo)){
        cerr << "No se pudo cargar el archivo de prueba: " << archivo << endl;
        return 1;
    }

    mostrarRegistro(registros);

    std::cout << "# ELEMENTOS: " << registros.size() << "\n";
    // std::cout <<  << "\n";

    return 0;
}

/*
https://www.pornhub.com/view_video.php?viewkey=2100718317
https://www.pornhub.com/view_video.php?viewkey=ph5a118e6bb645d
https://www.pornhub.com/view_video.php?viewkey=ph5d6689a283bc0
https://www.pornhub.com/view_video.php?viewkey=68dd1bb550f64&pkey=348483451
*/