/*
LEONARDO DANIEL AVIÑA NERI
Date: 08/12/2025 (DD/MM/YYYY)
MAJOR: LIDIA
Universidad de Guanajuato - Campus Irapuato-Salamanca
UDA: Algorithms and Data Structures (IILI06004)
E-mail: ld.avinaneri@ugto.mx
DESCRIPTION: 

ha7gs2ie

*/

#include <stdio.h>
#include <stdlib.h>

typedef struct lt{
    double Dato;  // Cambiado para que coincida con el código del examen
    double b;
    struct lt *s;
}lt;

int funcion(lt *plt)
{     
    // printf("tamaño en bytes: %ld \n", sizeof(plt));
    int i=1;
    while(plt!=NULL)
    {
        plt=plt->s;
        i++;
    }
    return i-1;
}

// Función de inserción ordenada en lista enlazada
lt* enlace(lt* lt1, lt* nv)
{
    lt *lt2, *lt3;
    if(lt1==NULL)
    {
        nv->s = NULL;     // (1) = a)
        lt1 = nv;         // (2) = d)
    }
    else if(lt1->s==NULL) // lista con 1 elemento
    {
        if(lt1->Dato<nv->Dato)
        {
            lt1->s = nv;  // (3) = f)
            nv->s = NULL; // (4) = a)
        }
        else
        {
            nv->s = lt1;  // (5) = b)
            lt1 = nv;     // (6) = d)
        }
    }
    else // más de 2 elementos en 1 lista
    {
        lt2 = lt1;
        while((lt2->Dato<nv->Dato)&&(lt2->s!=NULL))
            lt2 = lt2->s; // (7) = g)
        if((lt2->s==NULL) && (lt2->Dato < nv->Dato))
        {
            lt2->s = nv;  // (8) = h)
            nv->s = NULL; // (9) = a)
        }
        else if(lt1==lt2) // insertar al inicio de la lista
        {
            nv->s = lt1;  // (10) = b)
            lt1 = nv;     // (11) = d)
        }
        else // insertar al centro de la lista
        {
            lt3 = lt1;    // (12) = i)
            nv->s = lt2;  // (13) = c)
            while(lt3->s!=lt2)
                lt3 = lt3->s; // (14) = j)
            lt3->s=nv;    // (15) = k)
        }
    }
    return lt1;
}

void imprimir_lista(lt* lista) {
    printf("[");
    while(lista != NULL) {
        printf("%.1f", lista->Dato);
        if(lista->s != NULL) printf(" -> ");
        lista = lista->s;
    }
    printf("]\n");
}

