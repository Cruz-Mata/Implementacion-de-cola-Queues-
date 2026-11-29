/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package queues;


public class NodoCola {

/**
 * Clase NodoCola
 * Representa cada uno de los elementos (nodos) que forman la cola.
 * Cada nodo guarda un dato y la referencia al siguiente nodo.
 *
 * @author Lenovo
 */

    private int dato;
    private NodoCola siguiente;

    /**
     * Constructor que crea un nodo con un dato y sin siguiente (apunta a null).
     *
     * @param x dato que se guardará en el nodo
     */
    public NodoCola(int x) {
        dato = x;
        siguiente = null;
    }

    /**
     * Constructor que crea un nodo con un dato y una referencia al siguiente nodo.
     *
     * @param x   dato que se guardará en el nodo
     * @param sig nodo siguiente
     */
    public NodoCola(int x, NodoCola sig) {
        dato = x;
        siguiente = sig;
    }

    public void setDato(int x) {
        dato = x;
    }

    public int getDato() {
        return dato;
    }

    public void setSiguiente(NodoCola sig) {
        siguiente = sig;
    }

    public NodoCola getSiguiente() {
        return siguiente;
    }
}

