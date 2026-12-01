package com.mycompany.sistemadegestiondeinventariodevehiculos;

public class ArbolBinarioBusqueda {
    Nodo raiz;
    
    // inserción de nodos
    public void insertar (int llave) {
        raiz = insertarRec(raiz, llave);
    }
    
    private Nodo insertarRec (Nodo actual, int llave) {
        if (actual == null) 
            return new Nodo(llave);
        
        if (llave < actual.llave) {
            actual.izquierdo = insertarRec(actual.izquierdo, llave);
        } else if (llave > actual.llave) {
            actual.derecho = insertarRec (actual.derecho, llave);
        }
        
        return actual;
    }
    
    // búsqueda
    public boolean buscar (int llave) {
        return buscarRec (raiz, llave);
    }
    
    private boolean buscarRec (Nodo actual, int llave) {
        if (actual == null)
            return false;
        if (actual.llave == llave)
            return true;
        
        return llave < actual.llave
                ? buscarRec(actual.izquierdo, llave)
                : buscarRec(actual.derecho, llave);
    }
    
    // eliminación
    
    public void eliminar (int llave) {
        raiz = eliminarRec(raiz, llave);
    }
    
    private Nodo eliminarRec (Nodo actual, int llave) {
        if (actual == null)
            return null;
        
        if (llave < actual.llave) {
            actual.izquierdo = eliminarRec (actual.izquierdo, llave);
        } else if (llave > actual.llave) {
            actual.derecho = eliminarRec (actual.derecho, llave);
        } else {
            // caso: Nodo sin hijos o con un solo hijo
            if (actual.izquierdo == null) // simplemente invierte 
                return actual.derecho;
            if (actual.derecho == null)
                return actual.izquierdo;
            
            // caso: Nodo con dos hijos, se busca el menor del subárbol derecho
            int min = encontrarMinimo(actual.derecho);
            actual.llave = min;
            actual.derecho = eliminarRec(actual.derecho, actual.llave);
        }
        return actual;
    }
    
    private int encontrarMinimo (Nodo raiz) {
        int min = raiz.llave;
        while (raiz.izquierdo != null) {
            min = raiz.izquierdo.llave;
            raiz = raiz.izquierdo;
        }
        
        return min;
    }
    
    // recorrido INORDEN 
    // primero los datos ordenador de menor a mayor
    private void inordenRec (Nodo actual) {
        if (actual != null) {
            inordenRec(actual.izquierdo);
            System.out.print(actual.llave + " ");
            inordenRec(actual.derecho);
        }
    }
    
    
    
    
}

