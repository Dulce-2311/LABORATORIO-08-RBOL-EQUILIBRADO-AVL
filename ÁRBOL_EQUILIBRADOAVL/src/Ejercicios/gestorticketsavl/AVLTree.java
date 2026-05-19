package Ejercicios.gestorticketsavl;
 

public class AVLTree { // Clase principal encargada de administrar toda la lógica del árbol AVL.

    NodoAVL raiz; // Referencia principal al nodo raíz del árbol AVL.

    int obtenerAltura(NodoAVL nodo) { // Método utilizado para conocer la altura de cualquier nodo.

        if (nodo == null) { // Verifica si el nodo recibido no existe.

            return 0; // Un nodo nulo tiene altura cero porque no ocupa niveles dentro del árbol.
        }

        return nodo.altura; // Retorna la altura almacenada en el nodo.
    }

    int obtenerBalance(NodoAVL nodo) { // Calcula el factor de equilibrio AVL del nodo recibido.

        if (nodo == null) { // Verifica si el nodo no existe.

            return 0; // Un nodo inexistente se considera balanceado.
        }

        return obtenerAltura(nodo.derecho) - obtenerAltura(nodo.izquierdo); // Calcula la diferencia entre altura derecha e izquierda para detectar desbalances AVL.
    }

    void actualizarAltura(NodoAVL nodo) { // Recalcula la altura real del nodo después de inserciones o eliminaciones.

        nodo.altura = 1 + Math.max(obtenerAltura(nodo.izquierdo), obtenerAltura(nodo.derecho)); // La nueva altura depende del subárbol más profundo más el nivel ocupado por el nodo actual.
    }

    NodoAVL rotarIzquierda(NodoAVL x) { // Ejecuta una rotación simple izquierda para corregir desbalances hacia la derecha.

        NodoAVL y = x.derecho; // El hijo derecho asciende para convertirse en la nueva raíz del subárbol.

        NodoAVL temp = y.izquierdo; // Se almacena temporalmente el subárbol izquierdo de y para no perder referencias.

        y.izquierdo = x; // El nodo original pasa a convertirse en hijo izquierdo de la nueva raíz.

        x.derecho = temp; // El subárbol temporal se reconecta como hijo derecho del nodo original.

        actualizarAltura(x); // Se recalcula la altura del nodo que descendió tras la rotación.

        actualizarAltura(y); // Se recalcula la altura de la nueva raíz del subárbol.

        return y; // Se retorna la nueva raíz resultante después de la rotación AVL.
    }

    NodoAVL rotarDerecha(NodoAVL y) { // Ejecuta una rotación simple derecha para corregir desbalances hacia la izquierda.

        NodoAVL x = y.izquierdo; // El hijo izquierdo asciende para convertirse en nueva raíz del subárbol.

        NodoAVL temp = x.derecho; // Se guarda temporalmente el subárbol derecho para evitar pérdida de enlaces.

        x.derecho = y; // El nodo original pasa a convertirse en hijo derecho de la nueva raíz.

        y.izquierdo = temp; // El subárbol temporal vuelve a enlazarse como hijo izquierdo.

        actualizarAltura(y); // Se actualiza la altura del nodo que descendió.

        actualizarAltura(x); // Se actualiza la altura del nodo que ascendió.

        return x; // Se retorna la nueva raíz balanceada del subárbol.
    }

    void insertar(int dato) { // Método público utilizado para insertar tickets dentro del árbol AVL.

        raiz = insertarRecursivo(raiz, dato); // Inicia el proceso recursivo desde la raíz principal.
    }

