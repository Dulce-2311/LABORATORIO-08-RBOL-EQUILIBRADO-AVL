package Ejercicios.comparacionbstavl;

public class NodoAVL { // Clase que representa nodos especializados para AVL.

    int dato; // Valor almacenado dentro del nodo.

    int altura; // Altura necesaria para calcular balance AVL.

    NodoAVL izquierdo; // Referencia al hijo izquierdo.

    NodoAVL derecho; // Referencia al hijo derecho.

    public NodoAVL(int dato) { // Constructor del nodo AVL.

        this.dato = dato; // Asigna el valor recibido.

        this.altura = 1; // Todo nodo nuevo inicia con altura uno.

        this.izquierdo = null; // Inicializa hijo izquierdo vacío.

        this.derecho = null; // Inicializa hijo derecho vacío.
    }
}