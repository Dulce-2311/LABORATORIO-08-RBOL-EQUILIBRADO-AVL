package Actividades.Actividad1;

public class MainActividad1 {

    public static void main(String[] args) {

        ArbolAVL arbol = new ArbolAVL();

        // datos de la actividad
        int[] datos = {
                30, 15, 20, 50, 40, 60, 70,
                10, 25, 45, 55, 65, 75
        };

        // insertamos uno por uno
        for (int dato : datos) {

            System.out.println("\n=================================");
            System.out.println("Insertando: " + dato);
            System.out.println("=================================");

            arbol.insertar(dato);

            // mostramos cómo queda el árbol
            arbol.mostrarArbol();
        }

        System.out.println("\nÁRBOL AVL FINAL:");
        arbol.mostrarArbol();
    }
}