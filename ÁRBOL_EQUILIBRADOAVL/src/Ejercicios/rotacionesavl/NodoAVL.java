package Ejercicios.rotacionesavl;

public class NodoAVL { // Clase utilizada para representar cada nodo individual del árbol AVL.

    int dato; // Almacena el valor entero contenido dentro del nodo.

    int altura; // Guarda la altura necesaria para calcular el balance AVL.

    NodoAVL izquierdo; // Referencia hacia el hijo izquierdo del nodo actual.

    NodoAVL derecho; // Referencia hacia el hijo derecho del nodo actual.

    public NodoAVL(int dato) { // Constructor encargado de inicializar un nuevo nodo AVL.

        this.dato = dato; // Asigna el valor recibido al atributo dato.

        this.altura = 1; // Todo nodo nuevo inicia con altura uno.

        this.izquierdo = null; // Inicializa el hijo izquierdo vacío.

        this.derecho = null; // Inicializa el hijo derecho vacío.
    }
}