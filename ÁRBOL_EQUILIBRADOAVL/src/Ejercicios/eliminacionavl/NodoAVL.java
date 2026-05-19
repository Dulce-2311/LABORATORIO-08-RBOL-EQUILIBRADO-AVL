package Ejercicios.eliminacionavl;

public class NodoAVL { // Clase utilizada para representar cada nodo individual del árbol AVL.

    int dato; // Almacena el valor entero contenido dentro del nodo.

    int altura; // Guarda la altura del nodo necesaria para calcular balances AVL.

    NodoAVL izquierdo; // Referencia hacia el hijo izquierdo del nodo actual.

    NodoAVL derecho; // Referencia hacia el hijo derecho del nodo actual.

    public NodoAVL(int dato) { // Constructor encargado de inicializar el nodo AVL.

        this.dato = dato; // Asigna el valor recibido al nodo recién creado.

        this.altura = 1; // Todo nodo nuevo inicia con altura uno porque inicialmente no posee hijos.

        this.izquierdo = null; // El hijo izquierdo inicia vacío.

        this.derecho = null; // El hijo derecho inicia vacío.
    }
}