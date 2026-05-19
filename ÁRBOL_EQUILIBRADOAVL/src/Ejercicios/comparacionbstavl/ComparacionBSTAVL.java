package Ejercicios.comparacionbstavl;


public class ComparacionBSTAVL { // Clase principal encargada de ejecutar todas las pruebas comparativas.

    public static void main(String[] args) { // Método principal desde donde inicia el programa.

        BSTree bst = new BSTree(); // Crea instancia del árbol binario de búsqueda tradicional.

        AVLTree avl = new AVLTree(); // Crea instancia del árbol AVL balanceado.

        int[] datos = {10, 20, 30, 40, 50}; // Secuencia ordenada que provocará desbalance en el BST.

        System.out.println("========== INSERCIONES =========="); // Título principal de inserciones.

        for (int dato : datos) { // Recorre todos los datos del arreglo.

            bst.insertar(dato); // Inserta dato en BST tradicional.

            avl.insertar(dato); // Inserta dato en AVL balanceado.
        }

        System.out.println("\n========== RECORRIDO BST =========="); // Encabezado del recorrido BST.

        bst.inorden(); // Ejecuta recorrido inorden del BST.

        System.out.println("Altura BST: " + bst.altura(bst.raiz)); // Muestra altura final del BST.

        System.out.println("\n========== RECORRIDO AVL =========="); // Encabezado del recorrido AVL.

        avl.inorden(); // Ejecuta recorrido inorden del AVL.

        System.out.println("Altura AVL: " + avl.altura(avl.raiz)); // Muestra altura final del AVL.

        System.out.println("\n========== BUSQUEDAS =========="); // Encabezado de búsquedas.

        System.out.println("Buscar 30 en BST: " + bst.buscar(30)); // Busca el valor 30 dentro del BST.

        System.out.println("Buscar 30 en AVL: " + avl.buscar(30)); // Busca el valor 30 dentro del AVL.

        System.out.println("Buscar 100 en BST: " + bst.buscar(100)); // Busca un valor inexistente en BST.

        System.out.println("Buscar 100 en AVL: " + avl.buscar(100)); // Busca un valor inexistente en AVL.
    }
}