    NodoAVL insertarRecursivo(NodoAVL nodo, int dato) { // Inserta un nuevo valor siguiendo reglas BST y luego balancea.

        if (nodo == null) { // Verifica si se encontró una posición vacía para insertar.

            return new NodoAVL(dato); // Crea y retorna un nuevo nodo AVL con el dato recibido.
        }

        if (dato < nodo.dato) { // Verifica si el dato es menor que el valor actual.

            nodo.izquierdo = insertarRecursivo(nodo.izquierdo, dato); // Inserta recursivamente sobre el subárbol izquierdo respetando la propiedad BST.
        }

        else if (dato > nodo.dato) { // Verifica si el dato es mayor que el valor actual.

            nodo.derecho = insertarRecursivo(nodo.derecho, dato); // Inserta recursivamente sobre el subárbol derecho respetando la propiedad BST.
        }

        else { // Se ejecuta si el dato ya existe dentro del árbol.

            return nodo; // Se evita insertar duplicados retornando el mismo nodo.
        }

        actualizarAltura(nodo); // Después de insertar se recalcula la altura real del nodo actual.

        int balance = obtenerBalance(nodo); // Calcula el factor de equilibrio para detectar posibles desbalances AVL.

        if (balance < -1 && dato < nodo.izquierdo.dato) { // Detecta caso Izquierda-Izquierda.

            return rotarDerecha(nodo); // Corrige el desbalance aplicando una rotación simple derecha.
        }

        if (balance > 1 && dato > nodo.derecho.dato) { // Detecta caso Derecha-Derecha.

            return rotarIzquierda(nodo); // Corrige el desbalance aplicando una rotación simple izquierda.
        }

        if (balance < -1 && dato > nodo.izquierdo.dato) { // Detecta caso Izquierda-Derecha.

            nodo.izquierdo = rotarIzquierda(nodo.izquierdo); // Primero corrige el hijo izquierdo mediante rotación izquierda.

            return rotarDerecha(nodo); // Luego corrige el nodo principal con rotación derecha.
        }

        if (balance > 1 && dato < nodo.derecho.dato) { // Detecta caso Derecha-Izquierda.

            nodo.derecho = rotarDerecha(nodo.derecho); // Primero corrige el hijo derecho mediante rotación derecha.

            return rotarIzquierda(nodo); // Luego corrige el nodo principal mediante rotación izquierda.
        }

        return nodo; // Retorna el nodo actualizado y balanceado durante el retorno recursivo.
    }

    boolean buscar(int dato) { // Método público utilizado para verificar si un ticket existe.

        return buscarRecursivo(raiz, dato); // Inicia la búsqueda desde la raíz principal.
    }

    boolean buscarRecursivo(NodoAVL nodo, int dato) { // Busca recursivamente un valor dentro del árbol AVL.

        if (nodo == null) { // Verifica si se alcanzó una rama vacía.

            return false; // Retorna falso porque el dato no fue encontrado.
        }

        if (dato == nodo.dato) { // Comprueba si el dato buscado coincide con el nodo actual.

            return true; // Retorna verdadero indicando que el ticket sí existe.
        }

        if (dato < nodo.dato) { // Verifica si el valor buscado es menor.

            return buscarRecursivo(nodo.izquierdo, dato); // Continúa la búsqueda sobre el subárbol izquierdo.
        }

        return buscarRecursivo(nodo.derecho, dato); // Continúa la búsqueda sobre el subárbol derecho.
    }

    void inorden() { // Método público encargado de mostrar el recorrido inorden.

        inordenRecursivo(raiz); // Inicia el recorrido desde la raíz.

        System.out.println(); // Realiza un salto de línea para mejorar la visualización.
    }

    void inordenRecursivo(NodoAVL nodo) { // Recorre recursivamente el árbol en orden ascendente.

        if (nodo != null) { // Verifica que el nodo exista antes de recorrerlo.

            inordenRecursivo(nodo.izquierdo); // Visita primero el subárbol izquierdo.

            System.out.print(nodo.dato + " "); // Muestra el valor del nodo actual en pantalla.

            inordenRecursivo(nodo.derecho); // Finalmente visita el subárbol derecho.
        }
    }

    void mostrarArbol() { // Método público para imprimir gráficamente el árbol AVL.

        mostrarArbolRecursivo(raiz, "", true); // Inicia la impresión visual desde la raíz.
    }

    void mostrarArbolRecursivo(NodoAVL nodo, String espacio, boolean raizActual) { // Imprime visualmente cada nivel del árbol.

        if (nodo != null) { // Verifica que exista un nodo para mostrar.

            System.out.println(espacio + (raizActual ? "└── " : "├── ") + nodo.dato + "(bf=" + obtenerBalance(nodo) + ")"); // Imprime el nodo junto a su factor de equilibrio AVL.

            mostrarArbolRecursivo(nodo.izquierdo, espacio + "   ", false); // Muestra recursivamente el subárbol izquierdo.

            mostrarArbolRecursivo(nodo.derecho, espacio + "   ", false); // Muestra recursivamente el subárbol derecho.
        }
    }
}