/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemadegestiondeinventariodevehiculos;

/**
 *
 * @author RizoR
 */
public class Nodo {
    int llave;
    Nodo izquierdo, derecho;
    
    public Nodo(int llave) {
        this.llave = llave;
        izquierdo = derecho = null;
    }

} // clase
