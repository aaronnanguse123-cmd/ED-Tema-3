package com.nangusesystems.estructuraslinealesfx.funciones;

public class Listas {

    // Cada nodo guarda un valor y la referencia al siguiente
    private static class Nodo {
        double dato;
        Nodo siguiente;

        Nodo(double dato) {
            this.dato = dato;
        }
    }

    private Nodo cabeza;
    private int tamanio;

    public boolean estaVacia() {
        return cabeza == null;
    }

    public int tamanio() {
        return tamanio;
    }

    // Insertar al final
    public void insertarFinal(double valor) {
        Nodo nuevo = new Nodo(valor);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamanio++;
    }

    // Insertar al inicio
    public void insertarInicio(double valor) {
        Nodo nuevo = new Nodo(valor);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        tamanio++;
    }

    // Insertar en una posición (1 = primera). Devuelve false si la posición no es válida
    public boolean insertarEn(int posicion, double valor) {
        if (posicion < 1 || posicion > tamanio + 1) {
            return false;
        }
        if (posicion == 1) {
            insertarInicio(valor);
            return true;
        }
        Nodo anterior = cabeza;
        for (int i = 1; i < posicion - 1; i++) {
            anterior = anterior.siguiente;
        }
        Nodo nuevo = new Nodo(valor);
        nuevo.siguiente = anterior.siguiente;
        anterior.siguiente = nuevo;
        tamanio++;
        return true;
    }

    // Eliminar la primera aparición de un valor. Devuelve false si no existe
    public boolean eliminar(double valor) {
        if (cabeza == null) {
            return false;
        }
        if (cabeza.dato == valor) {
            cabeza = cabeza.siguiente;
            tamanio--;
            return true;
        }
        Nodo actual = cabeza;
        while (actual.siguiente != null) {
            if (actual.siguiente.dato == valor) {
                actual.siguiente = actual.siguiente.siguiente;
                tamanio--;
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    // Buscar: posición (1 = primera) o -1 si no existe
    public int buscar(double valor) {
        Nodo actual = cabeza;
        int posicion = 1;
        while (actual != null) {
            if (actual.dato == valor) {
                return posicion;
            }
            actual = actual.siguiente;
            posicion++;
        }
        return -1;
    }

    // Elementos de la cabeza hacia el final, para mostrarlos en pantalla
    public double[] elementos() {
        double[] resultado = new double[tamanio];
        Nodo actual = cabeza;
        int i = 0;
        while (actual != null) {
            resultado[i++] = actual.dato;
            actual = actual.siguiente;
        }
        return resultado;
    }
}