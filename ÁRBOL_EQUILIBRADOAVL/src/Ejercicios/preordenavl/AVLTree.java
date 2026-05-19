package Ejercicios.preordenavl;

public class AVLTree { // Clase encargada de administrar todas las operaciones del árbol AVL.

    NodoAVL raiz; // Referencia principal al nodo raíz del árbol AVL.

    int altura(NodoAVL nodo) { // Método encargado de obtener la altura de un nodo específico.

        if (nodo == null) { // Verifica si el nodo no existe.

            return 0; // Un nodo nulo posee altura cero.
        }

        return nodo.altura; // Retorna la altura almacenada en el nodo.
    }

    int balance(NodoAVL nodo) { // Calcula el factor de equilibrio AVL.

        if (nodo == null) { // Verifica si el nodo no existe.

            return 0; // Un nodo vacío se considera balanceado.
        }

        return altura(nodo.derecho) - altura(nodo.izquierdo); // Calcula la diferencia entre alturas derecha e izquierda.
    }

    void actualizarAltura(NodoAVL nodo) { // Recalcula la altura real del nodo.

        nodo.altura = 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho)); // Calcula la nueva altura usando el subárbol más profundo.
    }

    NodoAVL rotarIzquierda(NodoAVL x) { // Ejecuta una rotación simple izquierda.

        NodoAVL y = x.derecho; // El hijo derecho asciende como nueva raíz.

        NodoAVL temp = y.izquierdo; // Guarda temporalmente el subárbol izquierdo.

        y.izquierdo = x; // El nodo original desciende hacia la izquierda.

        x.derecho = temp; // Reconecta el subárbol temporal.

        actualizarAltura(x); // Actualiza altura del nodo descendido.

        actualizarAltura(y); // Actualiza altura de la nueva raíz.

        return y; // Retorna la nueva raíz balanceada.
    }

    NodoAVL rotarDerecha(NodoAVL y) { // Ejecuta una rotación simple derecha.

        NodoAVL x = y.izquierdo; // El hijo izquierdo asciende como nueva raíz.

        NodoAVL temp = x.derecho; // Guarda temporalmente el subárbol derecho.

        x.derecho = y; // El nodo original pasa a ser hijo derecho.

        y.izquierdo = temp; // Reconecta el subárbol temporal.

        actualizarAltura(y); // Actualiza altura del nodo descendido.

        actualizarAltura(x); // Actualiza altura del nodo ascendido.

        return x; // Retorna la nueva raíz balanceada.
    }

    public void insertar(int dato) { // Método público encargado de insertar nuevos elementos.

        raiz = insertarRecursivo(raiz, dato); // Inicia inserción recursiva desde la raíz.
    }

    NodoAVL insertarRecursivo(NodoAVL nodo, int dato) { // Inserta elementos respetando reglas BST y AVL.

        if (nodo == null) { // Verifica si existe una posición vacía.

            return new NodoAVL(dato); // Crea y retorna un nuevo nodo AVL.
        }

        if (dato < nodo.dato) { // Comprueba si el dato es menor.

            nodo.izquierdo = insertarRecursivo(nodo.izquierdo, dato); // Inserta recursivamente sobre el subárbol izquierdo.
        }

        else if (dato > nodo.dato) { // Comprueba si el dato es mayor.

            nodo.derecho = insertarRecursivo(nodo.derecho, dato); // Inserta recursivamente sobre el subárbol derecho.
        }

        actualizarAltura(nodo); // Recalcula altura después de insertar.

        int bf = balance(nodo); // Obtiene factor de equilibrio AVL.

        if (bf < -1 && dato < nodo.izquierdo.dato) { // Detecta caso Izquierda-Izquierda.

            return rotarDerecha(nodo); // Corrige usando rotación simple derecha.
        }

        if (bf > 1 && dato > nodo.derecho.dato) { // Detecta caso Derecha-Derecha.

            return rotarIzquierda(nodo); // Corrige usando rotación simple izquierda.
        }

        if (bf < -1 && dato > nodo.izquierdo.dato) { // Detecta caso Izquierda-Derecha.

            nodo.izquierdo = rotarIzquierda(nodo.izquierdo); // Primera rotación izquierda.

            return rotarDerecha(nodo); // Segunda rotación derecha.
        }

        if (bf > 1 && dato < nodo.derecho.dato) { // Detecta caso Derecha-Izquierda.

            nodo.derecho = rotarDerecha(nodo.derecho); // Primera rotación derecha.

            return rotarIzquierda(nodo); // Segunda rotación izquierda.
        }

        return nodo; // Retorna nodo balanceado.
    }

    public void recorridoPreorden() { // Método público encargado de iniciar el recorrido preorden.

        preordenRecursivo(raiz); // Inicia el recorrido desde la raíz principal.

        System.out.println(); // Salto de línea decorativo.
    }

    void preordenRecursivo(NodoAVL nodo) { // Método recursivo encargado de recorrer el árbol en preorden.

        if (nodo != null) { // Verifica que el nodo exista antes de recorrerlo.

            System.out.print(nodo.dato + " "); // Muestra primero el nodo actual siguiendo reglas preorden.

            preordenRecursivo(nodo.izquierdo); // Recorre posteriormente el subárbol izquierdo.

            preordenRecursivo(nodo.derecho); // Recorre finalmente el subárbol derecho.
        }
    }

    public void inorden() { // Método público encargado de ejecutar el recorrido inorder.

        inordenRecursivo(raiz); // Inicia recorrido desde la raíz.

        System.out.println(); // Salto de línea decorativo.
    }

    void inordenRecursivo(NodoAVL nodo) { // Método recursivo utilizado para recorrer el árbol en orden ascendente.

        if (nodo != null) { // Verifica que el nodo exista antes de recorrerlo.

            inordenRecursivo(nodo.izquierdo); // Recorre primero izquierda.

            System.out.print(nodo.dato + " "); // Muestra el nodo actual.

            inordenRecursivo(nodo.derecho); // Recorre finalmente derecha.
        }
    }
}