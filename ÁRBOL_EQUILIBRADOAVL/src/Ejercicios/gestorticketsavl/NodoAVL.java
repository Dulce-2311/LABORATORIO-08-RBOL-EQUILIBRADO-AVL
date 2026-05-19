package Ejercicios.gestorticketsavl;


public class NodoAVL { // Declara la clase NodoAVL, utilizada para representar cada nodo individual del árbol AVL.

    int dato; // Almacena el valor entero correspondiente al ticket guardado dentro del nodo.

    int altura; // Guarda la altura actual del nodo para poder calcular factores de equilibrio AVL.

    NodoAVL izquierdo; // Referencia al hijo izquierdo del nodo actual, donde se almacenan valores menores.

    NodoAVL derecho; // Referencia al hijo derecho del nodo actual, donde se almacenan valores mayores.

    public NodoAVL(int dato) { // Constructor encargado de inicializar un nuevo nodo AVL con el valor recibido.

        this.dato = dato; // Asigna el valor recibido al atributo dato del nodo recién creado.

        this.altura = 1; // Todo nodo nuevo inicia con altura 1 porque inicialmente no posee hijos.

        this.izquierdo = null; // El hijo izquierdo inicia vacío debido a que el nodo acaba de crearse.

        this.derecho = null; // El hijo derecho inicia vacío debido a que el nodo acaba de crearse.
    }
}