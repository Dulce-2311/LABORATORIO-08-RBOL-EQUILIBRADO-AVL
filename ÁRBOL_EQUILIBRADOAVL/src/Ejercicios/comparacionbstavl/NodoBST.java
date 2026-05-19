package Ejercicios.comparacionbstavl;


public class NodoBST { // Clase utilizada para representar cada nodo individual del árbol BST.

    int dato; // Almacena el valor entero contenido dentro del nodo.

    NodoBST izquierdo; // Referencia al hijo izquierdo donde se almacenan valores menores.

    NodoBST derecho; // Referencia al hijo derecho donde se almacenan valores mayores.

    public NodoBST(int dato) { // Constructor encargado de inicializar el nodo BST.

        this.dato = dato; // Asigna el valor recibido al nodo recién creado.

        this.izquierdo = null; // Inicializa el hijo izquierdo vacío.

        this.derecho = null; // Inicializa el hijo derecho vacío.
    }
}