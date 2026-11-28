package com.nangusesystems.estructuraslinealesfx.funciones;

public class Colas {
    private final double[] datos;
    private int frente;   // posición del primero que sale
    private int fin;      // posición donde entrará el siguiente
    private int cantidad; // cuántos elementos hay

    public Colas(int capacidad) {
        datos = new double[capacidad];
        frente = 0;
        fin = 0;
        cantidad = 0;
    }

    public boolean estaVacia() {
        return cantidad == 0;
    }

    public boolean estaLlena() {
        return cantidad == datos.length;
    }

    // Insertar (enqueue): entra por el final. Devuelve false si está llena
    public boolean encolar(double valor) {
        if (estaLlena()) {
            return false;
        }
        datos[fin] = valor;
        fin = (fin + 1) % datos.length; // da la vuelta al arreglo (circular)
        cantidad++;
        return true;
    }

    // Eliminar (dequeue): sale por el frente. Devuelve null si está vacía
    public Double desencolar() {
        if (estaVacia()) {
            return null;
        }
        double valor = datos[frente];
        frente = (frente + 1) % datos.length;
        cantidad--;
        return valor;
    }

    // Buscar: posición contando desde el frente (1 = el primero en salir), o -1 si no existe
    public int buscar(double valor) {
        for (int i = 0; i < cantidad; i++) {
            if (datos[(frente + i) % datos.length] == valor) {
                return i + 1;
            }
        }
        return -1;
    }

    // Elementos del frente hacia el final, para mostrarlos en pantalla
    public double[] elementos() {
        double[] resultado = new double[cantidad];
        for (int i = 0; i < cantidad; i++) {
            resultado[i] = datos[(frente + i) % datos.length];
        }
        return resultado;
    }
}