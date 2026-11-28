package com.nangusesystems.estructuraslinealesfx.funciones;

public class Pilas {
    private final double[] datos;
    private int tope;

    public Pilas(int capacidad) {
        datos = new double[capacidad];
        tope = -1;
    }

    public boolean estaVacia() {
        return tope == -1;
    }

    public boolean estaLlena() {
        return tope == datos.length - 1;
    }

    // Insertar: devuelve false si la pila está llena
    public boolean push(double valor) {
        if (estaLlena()) {
            return false;
        }
        tope++;
        datos[tope] = valor;
        return true;
    }

    // Eliminar: devuelve el valor sacado, o null si está vacía
    public Double pop() {
        if (estaVacia()) {
            return null;
        }
        double valor = datos[tope];
        tope--;
        return valor;
    }

    // Buscar: devuelve la posición contando desde el tope (1 = tope), o -1 si no existe
    public int buscar(double valor) {
        for (int i = tope; i >= 0; i--) {
            if (datos[i] == valor) {
                return tope - i + 1;
            }
        }
        return -1;
    }

    // Elementos del tope hacia la base, para mostrarlos en pantalla
    public double[] elementos() {
        double[] resultado = new double[tope + 1];
        for (int i = tope; i >= 0; i--) {
            resultado[tope - i] = datos[i];
        }
        return resultado;
    }
}