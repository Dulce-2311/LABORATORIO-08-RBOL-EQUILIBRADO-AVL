package Ejercicios.rotacionesavl;

public class TestRotacionesAVL { // Clase principal encargada de ejecutar pruebas de inserción y eliminación AVL.

    public static void main(String[] args) { // Punto inicial de ejecución del programa Java.

        AVLTree arbol = new AVLTree(); // Crea una nueva instancia del árbol AVL.

        int[] inserciones = {30, 20, 10, 40, 50, 25, 35}; // Secuencia que provocará diferentes tipos de rotaciones.

        System.out.println("========== INSERCIONES AVL =========="); // Encabezado de inserciones.

        for (int dato : inserciones) { // Recorre todos los elementos del arreglo.

            System.out.println("\nInsertando: " + dato); // Muestra el elemento actual a insertar.

            arbol.insertar(dato); // Inserta el elemento aplicando balance AVL automático.

            System.out.print("Preorden actual: "); // Texto descriptivo del recorrido preorden.

            arbol.preorden(); // Muestra estructura actual del AVL.
        }

        System.out.println("\n========== ELIMINACIONES AVL =========="); // Encabezado de eliminaciones.

        int[] eliminaciones = {50, 40, 30}; // Secuencia de eliminaciones que provocará nuevas rotaciones.

        for (int dato : eliminaciones) { // Recorre los elementos a eliminar.

            System.out.println("\nEliminando: " + dato); // Muestra el nodo actual que será eliminado.

            arbol.eliminar(dato); // Elimina el nodo aplicando balance AVL automático.

            System.out.print("Preorden actual: "); // Texto descriptivo del estado actual del árbol.

            arbol.preorden(); // Muestra la estructura AVL tras la eliminación.
        }

        System.out.println("\n========== RECORRIDO FINAL =========="); // Encabezado final.

        System.out.print("Inorden final: "); // Texto descriptivo del inorder final.

        arbol.inorden(); // Muestra recorrido inorder final balanceado.
    }
}