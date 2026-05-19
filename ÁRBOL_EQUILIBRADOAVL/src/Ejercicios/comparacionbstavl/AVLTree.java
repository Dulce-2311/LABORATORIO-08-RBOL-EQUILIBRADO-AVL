package Ejercicios.comparacionbstavl;

public class AVLTree { // Clase encargada de administrar un árbol AVL balanceado.

    NodoAVL raiz; // Referencia principal al nodo raíz del árbol AVL.

    int altura(NodoAVL nodo) { // Calcula altura del nodo recibido.

        if (nodo == null) { // Verifica si el nodo no existe.

            return 0; // Nodo inexistente tiene altura cero.
        }

        return nodo.altura; // Retorna altura almacenada.
    }

    int balance(NodoAVL nodo) { // Calcula factor de equilibrio AVL.

        if (nodo == null) { // Verifica si el nodo es inexistente.

            return 0; // Nodo nulo se considera balanceado.
        }

        return altura(nodo.derecho) - altura(nodo.izquierdo); // Calcula diferencia de alturas derecha e izquierda.
    }

    void actualizarAltura(NodoAVL nodo) { // Recalcula altura real del nodo.

        nodo.altura = 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho)); // La nueva altura depende del subárbol más profundo.
    }

    NodoAVL rotarIzquierda(NodoAVL x) { // Ejecuta rotación simple izquierda.

        NodoAVL y = x.derecho; // El hijo derecho asciende como nueva raíz.

        NodoAVL temp = y.izquierdo; // Guarda temporalmente el subárbol izquierdo.

        y.izquierdo = x; // El nodo original baja hacia la izquierda.

        x.derecho = temp; // Reconecta el subárbol temporal.

        actualizarAltura(x); // Actualiza altura del nodo descendido.

        actualizarAltura(y); // Actualiza altura de la nueva raíz.

        return y; // Retorna nueva raíz balanceada.
    }

    NodoAVL rotarDerecha(NodoAVL y) { // Ejecuta rotación simple derecha.

        NodoAVL x = y.izquierdo; // El hijo izquierdo asciende como nueva raíz.

        NodoAVL temp = x.derecho; // Guarda temporalmente el subárbol derecho.

        x.derecho = y; // El nodo original desciende hacia la derecha.

        y.izquierdo = temp; // Reconecta el subárbol temporal.

        actualizarAltura(y); // Recalcula altura del nodo descendido.

        actualizarAltura(x); // Recalcula altura del nodo ascendido.

        return x; // Retorna nueva raíz balanceada.
    }

    void insertar(int dato) { // Método público de inserción AVL.

        raiz = insertarRecursivo(raiz, dato); // Inicia inserción desde la raíz.
    }

    NodoAVL insertarRecursivo(NodoAVL nodo, int dato) { // Inserta y balancea automáticamente.

        if (nodo == null) { // Verifica si existe espacio vacío.

            return new NodoAVL(dato); // Crea nuevo nodo AVL.
        }

        if (dato < nodo.dato) { // Evalúa inserción por izquierda.

            nodo.izquierdo = insertarRecursivo(nodo.izquierdo, dato); // Inserta recursivamente por izquierda.
        }

        else if (dato > nodo.dato) { // Evalúa inserción por derecha.

            nodo.derecho = insertarRecursivo(nodo.derecho, dato); // Inserta recursivamente por derecha.
        }

        actualizarAltura(nodo); // Actualiza altura luego de insertar.

        int bf = balance(nodo); // Calcula factor de equilibrio AVL.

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

    void inorden() { // Método público del recorrido inorden.

        inordenRecursivo(raiz); // Inicia recorrido desde la raíz.

        System.out.println(); // Salto de línea decorativo.
    }

    void inordenRecursivo(NodoAVL nodo) { // Recorre AVL en orden ascendente.

        if (nodo != null) { // Comprueba existencia del nodo.

            inordenRecursivo(nodo.izquierdo); // Recorre izquierda.

            System.out.print(nodo.dato + " "); // Imprime valor actual.

            inordenRecursivo(nodo.derecho); // Recorre derecha.
        }
    }

    boolean buscar(int dato) { // Método público de búsqueda AVL.

        return buscarRecursivo(raiz, dato); // Inicia búsqueda desde la raíz.
    }

    boolean buscarRecursivo(NodoAVL nodo, int dato) { // Realiza búsqueda recursiva.

        if (nodo == null) { // Comprueba si el nodo existe.

            return false; // El dato no existe.
        }

        if (dato == nodo.dato) { // Verifica coincidencia exacta.

            return true; // El dato sí existe.
        }

        if (dato < nodo.dato) { // Decide búsqueda por izquierda.

            return buscarRecursivo(nodo.izquierdo, dato); // Continúa búsqueda izquierda.
        }

        return buscarRecursivo(nodo.derecho, dato); // Continúa búsqueda derecha.
    }
}