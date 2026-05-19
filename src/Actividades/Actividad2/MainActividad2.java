package Actividades.Actividad2;

public class MainActividad2 {

    public static void main(String[] args) {

        ArbolAVL arbol = new ArbolAVL();

        // insertamos el árbol de la figura
        int[] datos = {
                33, 20, 45, 12, 26, 41, 56,
                6, 15, 24, 35, 44, 48, 59,
                17, 38, 46, 53, 65, 50
        };

        for (int dato : datos) {
            arbol.insertar(dato);
        }

        System.out.println("ÁRBOL INICIAL");
        arbol.mostrarArbol();

        int[] eliminar = {12, 33, 46, 59, 45, 56};

        for (int x : eliminar) {

            System.out.println("\n========================");
            System.out.println("Eliminando: " + x);
            System.out.println("========================");

            arbol.eliminar(x);

            arbol.mostrarArbol();
        }
    }
}