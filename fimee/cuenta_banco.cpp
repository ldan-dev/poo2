/*
LEONARDO DANIEL AVIÑA NERI
Date: 05/02/2026 (DD/MM/YYYY)
MAJOR: LIDIA
Universidad de Guanajuato - Campus Irapuato-Salamanca
E-mail: ld.avinaneri@ugto.mx
UDA: POO II
DESCRIPTION: clase de una cuenta bancaria basica

*/

#include <iostream>
#include <string>

using std::string;

class CuentaBancaria{
public:

    CuentaBancaria(string titular, double saldo, int n_cuenta){
        this->titular = titular;
        this->saldo = saldo;
        this->n_cuenta = n_cuenta;
    }

    void depositar(float monto){
        if(monto >= 0 ) {
            this->saldo += monto;
            std::cout << "  Monto depositado\n";
        }else{
            std::cout << "  ERROR: El monto no puede ser menor o igual a cero\n";
        }
    }

    void retirar(float monto){
        if( saldoSuficiente(monto) ) {
            this->saldo -= monto;
            std::cout << "  Monto retirado\n";
        }else{
            std::cout << "  ERROR: El saldo es insuficiente\n";
        }
    }

    void print(){
        std::cout << "Titular: " << this->titular<<  "\n";
        std::cout << "N. cuenta: " << this->n_cuenta << "\n";
        std::cout << "Saldo: " << this->saldo << "\n";
    }

private:
    string titular;
    double saldo;
    int n_cuenta;

    int saldoSuficiente(double monto){
        return (monto <= saldo);
    }
};

int main() {

    CuentaBancaria miCuenta = CuentaBancaria("Dani",1000, 1234);

    miCuenta.print();

    miCuenta.depositar(50);

    std::cout << "\n";

    miCuenta.retirar(3000);

    miCuenta.print();

    miCuenta.retirar(1000);

    miCuenta.print();
    return 0;
}