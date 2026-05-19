package Ejercicios.recorridoporamplitudrecursivo;

public class Nodo { // Clase utilizada para representar cada nodo individual del árbol binario.

    int dato; // Almacena el valor entero contenido dentro del nodo.

    Nodo izquierdo; // Referencia hacia el hijo izquierdo del nodo actual.

    Nodo derecho; // Referencia hacia el hijo derecho del nodo actual.

    public Nodo(int dato) { // Constructor encargado de inicializar un nuevo nodo del árbol.

        this.dato = dato; // Asigna el valor recibido al atributo dato del nodo.

        this.izquierdo = null; // Inicializa el hijo izquierdo vacío.

        this.derecho = null; // Inicializa el hijo derecho vacío.
    }
}