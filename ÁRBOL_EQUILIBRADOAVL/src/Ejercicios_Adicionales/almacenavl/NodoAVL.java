package Ejercicios_Adicionales.almacenavl;

public class NodoAVL { // Clase utilizada para representar cada nodo individual del árbol AVL.

    int codigo; // Almacena el código único del producto.

    int altura; // Guarda la altura del nodo para calcular balances AVL.

    NodoAVL izquierdo; // Referencia hacia el hijo izquierdo.

    NodoAVL derecho; // Referencia hacia el hijo derecho.

    public NodoAVL(int codigo) { // Constructor encargado de inicializar el nodo AVL.

        this.codigo = codigo; // Asigna el código recibido al nodo.

        this.altura = 1; // Todo nodo nuevo inicia con altura uno.

        this.izquierdo = null; // Inicializa el hijo izquierdo vacío.

        this.derecho = null; // Inicializa el hijo derecho vacío.
    }
}