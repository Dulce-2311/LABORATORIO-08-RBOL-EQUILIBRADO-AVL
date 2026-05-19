package Ejercicios.comparacionbstavl;


public class BSTree { // Clase encargada de administrar el árbol binario de búsqueda tradicional.

    NodoBST raiz; // Referencia principal al nodo raíz del BST.

    void insertar(int dato) { // Método público utilizado para insertar valores dentro del BST.

        raiz = insertarRecursivo(raiz, dato); // Inicia el proceso recursivo de inserción desde la raíz.
    }

    NodoBST insertarRecursivo(NodoBST nodo, int dato) { // Inserta valores respetando la propiedad BST.

        if (nodo == null) { // Verifica si se encontró una posición vacía.

            return new NodoBST(dato); // Crea y retorna un nuevo nodo con el dato recibido.
        }

        if (dato < nodo.dato) { // Comprueba si el dato es menor que el nodo actual.

            nodo.izquierdo = insertarRecursivo(nodo.izquierdo, dato); // Inserta recursivamente sobre el subárbol izquierdo.
        }

        else if (dato > nodo.dato) { // Comprueba si el dato es mayor que el nodo actual.

            nodo.derecho = insertarRecursivo(nodo.derecho, dato); // Inserta recursivamente sobre el subárbol derecho.
        }

        return nodo; // Retorna el nodo actualizado tras la inserción.
    }

    int altura(NodoBST nodo) { // Método encargado de calcular la altura total del BST.

        if (nodo == null) { // Verifica si el nodo es inexistente.

            return 0; // Un nodo nulo tiene altura cero.
        }

        return 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho)); // Calcula la altura tomando el subárbol más profundo.
    }

    void inorden() { // Método público que inicia el recorrido inorden.

        inordenRecursivo(raiz); // Inicia el recorrido desde la raíz.

        System.out.println(); // Realiza salto de línea para mejorar presentación.
    }

    void inordenRecursivo(NodoBST nodo) { // Recorre el árbol en orden ascendente.

        if (nodo != null) { // Verifica que exista nodo antes de recorrer.

            inordenRecursivo(nodo.izquierdo); // Recorre primero el subárbol izquierdo.

            System.out.print(nodo.dato + " "); // Imprime el valor actual del nodo.

            inordenRecursivo(nodo.derecho); // Recorre finalmente el subárbol derecho.
        }
    }

    boolean buscar(int dato) { // Método público encargado de buscar un dato en el BST.

        return buscarRecursivo(raiz, dato); // Inicia la búsqueda desde la raíz.
    }

    boolean buscarRecursivo(NodoBST nodo, int dato) { // Realiza búsqueda recursiva sobre el árbol.

        if (nodo == null) { // Verifica si se llegó a una rama vacía.

            return false; // El dato no existe dentro del árbol.
        }

        if (dato == nodo.dato) { // Comprueba coincidencia exacta.

            return true; // El dato sí fue encontrado.
        }

        if (dato < nodo.dato) { // Evalúa si debe continuar por izquierda.

            return buscarRecursivo(nodo.izquierdo, dato); // Continúa búsqueda en subárbol izquierdo.
        }

        return buscarRecursivo(nodo.derecho, dato); // Continúa búsqueda en subárbol derecho.
    }
}