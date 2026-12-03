/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemadegestiondeinventariodevehiculos;

/**
 * Clase que representa un nodo en el árbol binario de búsqueda
 * se instancia un objeto de la clase Vehiculo y no un entero
 *
 * @author RizoR
 */
public class Nodo {
    Vehiculo vehiculo; // objeto de la clase Vehiculo
    Nodo izquierdo, derecho;
   
    public Nodo (Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
        izquierdo = null;
        derecho = null;
    }

} // clase

/*
se instancia un objeto de la clase Vehiculo y no un entero, así el código del vehículo se obtiene con
nodo.vehiculo.getCodigo() y sirve como llave para ordenar el árbol
*/
