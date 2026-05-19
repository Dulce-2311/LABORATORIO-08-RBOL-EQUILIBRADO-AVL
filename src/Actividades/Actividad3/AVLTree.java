package Actividades.Actividad3;

public class AVLTree<E extends Comparable<E>>
        extends BSTree<E> {

    // indica si la altura cambió
    private boolean height;

    // insertar principal
    public void insert(E x)
            throws ItemDuplicated {

        this.height = false;

        this.root = insert(x, (NodeAVL<E>) this.root);
    }

    // inserción AVL
    protected NodeAVL<E> insert(E x,
                                NodeAVL<E> node)
            throws ItemDuplicated {

        NodeAVL<E> fat = node;

        // si el nodo es null insertamos
        if (node == null) {

            this.height = true;

            System.out.println("Insertando: " + x);

            fat = new NodeAVL<E>(x);
        }

        else {

            int resC = node.data.compareTo(x);

            // evitar repetidos
            if (resC == 0) {

                throw new ItemDuplicated(
                        x + " ya existe en el árbol"
                );
            }

            // insertar derecha
            if (resC < 0) {

                fat.right = insert(
                        x,
                        (NodeAVL<E>) node.right
                );

                // revisar balance
                if (this.height) {

                    switch (fat.bf) {

                        case -1:

                            fat.bf = 0;

                            this.height = false;

                            break;

                        case 0:

                            fat.bf = 1;

                            this.height = true;

                            break;

                        case 1:

                            fat = balanceToLeft(fat);

                            this.height = false;

                            break;
                    }
                }
            }

            // insertar izquierda
            else {

                fat.left = insert(
                        x,
                        (NodeAVL<E>) node.left
                );

                // revisar balance
                if (this.height) {

                    switch (fat.bf) {

                        case 1:

                            fat.bf = 0;

                            this.height = false;

                            break;

                        case 0:

                            fat.bf = -1;

                            this.height = true;

                            break;

                        case -1:

                            fat = balanceToRight(fat);

                            this.height = false;

                            break;
                    }
                }
            }
        }

        return fat;
    }

    // balance hacia izquierda
    // corrige desbalance hacia derecha
    private NodeAVL<E> balanceToLeft(
            NodeAVL<E> node) {

        NodeAVL<E> hijo =
                (NodeAVL<E>) node.right;

        switch (hijo.bf) {

            // caso derecha-derecha
            case 1:

                System.out.println("RSL aplicada");

                node.bf = 0;

                hijo.bf = 0;

                node = rotateSL(node);

                break;

            // caso derecha-izquierda
            case -1:

                System.out.println("RDL aplicada");

                NodeAVL<E> nieto =
                        (NodeAVL<E>) hijo.left;

                switch (nieto.bf) {

                    case -1:

                        node.bf = 0;

                        hijo.bf = 1;

                        break;

                    case 0:

                        node.bf = 0;

                        hijo.bf = 0;

                        break;

                    case 1:

                        node.bf = -1;

                        hijo.bf = 0;

                        break;
                }

                nieto.bf = 0;

                node.right = rotateSR(hijo);

                node = rotateSL(node);
        }

        return node;
    }

    // balance hacia derecha
    // corrige desbalance hacia izquierda
    private NodeAVL<E> balanceToRight(
            NodeAVL<E> node) {

        NodeAVL<E> hijo =
                (NodeAVL<E>) node.left;

        switch (hijo.bf) {

            // caso izquierda-izquierda
            case -1:

                System.out.println("RSR aplicada");

                node.bf = 0;

                hijo.bf = 0;

                node = rotateSR(node);

                break;

            // caso izquierda-derecha
            case 1:

                System.out.println("RDR aplicada");

                NodeAVL<E> nieto =
                        (NodeAVL<E>) hijo.right;

                switch (nieto.bf) {

                    case -1:

                        node.bf = 1;

                        hijo.bf = 0;

                        break;

                    case 0:

                        node.bf = 0;

                        hijo.bf = 0;

                        break;

                    case 1:

                        node.bf = 0;

                        hijo.bf = -1;

                        break;
                }

                nieto.bf = 0;

                node.left = rotateSL(hijo);

                node = rotateSR(node);
        }

        return node;
    }

    // rotación simple izquierda
    private NodeAVL<E> rotateSL(
            NodeAVL<E> node) {

        NodeAVL<E> p =
                (NodeAVL<E>) node.right;

        node.right = p.left;

        p.left = node;

        node = p;

        return node;
    }

    // rotación simple derecha
    private NodeAVL<E> rotateSR(
            NodeAVL<E> node) {

        NodeAVL<E> p =
                (NodeAVL<E>) node.left;

        node.left = p.right;

        p.right = node;

        node = p;

        return node;
    }
}