package Ejercicios_Adicionales.clinicaturnos;

public class AVLTurnos { // Clase encargada de administrar los turnos mediante un árbol AVL.

    NodoAVL raiz; // Referencia principal hacia la raíz del árbol AVL.

    int altura(NodoAVL nodo) { // Método que obtiene la altura de un nodo.

        if (nodo == null) { // Verifica si el nodo está vacío.

            return 0; // Un nodo nulo tiene altura cero.
        }

        return nodo.altura; // Retorna la altura almacenada en el nodo.
    }

    int balance(NodoAVL nodo) { // Método encargado de calcular el factor de equilibrio AVL.

        if (nodo == null) { // Verifica si el nodo no existe.

            return 0; // Un nodo vacío se considera balanceado.
        }

        return altura(nodo.derecho) - altura(nodo.izquierdo); // Calcula la diferencia entre derecha e izquierda.
    }

    void actualizarAltura(NodoAVL nodo) { // Método encargado de recalcular la altura del nodo.

        nodo.altura = 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho)); // Calcula la nueva altura usando el subárbol más profundo.
    }

    NodoAVL rotarIzquierda(NodoAVL x) { // Método que realiza una rotación simple izquierda.

        System.out.println("Rotación izquierda aplicada sobre: " + x.turno); // Muestra qué nodo fue rotado.

        NodoAVL y = x.derecho; // El hijo derecho asciende como nueva raíz.

        NodoAVL temp = y.izquierdo; // Guarda temporalmente el subárbol izquierdo.

        y.izquierdo = x; // El nodo original pasa a ser hijo izquierdo.

        x.derecho = temp; // Reconecta el subárbol temporal.

        actualizarAltura(x); // Actualiza la altura del nodo descendido.

        actualizarAltura(y); // Actualiza la altura del nuevo nodo raíz.

        return y; // Retorna la nueva raíz balanceada.
    }

    NodoAVL rotarDerecha(NodoAVL y) { // Método que realiza una rotación simple derecha.

        System.out.println("Rotación derecha aplicada sobre: " + y.turno); // Muestra qué nodo fue rotado.

        NodoAVL x = y.izquierdo; // El hijo izquierdo asciende como nueva raíz.

        NodoAVL temp = x.derecho; // Guarda temporalmente el subárbol derecho.

        x.derecho = y; // El nodo original pasa a ser hijo derecho.

        y.izquierdo = temp; // Reconecta el subárbol temporal.

        actualizarAltura(y); // Actualiza la altura del nodo descendido.

        actualizarAltura(x); // Actualiza la altura del nuevo nodo raíz.

        return x; // Retorna la nueva raíz balanceada.
    }

    public void insertar(int turno) { // Método público encargado de insertar turnos.

        raiz = insertarRecursivo(raiz, turno); // Inicia la inserción desde la raíz.
    }

    NodoAVL insertarRecursivo(NodoAVL nodo, int turno) { // Inserta nodos respetando reglas BST y AVL.

        if (nodo == null) { // Verifica si existe una posición vacía.

            return new NodoAVL(turno); // Crea y retorna un nuevo nodo AVL.
        }

        if (turno < nodo.turno) { // Verifica si el turno es menor.

            nodo.izquierdo = insertarRecursivo(nodo.izquierdo, turno); // Inserta sobre el subárbol izquierdo.
        }

        else if (turno > nodo.turno) { // Verifica si el turno es mayor.

            nodo.derecho = insertarRecursivo(nodo.derecho, turno); // Inserta sobre el subárbol derecho.
        }

        actualizarAltura(nodo); // Recalcula la altura después de insertar.

        int bf = balance(nodo); // Obtiene el factor de equilibrio AVL.

        if (bf < -1 && turno < nodo.izquierdo.turno) { // Detecta caso izquierda-izquierda.

            return rotarDerecha(nodo); // Corrige usando rotación derecha.
        }

        if (bf > 1 && turno > nodo.derecho.turno) { // Detecta caso derecha-derecha.

            return rotarIzquierda(nodo); // Corrige usando rotación izquierda.
        }

        if (bf < -1 && turno > nodo.izquierdo.turno) { // Detecta caso izquierda-derecha.

            nodo.izquierdo = rotarIzquierda(nodo.izquierdo); // Primera rotación izquierda.

            return rotarDerecha(nodo); // Segunda rotación derecha.
        }

        if (bf > 1 && turno < nodo.derecho.turno) { // Detecta caso derecha-izquierda.

            nodo.derecho = rotarDerecha(nodo.derecho); // Primera rotación derecha.

            return rotarIzquierda(nodo); // Segunda rotación izquierda.
        }

        return nodo; // Retorna el nodo balanceado.
    }

    public boolean buscar(int turno) { // Método público encargado de buscar turnos.

        return buscarRecursivo(raiz, turno); // Inicia la búsqueda desde la raíz.
    }

    boolean buscarRecursivo(NodoAVL nodo, int turno) { // Busca recursivamente un turno.

        if (nodo == null) { // Verifica si el nodo no existe.

            return false; // El turno no fue encontrado.
        }

        if (turno == nodo.turno) { // Comprueba si el turno coincide.

            return true; // El turno existe en el árbol.
        }

        if (turno < nodo.turno) { // Verifica si debe buscar a la izquierda.

            return buscarRecursivo(nodo.izquierdo, turno); // Continúa búsqueda izquierda.
        }

        return buscarRecursivo(nodo.derecho, turno); // Continúa búsqueda derecha.
    }

    public void inorden() { // Método público encargado del recorrido inorder.

        inordenRecursivo(raiz); // Inicia el recorrido desde la raíz.

        System.out.println(); // Salto de línea decorativo.
    }

    void inordenRecursivo(NodoAVL nodo) { // Recorre el árbol en orden ascendente.

        if (nodo != null) { // Verifica si el nodo existe.

            inordenRecursivo(nodo.izquierdo); // Recorre izquierda.

            System.out.print(nodo.turno + " "); // Muestra el turno actual.

            inordenRecursivo(nodo.derecho); // Recorre derecha.
        }
    }
}