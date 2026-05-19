package Ejercicios_Adicionales.clinicaturnos;

public class MainTurnos { // Clase principal encargada de ejecutar el sistema AVL de turnos.

    public static void main(String[] args) { // Método principal de ejecución.

        AVLTurnos sistema = new AVLTurnos(); // Crea una nueva instancia del árbol AVL.

        int[] turnos = {30, 20, 10, 40, 50, 25}; // Arreglo de turnos que provocará rotaciones AVL.

        System.out.println("===== REGISTRO DE TURNOS ====="); // Encabezado principal.

        for (int turno : turnos) { // Recorre todos los turnos del arreglo.

            System.out.println("\nInsertando turno: " + turno); // Muestra el turno actual.

            sistema.insertar(turno); // Inserta el turno dentro del árbol AVL.

            System.out.print("Turnos ordenados: "); // Texto descriptivo del recorrido inorder.

            sistema.inorden(); // Muestra los turnos ordenados automáticamente.
        }

        System.out.println("\n===== BUSQUEDA DE TURNOS ====="); // Encabezado de búsqueda.

        int buscar = 25; // Turno que será buscado.

        if (sistema.buscar(buscar)) { // Verifica si el turno existe.

            System.out.println("Turno " + buscar + " encontrado."); // Mensaje de éxito.
        }

        else { // Se ejecuta si el turno no existe.

            System.out.println("Turno " + buscar + " no encontrado."); // Mensaje de error.
        }
    }
}