int main() {
    // Crear una lista enlazada de prueba con 3 elementos
    lt nodo3 = {3.0, 3.5, NULL};
    lt nodo2 = {2.0, 2.5, &nodo3};
    lt nodo1 = {1.0, 1.5, &nodo2};
    
    lt *ptr_original = &nodo1;
    
    printf("=== COMPROBACIÓN DE RESPUESTAS ===\n\n");
    
    // Pregunta 2: Tamaño de plt (el puntero)
    printf("2. Tamaño en bytes de plt (el puntero):\n");
    printf("   sizeof(plt) = %lu bytes\n", sizeof(ptr_original));
    printf("   sizeof(lt*) = %lu bytes\n", sizeof(lt*));
    printf("   (Para comparación) sizeof(lt) = %lu bytes\n\n", sizeof(lt));
    
    // Pregunta 3: Valor de plt al regreso
    printf("3. Valor de plt al regreso del llamado:\n");
    printf("   ptr_original ANTES de llamar funcion: %p\n", (void*)ptr_original);
    int resultado = funcion(ptr_original);
    printf("   ptr_original DESPUÉS de llamar funcion: %p\n", (void*)ptr_original);
    printf("   (El puntero NO cambió, sigue apuntando al inicio)\n\n");
    
    // Pregunta 4: Verificar el valor de i
    printf("4. Verificación de la función:\n");
    printf("   Número de elementos en la lista: %d\n", resultado);
    printf("   La función es ITERATIVA (usa while), no recursiva\n");
    printf("   La función PUEDE ser recursiva (es posible reescribirla)\n\n");
    
    // Pregunta 5: Tamaño para fwrite
    printf("5. Tamaño para fwrite de la estructura lt:\n");
    printf("   sizeof(lt) = %lu bytes\n", sizeof(lt));
    printf("   Desglose:\n");
    printf("   - sizeof(double) * 2 = %lu bytes\n", sizeof(double) * 2);
    printf("   - sizeof(struct lt*) = %lu bytes\n", sizeof(struct lt*));
    printf("   - Total: %lu + %lu = %lu bytes\n", 
           sizeof(double) * 2, sizeof(struct lt*), sizeof(lt));


    printf("\n\n=== PREGUNTA 6: FUNCIÓN ENLACE ===\n\n");
    
    // Caso 1: Insertar en lista vacía
    lt *lista = NULL;
    lt *nuevo1 = (lt*)malloc(sizeof(lt));
    nuevo1->Dato = 5.0;
    lista = enlace(lista, nuevo1);
    printf("Caso 1 - Insertar en lista vacía (5.0):\n   ");
    imprimir_lista(lista);
    
    // Caso 2: Insertar al inicio
    lt *nuevo2 = (lt*)malloc(sizeof(lt));
    nuevo2->Dato = 2.0;
    lista = enlace(lista, nuevo2);
    printf("Caso 2 - Insertar al inicio (2.0):\n   ");
    imprimir_lista(lista);
    
    // Caso 3: Insertar al final
    lt *nuevo3 = (lt*)malloc(sizeof(lt));
    nuevo3->Dato = 10.0;
    lista = enlace(lista, nuevo3);
    printf("Caso 3 - Insertar al final (10.0):\n   ");
    imprimir_lista(lista);
    
    // Caso 4: Insertar en medio
    lt *nuevo4 = (lt*)malloc(sizeof(lt));
    nuevo4->Dato = 7.0;
    lista = enlace(lista, nuevo4);
    printf("Caso 4 - Insertar en medio (7.0):\n   ");
    imprimir_lista(lista);
    
    // Caso 5: Insertar más elementos
    lt *nuevo5 = (lt*)malloc(sizeof(lt));
    nuevo5->Dato = 1.0;
    lista = enlace(lista, nuevo5);
    printf("Caso 5 - Insertar al inicio (1.0):\n   ");
    imprimir_lista(lista);
    
    lt *nuevo6 = (lt*)malloc(sizeof(lt));
    nuevo6->Dato = 8.0;
    lista = enlace(lista, nuevo6);
    printf("Caso 6 - Insertar en medio (8.0):\n   ");
    imprimir_lista(lista);
    
    printf("\n=== RESPUESTAS ===\n");
    printf("(1) = a) nv->s = NULL;\n");
    printf("(2) = d) lt1 = nv;\n");
    printf("(3) = f) lt1->s = nv;\n");
    printf("(4) = a) nv->s = NULL;\n");
    printf("(5) = b) nv->s = lt1;\n");
    printf("(6) = d) lt1 = nv;\n");
    printf("(7) = g) lt2 = lt2->s;\n");
    printf("(8) = h) lt2->s = nv;\n");
    printf("(9) = a) nv->s = NULL;\n");
    printf("(10) = b) nv->s = lt1;\n");
    printf("(11) = d) lt1 = nv;\n");
    printf("(12) = i) lt3 = lt1;\n");
    printf("(13) = c) nv->s = lt2;\n");
    printf("(14) = j) lt3 = lt3->s;\n");
    printf("(15) = k) lt3->s=nv;\n");

    // Liberar memoria
    while(lista != NULL) {
        lt *temp = lista;
        lista = lista->s;
        free(temp);
    }

    return 0;
}