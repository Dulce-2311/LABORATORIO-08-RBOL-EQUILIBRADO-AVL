package Ejercicios_Adicionales.clinicaturnos;


public class NodoAVL { // Clase que representa cada nodo individual del árbol AVL.

    int turno; // Variable que almacena el número de turno del paciente.

    int altura; // Guarda la altura del nodo para calcular balances AVL.

    NodoAVL izquierdo; // Referencia hacia el hijo izquierdo del nodo.

    NodoAVL derecho; // Referencia hacia el hijo derecho del nodo.

    public NodoAVL(int turno) { // Constructor encargado de crear un nuevo nodo AVL.

        this.turno = turno; // Asigna el número de turno recibido al nodo actual.

        this.altura = 1; // Todo nodo nuevo inicia con altura uno dentro del AVL.

        this.izquierdo = null; // Inicializa el hijo izquierdo vacío.

        this.derecho = null; // Inicializa el hijo derecho vacío.
    }
}