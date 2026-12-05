/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemadegestiondeinventariodevehiculos;

/**
 *
 * @author RizoR
 */

/*@param codigo: código del vehículo Integer
*@param marca: marca del vehículo String
*@param modelo: modelo del vehículo String
*@param categoria: categoría del vehículo String
*@param anio: año del vehículo Integer
*
*/
public class Vehiculo {
    private int codigo; // no olvidar que debe ser entero
    private String marca;
    private String modelo;
    private String categoria;
    private int anio;
/*@param constructor
*
*/
public Vehiculo (int codigo, String marca, String modelo, String categoria, int anio) {
    this.codigo = codigo;
    this.marca = marca;
    this.modelo = modelo;
    this.categoria = categoria;
    this.anio = anio;

    validarDatos(); // llamada al método de validación para cada objeto Vehiculo creado
}
/*@param metodos getter y setter
*
*/
// metodos getter y setter
public int getCodigo() {
    return codigo;
}


// no debe permitir modificaciones externas a las ya validadas por los métodos correspondientes
/*
public void setCodigo (int codigo) {
    this.codigo = codigo;
}
*/


public String getMarca() {
    return marca;
}

/* 
public void setMarca (String marca) {
    this.marca = marca;
}
*/

public String getModelo() {
    return modelo;
}

/* 
public void setModelo (String modelo) {
    this.modelo = modelo;
}
*/

public String getCategoria() {
    return categoria;
} 

/*
public void setCategoria (String categoria) {
    this.categoria = categoria;
}
*/

public int getAnio() {
    return anio;
}

/*
public void setAnio (int anio) {
    this.anio = anio;
}
*/


/*@param validación de datos
*
*/

public void validarDatos() throws IllegalArgumentException {
    if (codigo <= 0) {
        throw new IllegalArgumentException("El código del vehículo debe ser un número positivo.");
    }
    // isBlank valida que la cadena no esté vacía o contenga solo espacios en blanco
    if (marca == null || marca.isBlank()) { // 1 = || 2 = && método isBlank() valida que la cadena no esté vacía o contenga solo espacios en blanco

        throw new IllegalArgumentException("La marca del vehículo no puede estar vacía.");
    }
    marca = marca.trim(); // Elimina espacios en blanco al inicio y al final

    if (modelo == null || modelo.isBlank()) {
        throw new IllegalArgumentException("El modelo del vehículo no puede estar vacío.");
    }
    modelo = modelo.trim(); // Elimina espacios en blanco al inicio y al final

    if (categoria == null || categoria.isBlank()) { // falta validar las múltiples categorías
        throw new IllegalArgumentException("La categoría del vehículo no puede estar vacía.");
    }

    categoria = categoria.trim();

    if (!categoria.equals("Automóvil")
        && !categoria.equals("SUV")
        && !categoria.equals("Pickup")
        && !categoria.equals("Microbús")
        && !categoria.equals("Eléctrico")) {
        throw new IllegalArgumentException("La categoría del vehículo debe ser Automóvil, SUV, Pickup, Microbús o Eléctrico.");
        }

        int anioActual = java.time.Year.now().getValue(); // obtiene el año actual del sistema
    if (anio < 1990 || anio > anioActual) { // rango de años válidos para los vehículos
        throw new IllegalArgumentException("El año del vehículo debe estar entre 1990 y " + anioActual + ".");
    }

    

} // método validarDatos

} // class