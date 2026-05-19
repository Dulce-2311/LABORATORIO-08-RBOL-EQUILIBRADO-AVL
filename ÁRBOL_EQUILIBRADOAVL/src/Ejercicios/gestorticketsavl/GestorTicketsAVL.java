package Ejercicios.gestorticketsavl;
 
public class GestorTicketsAVL { // Clase principal encargada de ejecutar todas las pruebas del ejercicio.

    public static void main(String[] args) { // Punto inicial de ejecución del programa Java.

        AVLTree arbol = new AVLTree(); // Se crea una nueva instancia del árbol AVL que administrará los tickets.

        int[] tickets = {30, 10, 20, 40, 50, 25}; // Arreglo con los tickets solicitados por el ejercicio para inserción.

        System.out.println("========== INSERCIONES AVL =========="); // Muestra un título para separar visualmente la sección de inserciones.

        for (int ticket : tickets) { // Recorre uno por uno todos los tickets almacenados en el arreglo.

            System.out.println("\nInsertando ticket: " + ticket); // Informa cuál ticket será insertado en esta iteración.

            arbol.insertar(ticket); // Inserta el ticket dentro del árbol AVL aplicando balance automático.

            arbol.mostrarArbol(); // Imprime la estructura actual del árbol después de la inserción.
        }

        System.out.println("\n========== RECORRIDO INORDEN =========="); // Muestra el encabezado del recorrido inorden.

        arbol.inorden(); // Ejecuta el recorrido inorden para visualizar los tickets ordenados.

        System.out.println("\n========== BUSQUEDAS =========="); // Encabezado para la sección de búsquedas.

        System.out.println("¿Existe ticket 20?: " + arbol.buscar(20)); // Busca el ticket 20 y muestra el resultado booleano.

        System.out.println("¿Existe ticket 60?: " + arbol.buscar(60)); // Busca el ticket 60 y muestra si existe o no.
    }
}
