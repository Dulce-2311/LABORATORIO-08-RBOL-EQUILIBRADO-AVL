package Ejercicios_Adicionales.almacenavl;

public class MainProductos { // Clase principal encargada de ejecutar el sistema AVL del almacén.

    public static void main(String[] args) { // Punto inicial de ejecución del programa Java.

        AVLProductos almacen = new AVLProductos(); // Crea una nueva instancia del árbol AVL.

        int[] productos = {30, 20, 10, 40, 50, 25}; // Secuencia que provocará diferentes rotaciones AVL.

        System.out.println("========== REGISTRO DE PRODUCTOS =========="); // Encabezado principal.

        for (int codigo : productos) { // Recorre todos los códigos del arreglo.

            System.out.println("\nInsertando producto: " + codigo); // Muestra el producto actual.

            almacen.insertar(codigo); // Inserta el producto dentro del árbol AVL.

            System.out.print("Productos ordenados: "); // Texto descriptivo del recorrido inorder.

            almacen.inorden(); // Muestra productos ordenados automáticamente.
        }

        System.out.println("\n========== BUSQUEDA DE PRODUCTOS =========="); // Encabezado de búsquedas.

        int buscar = 25; // Código que será buscado dentro del árbol.

        if (almacen.buscar(buscar)) { // Verifica si el producto existe.

            System.out.println("Producto " + buscar + " encontrado."); // Muestra mensaje de éxito.
        }

        else { // Se ejecuta si el producto no existe.

            System.out.println("Producto " + buscar + " no encontrado."); // Muestra mensaje de error.
        }
    }
}