package Ejercicios.preordenavl;

public class TestPreordenAVL { // Clase principal encargada de ejecutar pruebas del recorrido preorden AVL.

    public static void main(String[] args) { // Punto inicial de ejecución del programa Java.

        AVLTree arbol1 = new AVLTree(); // Crea el primer árbol AVL de prueba.

        AVLTree arbol2 = new AVLTree(); // Crea el segundo árbol AVL de prueba.

        int[] datos1 = {30, 20, 10}; // Secuencia que provocará rotación simple derecha.

        int[] datos2 = {10, 20, 30}; // Secuencia que provocará rotación simple izquierda.

        System.out.println("========== ARBOL AVL 1 =========="); // Encabezado del primer árbol AVL.

        for (int dato : datos1) { // Recorre todos los datos del primer arreglo.

            arbol1.insertar(dato); // Inserta cada dato aplicando balance AVL automático.
        }

        System.out.print("Inorden AVL 1: "); // Texto descriptivo del recorrido inorder.

        arbol1.inorden(); // Ejecuta recorrido inorder del primer AVL.

        System.out.print("Preorden AVL 1: "); // Texto descriptivo del recorrido preorden.

        arbol1.recorridoPreorden(); // Ejecuta recorrido preorden del primer AVL.

        System.out.println("\n========== ARBOL AVL 2 =========="); // Encabezado del segundo árbol AVL.

        for (int dato : datos2) { // Recorre todos los datos del segundo arreglo.

            arbol2.insertar(dato); // Inserta cada dato aplicando balance AVL automático.
        }

        System.out.print("Inorden AVL 2: "); // Texto descriptivo del recorrido inorder.

        arbol2.inorden(); // Ejecuta recorrido inorder del segundo AVL.

        System.out.print("Preorden AVL 2: "); // Texto descriptivo del recorrido preorden.

        arbol2.recorridoPreorden(); // Ejecuta recorrido preorden del segundo AVL.
    }
}