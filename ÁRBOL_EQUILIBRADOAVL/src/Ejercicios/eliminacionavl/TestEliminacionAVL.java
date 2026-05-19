package Ejercicios.eliminacionavl;


public class TestEliminacionAVL { // Clase principal encargada de ejecutar pruebas de eliminación AVL.

    public static void main(String[] args) { // Punto inicial de ejecución del programa.

        AVLTree arbol = new AVLTree(); // Se crea una nueva instancia del árbol AVL.

        int[] datos = {50, 30, 70, 20, 40, 60, 80, 10, 25}; // Datos iniciales que formarán el árbol AVL.

        System.out.println("========== INSERCIONES =========="); // Encabezado de inserciones.

        for (int dato : datos) { // Recorre todos los datos del arreglo.

            arbol.insertar(dato); // Inserta cada dato dentro del AVL.
        }

        System.out.print("Recorrido inorden inicial: "); // Texto descriptivo del recorrido inicial.

        arbol.inorden(); // Muestra el árbol ordenado.

        int[] eliminar = {10, 30, 70}; // Datos que serán eliminados del árbol AVL.

        System.out.println("\n========== ELIMINACIONES =========="); // Encabezado de eliminaciones.

        for (int dato : eliminar) { // Recorre todos los elementos a eliminar.

            System.out.println("\nEliminando: " + dato); // Muestra el dato actual a eliminar.

            arbol.eliminar(dato); // Ejecuta la eliminación AVL.

            System.out.print("Inorden actual: "); // Texto descriptivo del recorrido actualizado.

            arbol.inorden(); // Muestra el estado actual del árbol tras la eliminación.
        }
    }
}