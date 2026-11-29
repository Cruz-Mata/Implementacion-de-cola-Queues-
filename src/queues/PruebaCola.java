package queues;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Clase PruebaCola
 * Clase de prueba que demuestra el orden FIFO de la cola:
 * el primer elemento en entrar es el primero en salir.
 *
 * @author Lenovo
 */
public class PruebaCola {

    /**
     * Método principal donde se realizan las pruebas de la cola.
     *
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        Cola cola = new Cola();

        System.out.println("=== PRUEBA DE COLA (FIFO) ===");
        System.out.println("La cola esta vacia? " + cola.estaVacia());

        //encolamos varios elementos
        System.out.println("\n--- Encolando elementos ---");
        int[] datos = {10, 20, 30, 40, 50};
        for (int i = 0; i < datos.length; i++) {
            cola.encolar(datos[i]);
            System.out.println("Encolado: " + datos[i] + "  ->  " + cola);
        }
        System.out.println("Tamanio: " + cola.getTamanio());
        System.out.println("Elemento al frente: " + cola.verFrente());

        //desencolamos todos: deben salir en el mismo orden que entraron
        System.out.println("\n--- Desencolando elementos ---");
        while (!cola.estaVacia()) {
            int dato = cola.desencolar();
            System.out.println("Atendido: " + dato + "  ->  " + cola);
        }
        System.out.println("Tamanio: " + cola.getTamanio());
        System.out.println("La cola esta vacia? " + cola.estaVacia());

        //probamos el manejo de excepciones con la cola vacia
        System.out.println("\n--- Prueba con cola vacia ---");
        try {
            cola.desencolar();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            cola.verFrente();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        //la cola se puede volver a usar despues de vaciarse
        System.out.println("\n--- Reutilizando la cola ---");
        cola.encolar(7);
        cola.encolar(8);
        System.out.println(cola);
        System.out.println("Sale primero: " + cola.desencolar());
        System.out.println(cola);
    }
}
