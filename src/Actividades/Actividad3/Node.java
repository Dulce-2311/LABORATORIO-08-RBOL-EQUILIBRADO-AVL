package Actividades.Actividad3;

public class Node<E> {

    protected E data;

    protected Node<E> left;
    protected Node<E> right;

    public Node(E data) {

        this.data = data;

        left = null;
        right = null;
    }

    @Override
    public String toString() {

        return data.toString();
    }
}