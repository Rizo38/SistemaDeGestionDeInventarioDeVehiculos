package com.mycompany.sistemadegestiondeinventariodevehiculos;

public class ArbolBinarioBusqueda {
    Nodo raiz;
    
    // inserción de nodos
    public boolean insertar (Vehiculo vehiculo) {
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo.");
        }

        vehiculo.validarDatos(); // validar los datos del vehículo antes de insertarlo en el árbol
        // Comprobar todos los datos antes de modificar el árbol
        if (buscar(vehiculo.getCodigo())) {
            return false; // el código del vehículo ya existe en el árbol
        }

        raiz = insertarRec(raiz, vehiculo); // insertar recursivamente el vehículo en el árbol
        return true;
    }
    
    private Nodo insertarRec (Nodo actual, Vehiculo vehiculo) {
        if (actual == null) {
            return new Nodo(vehiculo); // crea un nuevo nodo con el vehículo y lo retorna
        }

        /* variables auxiliares
        int codigo = vehiculo.getCodigo();
        int codigoActual = actual.vehiculo.getCodigo();
        */

        if (vehiculo.getCodigo() < actual.vehiculo.getCodigo()) { // compara el código del vehículo con el código del nodo
            actual.izquierdo = insertarRec(actual.izquierdo, vehiculo); // inserta recursivamente en el subárbol izquierdo
        } else {
            actual.derecho = insertarRec(actual.derecho, vehiculo);
        }
        
        return actual;
    } // insertarRec


    // búsqueda
    public boolean buscar (int codigo) {
        return buscarRec (raiz, codigo);
    }
    
    private boolean buscarRec (Nodo actual, int codigo) {
        if (actual == null)
            return false;

        /*

        no se porque pero si elimino estas dos líneas de código, todo se caé

        No tocar

        profe si llega a leer esto, no tengo idea de lo que pasa
        if (actual.vehiculo == null) {
            return false;
        }

        if (actual.vehiculo.getCodigo() == 0) {
            return false;
        }

*/
        int codigoActual = actual.vehiculo.getCodigo();
        
        if (codigo == codigoActual) {
            return true;
        }

        return codigo < codigoActual
                ? buscarRec(actual.izquierdo, codigo)
                : buscarRec(actual.derecho, codigo);
    }
    
    // eliminación
    
    public void eliminar (Vehiculo vehiculo) {
        raiz = eliminarRec(raiz, vehiculo.getCodigo()); // por código
    }
    
    private Nodo eliminarRec (Nodo actual, int llave) {
        // llave es nuestra variable de búsqueda
        if (actual == null)
            return null;
        
        if (llave < actual.vehiculo.getCodigo()) { // valida que la llave sea menor que el código del vehículo
            actual.izquierdo = eliminarRec (actual.izquierdo, llave); // elimina recursivamente en el subárbol izquierdo
        } else if (llave > actual.vehiculo.getCodigo()) {
            actual.derecho = eliminarRec (actual.derecho, llave);
        } else {
            // caso: Nodo sin hijos o con un solo hijo
            if (actual.izquierdo == null) // valida si el nodo actual no tiene hijo izq, de ser así retorna hijo der
                return actual.derecho;
            if (actual.derecho == null) 
                return actual.izquierdo;
            
            // caso: Nodo con dos hijos, se busca el menor del subárbol derecho
            int min = encontrarMinimo(actual.derecho);

            // check point
            // actual.vehiculo.setCodigo(min); // realiza la actualización del código del vehículo con el mínimo encontrado
            actual.derecho = eliminarRec(actual.derecho, actual.vehiculo.getCodigo()); // elimina el nodo con el valor mínimo encontrado
        }
        return actual;
    }
    

    /*
    
    Ultima modificación: 02/12/2026
    
    */
    private int encontrarMinimo (Nodo raiz) { // pensaba inicializar la variable como parámetro, sin embargo, el método es recursivo
        int min = raiz.vehiculo.getCodigo(); // inicializa el mínimo con el código del vehículo del nodo
        while (raiz.izquierdo != null) { // se implementa un ciclo para recorrer el subárbol izq por diferentes niveles
            min = raiz.izquierdo.vehiculo.getCodigo();
            raiz = raiz.izquierdo;
        }
        return min;
    }
    // los recorridos son formas de visitar todos los nodos del árbol binario por lo tanto
    // los métodos Inorden, Preorden y Postorden funcionan de manera recursiva

    //* * * * ********** BORRAR COMENTARIOS EXTRAS */
    // para que quede más claro y no tener que volver a leer todo, los métodos funcionan internamente

    // recorrido INORDEN 
    // realiza la visita: izq, raíz, der
    // primero los datos ordenador de menor a mayor
    private void inordenRec (Nodo actual) {
        if (actual != null) {
            inordenRec(actual.izquierdo);
            System.out.print(actual.vehiculo.getCodigo() + "El código del vehículo es: " + actual.vehiculo.getCodigo());
            inordenRec(actual.derecho);
        }
    }

    // recorddio PREORDEN
    // realiza la visita: raíz, izq, der
    private void preordenRec (Nodo actual) {
        if (actual != null) {
            System.out.print(actual.vehiculo.getCodigo() + "El código del vehículo es: " + actual.vehiculo.getCodigo());
            preordenRec(actual.izquierdo);
            preordenRec(actual.derecho);
        }
    }

    // recorrido POSTORDEN
    // realiza la visita: izq, der, raíz
    private void postordenRec (Nodo actual) {
        if (actual != null) {
            postordenRec(actual.izquierdo);
            postordenRec(actual.derecho);
            // sería interesante un cout
            // creo que demos mostrar los datos
            System.out.print(actual.vehiculo.getCodigo() + "El código del vehículo es: " + actual.vehiculo.getCodigo());
        }
    }
    
    // métodos públicos para realizar los recorridos
    // ya tenemos los métodos que accedes a los atributos y a los recorridos privados
    public void inorden() {
        inordenRec(raiz);
    }
    
    public void preorden() {
        preordenRec(raiz);
    }

    public void postorden() {
        postordenRec(raiz);
    }

    
    
} // class

