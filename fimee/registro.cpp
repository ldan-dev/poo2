#include <iostream>

#include <fstream>

#include <sstream>

#include <vector>

#include <string>
 
using namespace std;
 
class Registro {

private:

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
 
public:

    Registro()

        : imageDataId(""), subject(""), group(""), sex(""),

          age(""), visit(""), modality(""), description(""),

          type(""), acqDate(""), format(""), downloaded(""),

          device(""), tamano("") {}
 
    Registro(const vector<string>& row) {

        cargarDesdeFila(row);

    }
 
    ~Registro() {}
 
    void cargarDesdeFila(const vector<string>& row) {

        imageDataId  = row[0];

        subject      = row[1];

        group        = row[2];

        sex          = row[3];

        age          = row[4];

        visit        = row[5];

        modality     = row[6];

        description  = row[7];

        type         = row[8];

        acqDate      = row[9];

        format       = row[10];

        downloaded   = row[11];

        device       = row[12];

        tamano       = row[13];

    }
 
    void mostrar() const {

        cout << "  Image Data ID : " << imageDataId << "\n";

        cout << "  Subject       : " << subject      << "\n";

        cout << "  Group         : " << group        << "\n";

        cout << "  Sex           : " << sex          << "\n";

        cout << "  Age           : " << age          << "\n";

        cout << "  Visit         : " << visit        << "\n";

        cout << "  Modality      : " << modality     << "\n";

        cout << "  Description   : " << description  << "\n";

        cout << "  Type          : " << type         << "\n";

        cout << "  Acq Date      : " << acqDate      << "\n";

        cout << "  Format        : " << format       << "\n";

        cout << "  Downloaded    : " << downloaded   << "\n";

        cout << "  Device        : " << device       << "\n";

        cout << "  Tamano        : " << tamano       << "\n";

    }
 
    string getSubject() const {

        return subject;

    }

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

        }

        else if (c == ',' && !inQuotes) {

            fields.push_back(cur);

            cur.clear();

        }

        else {

            cur.push_back(c);

        }

    }
 
    fields.push_back(cur);

    return fields;

}
 
bool cargarCSV(vector<Registro>& regs, const string& archivo) {

    ifstream file(archivo.c_str());
 
    if (!file.is_open()) {

        cout << "ERROR: no se pudo abrir el archivo '" << archivo << "'\n";

        return false;

    }
 
    regs.clear();
 
    string headerLine;
 
    if (!getline(file, headerLine)) {

        cout << "Archivo vacío o sin encabezado.\n";

        return false;

    }
 
    string line;

    while (getline(file, line)) {

        if (line.empty()) continue;
 
        vector<string> row = splitCSVLine(line);
 
        if (row.size() < 14) continue;
 
        Registro r(row);

        regs.push_back(r);

    }
 
    return true;

}
 
void mostrarRegistros(const vector<Registro>& regs) {

    cout << "Total registros leidos: " << regs.size() << "\n\n";
 
    for (size_t i = 0; i < regs.size(); ++i) {

        cout << "Registro " << (i + 1) << ":\n";

        regs[i].mostrar();

        cout << "-------------------------------------------\n";

    }

}
 
int main() {
    // desde la raiz:
    // g++ -std=c++17 -Wall -Wextra -o registro fimee/registro.cpp
    // ./registro

    const string archivo = "fimee/csv/TEX_SDH.csv"; // ruta desde la raiz
    vector<Registro> regs;

    // string archivo = "TEX_SDH.CSV";
 
    if (!cargarCSV(regs, archivo)) {

        cout << "No se pudo leer correctamente el archivo.\n";

        return 0;

    }
 
    mostrarRegistros(regs);
 
    return 0;

}

 