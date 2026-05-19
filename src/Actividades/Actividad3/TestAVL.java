package Actividades.Actividad3;

public class TestAVL {

    public static void main(String[] args) {

        AVLTree<Integer> avl =
                new AVLTree<>();

        int[] datos = {

                30, 20, 10, // RSR
                40, 50,     // RSL
                25,         // RDR
                45, 47,     // RDL
                5,
                35
        };

        try {

            for (int x : datos) {

                System.out.println(
                        "Insertando: " + x
                );

                avl.insert(x);

                avl.mostrarInOrden();
            }

        } catch (ItemDuplicated e) {

            System.out.println(
                    e.getMessage()
            );
        }
    }
}