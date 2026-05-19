package Actividades.Actividad3;

public class BSTree<E extends Comparable<E>> {

    protected Node<E> root;

    public BSTree() {

        root = null;
    }

    // recorrido inorden
    public void inOrden(Node<E> nodo) {

        if (nodo != null) {

            inOrden(nodo.left);

            System.out.print(nodo.data + " ");

            inOrden(nodo.right);
        }
    }

    public void mostrarInOrden() {

        inOrden(root);

        System.out.println();
    }
}