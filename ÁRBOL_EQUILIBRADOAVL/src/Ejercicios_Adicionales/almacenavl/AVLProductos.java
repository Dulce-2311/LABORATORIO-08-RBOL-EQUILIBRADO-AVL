package Ejercicios_Adicionales.almacenavl;

public class AVLProductos { // Clase encargada de administrar todos los productos mediante un árbol AVL.

    NodoAVL raiz; // Referencia principal hacia la raíz del árbol AVL.

    int altura(NodoAVL nodo) { // Método encargado de obtener la altura de un nodo.

        if (nodo == null) { // Verifica si el nodo no existe.

            return 0; // Un nodo nulo posee altura cero.
        }

        return nodo.altura; // Retorna la altura almacenada en el nodo.
    }

    int balance(NodoAVL nodo) { // Método encargado de calcular el factor de equilibrio AVL.

        if (nodo == null) { // Verifica si el nodo no existe.

            return 0; // Un nodo vacío se considera balanceado.
        }

        return altura(nodo.derecho) - altura(nodo.izquierdo); // Calcula diferencia entre alturas derecha e izquierda.
    }

    void actualizarAltura(NodoAVL nodo) { // Método encargado de recalcular la altura real del nodo.

        nodo.altura = 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho)); // Calcula la nueva altura usando el subárbol más profundo.
    }

    NodoAVL rotarIzquierda(NodoAVL x) { // Ejecuta una rotación simple izquierda.

        System.out.println("Rotación Izquierda aplicada sobre: " + x.codigo); // Muestra la rotación aplicada.

        NodoAVL y = x.derecho; // El hijo derecho asciende como nueva raíz.

        NodoAVL temp = y.izquierdo; // Guarda temporalmente el subárbol izquierdo.

        y.izquierdo = x; // El nodo original pasa a ser hijo izquierdo.

        x.derecho = temp; // Reconecta el subárbol temporal.

        actualizarAltura(x); // Actualiza altura del nodo descendido.

        actualizarAltura(y); // Actualiza altura de la nueva raíz.

        return y; // Retorna la nueva raíz balanceada.
    }

    NodoAVL rotarDerecha(NodoAVL y) { // Ejecuta una rotación simple derecha.

        System.out.println("Rotación Derecha aplicada sobre: " + y.codigo); // Muestra la rotación aplicada.

        NodoAVL x = y.izquierdo; // El hijo izquierdo asciende como nueva raíz.

        NodoAVL temp = x.derecho; // Guarda temporalmente el subárbol derecho.

        x.derecho = y; // El nodo original pasa a ser hijo derecho.

        y.izquierdo = temp; // Reconecta el subárbol temporal.

        actualizarAltura(y); // Actualiza altura del nodo descendido.

        actualizarAltura(x); // Actualiza altura del nodo ascendido.

        return x; // Retorna la nueva raíz balanceada.
    }

    public void insertar(int codigo) { // Método público encargado de insertar productos.

        raiz = insertarRecursivo(raiz, codigo); // Inicia inserción recursiva desde la raíz.
    }

    NodoAVL insertarRecursivo(NodoAVL nodo, int codigo) { // Inserta elementos respetando reglas BST y AVL.

        if (nodo == null) { // Verifica si existe una posición vacía.

            return new NodoAVL(codigo); // Crea y retorna un nuevo nodo AVL.
        }

        if (codigo < nodo.codigo) { // Comprueba si el código es menor.

            nodo.izquierdo = insertarRecursivo(nodo.izquierdo, codigo); // Inserta sobre el subárbol izquierdo.
        }

        else if (codigo > nodo.codigo) { // Comprueba si el código es mayor.

            nodo.derecho = insertarRecursivo(nodo.derecho, codigo); // Inserta sobre el subárbol derecho.
        }

        actualizarAltura(nodo); // Recalcula altura tras insertar.

        int bf = balance(nodo); // Obtiene factor de equilibrio AVL.

        if (bf < -1 && codigo < nodo.izquierdo.codigo) { // Detecta caso Izquierda-Izquierda.

            return rotarDerecha(nodo); // Corrige usando rotación derecha.
        }

        if (bf > 1 && codigo > nodo.derecho.codigo) { // Detecta caso Derecha-Derecha.

            return rotarIzquierda(nodo); // Corrige usando rotación izquierda.
        }

        if (bf < -1 && codigo > nodo.izquierdo.codigo) { // Detecta caso Izquierda-Derecha.

            nodo.izquierdo = rotarIzquierda(nodo.izquierdo); // Primera rotación izquierda.

            return rotarDerecha(nodo); // Segunda rotación derecha.
        }

        if (bf > 1 && codigo < nodo.derecho.codigo) { // Detecta caso Derecha-Izquierda.

            nodo.derecho = rotarDerecha(nodo.derecho); // Primera rotación derecha.

            return rotarIzquierda(nodo); // Segunda rotación izquierda.
        }

        return nodo; // Retorna nodo balanceado.
    }

    public boolean buscar(int codigo) { // Método público encargado de buscar productos.

        return buscarRecursivo(raiz, codigo); // Inicia búsqueda desde la raíz.
    }

    boolean buscarRecursivo(NodoAVL nodo, int codigo) { // Busca elementos recursivamente dentro del AVL.

        if (nodo == null) { // Verifica si el nodo no existe.

            return false; // Retorna falso porque el producto no fue encontrado.
        }

        if (codigo == nodo.codigo) { // Comprueba si el código coincide.

            return true; // Retorna verdadero porque el producto existe.
        }

        if (codigo < nodo.codigo) { // Comprueba si el código es menor.

            return buscarRecursivo(nodo.izquierdo, codigo); // Continúa búsqueda sobre izquierda.
        }

        return buscarRecursivo(nodo.derecho, codigo); // Continúa búsqueda sobre derecha.
    }

    public void inorden() { // Método público encargado del recorrido inorder.

        inordenRecursivo(raiz); // Inicia recorrido desde la raíz.

        System.out.println(); // Salto decorativo.
    }

    void inordenRecursivo(NodoAVL nodo) { // Recorre el árbol en orden ascendente.

        if (nodo != null) { // Verifica existencia del nodo.

            inordenRecursivo(nodo.izquierdo); // Recorre izquierda.

            System.out.print(nodo.codigo + " "); // Muestra código actual.

            inordenRecursivo(nodo.derecho); // Recorre derecha.
        }
    }
}