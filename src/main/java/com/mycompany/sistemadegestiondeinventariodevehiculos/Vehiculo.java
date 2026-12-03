/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemadegestiondeinventariodevehiculos;

/**
 *
 * @author RizoR
 */
public class Vehiculo {
    private int codigo; // no olvidar que debe ser entero
    private String marca;
    private String modelo;
    private String categoria;
    private int anio;

public Vehiculo (int codigo, String marca, String modelo, String categoria, int anio) {
    this.codigo = codigo;
    this.marca = marca;
    this.modelo = modelo;
    this.categoria = categoria;
    this.anio = anio;
}

// metodos getter y setter
public int getCodigo() {
    return codigo;
}

public void setCodigo (int codigo) {
    this.codigo = codigo;
}

public String getMarca() {
    return marca;
}

public void setMarca (String marca) {
    this.marca = marca;
}

public String getModelo() {
    return modelo;
}

public void setModelo (String modelo) {
    this.modelo = modelo;
}

public String getCategoria() {
    return categoria;
} 

public void setCategoria (String categoria) {
    this.categoria = categoria;
}

public int getAnio() {
    return anio;
}

public void setAnio (int anio) {
    this.anio = anio;
}


} // class
