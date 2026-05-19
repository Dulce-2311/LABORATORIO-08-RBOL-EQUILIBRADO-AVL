package Ejercicios.recorridoporamplitudrecursivo;

public class TestAmplitudRecursiva { // Clase principal encargada de ejecutar las pruebas del recorrido por amplitud recursivo.

    public static void main(String[] args) { // Punto inicial de ejecución del programa Java.

        ArbolBinario arbol = new ArbolBinario(); // Crea una nueva instancia del árbol binario.

        int[] datos = {50, 30, 70, 20, 40, 60, 80}; // Arreglo con los datos que serán insertados en el árbol.

        System.out.println("========== INSERCIONES =========="); // Encabezado de la fase de inserción.

        for (int dato : datos) { // Recorre todos los elementos almacenados en el arreglo.

            arbol.insertar(dato); // Inserta cada dato dentro del árbol binario.
        }

        System.out.print("\nRecorrido Inorden: "); // Texto descriptivo del recorrido inorder.

        arbol.inorden(); // Ejecuta el recorrido inorder mostrando los elementos ordenados.

        System.out.println("\n========== RECORRIDO POR AMPLITUD RECURSIVO =========="); // Encabezado principal del recorrido por niveles.

        arbol.recorridoAmplitudRecursivo(); // Ejecuta el recorrido por amplitud utilizando recursividad.
    }
}