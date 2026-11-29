/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package queues;



/**
 * Clase Cola
 * Implementa una cola (FIFO: primero en entrar, primero en salir)
 * usando nodos enlazados. Se manejan dos referencias:
 * frente (por donde salen los elementos) y fin (por donde entran).
 *
 * @author Lenovo
 */
public class Cola {

    private NodoCola frente;
    private NodoCola fin;
    private int tamanio;

    /**
     * Constructor que crea una cola vacía.
     */
    public Cola() {
        frente = null;
        fin = null;
        tamanio = 0;
    }

    /**
     * Verifica si la cola está vacía.
     *
     * @return true si no hay elementos, false en caso contrario
     */
    public boolean estaVacia() {
        if (frente == null) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Obtiene el número de elementos de la cola.
     *
     * @return tamaño de la cola
     */
    public int getTamanio() {
        return tamanio;
    }

    /**
     * Inserta un elemento al final de la cola (enqueue).
     *
     * @param x dato que se va a encolar
     */
    public void encolar(int x) {
        //creamos el nuevo nodo, apunta a null
        NodoCola nuevo = new NodoCola(x);
        //validamos si la cola esta vacia
        if (estaVacia()) {
            //primer elemento: es a la vez frente y fin
            frente = nuevo;
        } else {
            //se engancha despues del ultimo nodo actual
            fin.setSiguiente(nuevo);
        }
        //el nuevo nodo pasa a ser el fin de la cola
        fin = nuevo;
        tamanio++;
    }

    /**
     * Elimina y devuelve el elemento del frente de la cola (dequeue).
     *
     * @return dato que estaba al frente
     * @throws IllegalStateException si la cola está vacía
     */
    public int desencolar() {
        //validamos si la cola esta vacia
        if (estaVacia()) {
            throw new IllegalStateException("No se puede desencolar, la cola esta vacia");
        }
        //guardamos el dato antes de quitar el frente
        int datoEliminado = frente.getDato();
        //el segundo elemento pasa a ser el nuevo frente
        frente = frente.getSiguiente();
        //si la cola quedo vacia tambien se limpia el fin
        if (frente == null) {
            fin = null;
        }
        tamanio--;
        return datoEliminado;
    }

    /**
     * Devuelve el elemento del frente sin eliminarlo (peek).
     *
     * @return dato que está al frente
     * @throws IllegalStateException si la cola está vacía
     */
    public int verFrente() {
        if (estaVacia()) {
            throw new IllegalStateException("No hay frente, la cola esta vacia");
        }
        return frente.getDato();
    }

    /**
     * Devuelve la cola como texto, del frente hacia el fin.
     *
     * @return representación de la cola
     */
    @Override
    public String toString() {
        String res = "FRENTE -> ";
        NodoCola aux = frente;
        while (aux != null) {
            res += "[" + aux.getDato() + "]->";
            aux = aux.getSiguiente();
        }
        res = res + "null";
        return res;
    }
}
