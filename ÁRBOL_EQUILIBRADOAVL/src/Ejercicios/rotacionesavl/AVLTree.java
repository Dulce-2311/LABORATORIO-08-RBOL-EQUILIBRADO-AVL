package Ejercicios.rotacionesavl;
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

        return altura(nodo.derecho) - altura(nodo.izquierdo); // Calcula la diferencia entre altura derecha e izquierda.
    }

    void actualizarAltura(NodoAVL nodo) { // Recalcula la altura real del nodo.

        nodo.altura = 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho)); // Calcula la nueva altura usando el subárbol más profundo.
    }

    NodoAVL rotarIzquierda(NodoAVL x) { // Ejecuta una rotación simple izquierda.

        System.out.println("Rotación Izquierda sobre nodo: " + x.dato); // Muestra la rotación aplicada.

        NodoAVL y = x.derecho; // El hijo derecho asciende como nueva raíz.

        NodoAVL temp = y.izquierdo; // Guarda temporalmente el subárbol izquierdo.

        y.izquierdo = x; // El nodo original pasa a ser hijo izquierdo.

        x.derecho = temp; // Reconecta el subárbol temporal.

        actualizarAltura(x); // Actualiza altura del nodo descendido.

        actualizarAltura(y); // Actualiza altura de la nueva raíz.

        return y; // Retorna la nueva raíz balanceada.
    }

    NodoAVL rotarDerecha(NodoAVL y) { // Ejecuta una rotación simple derecha.

        System.out.println("Rotación Derecha sobre nodo: " + y.dato); // Muestra la rotación aplicada.

        NodoAVL x = y.izquierdo; // El hijo izquierdo asciende como nueva raíz.

        NodoAVL temp = x.derecho; // Guarda temporalmente el subárbol derecho.

        x.derecho = y; // El nodo original desciende hacia la derecha.

        y.izquierdo = temp; // Reconecta el subárbol temporal.

        actualizarAltura(y); // Actualiza altura del nodo descendido.

        actualizarAltura(x); // Actualiza altura del nodo ascendido.

        return x; // Retorna la nueva raíz balanceada.
    }

    public void insertar(int dato) { // Método público encargado de insertar elementos.

        raiz = insertarRecursivo(raiz, dato); // Inicia inserción recursiva desde la raíz.
    }

    NodoAVL insertarRecursivo(NodoAVL nodo, int dato) { // Inserta elementos respetando reglas BST y AVL.

        if (nodo == null) { // Verifica si existe una posición vacía.

            return new NodoAVL(dato); // Crea y retorna un nuevo nodo AVL.
        }

        if (dato < nodo.dato) { // Comprueba si el dato es menor.

            nodo.izquierdo = insertarRecursivo(nodo.izquierdo, dato); // Inserta sobre el subárbol izquierdo.
        }

        else if (dato > nodo.dato) { // Comprueba si el dato es mayor.

            nodo.derecho = insertarRecursivo(nodo.derecho, dato); // Inserta sobre el subárbol derecho.
        }

        actualizarAltura(nodo); // Recalcula altura luego de insertar.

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

    public void eliminar(int dato) { // Método público encargado de eliminar elementos AVL.

        raiz = eliminarRecursivo(raiz, dato); // Inicia eliminación recursiva desde la raíz.
    }

    NodoAVL eliminarRecursivo(NodoAVL nodo, int dato) { // Elimina nodos respetando reglas BST y AVL.

        if (nodo == null) { // Verifica si el nodo no existe.

            return nodo; // Retorna null porque el elemento no fue encontrado.
        }

        if (dato < nodo.dato) { // Comprueba si el dato es menor.

            nodo.izquierdo = eliminarRecursivo(nodo.izquierdo, dato); // Continúa búsqueda sobre izquierda.
        }

        else if (dato > nodo.dato) { // Comprueba si el dato es mayor.

            nodo.derecho = eliminarRecursivo(nodo.derecho, dato); // Continúa búsqueda sobre derecha.
        }

        else { // Se ejecuta cuando el nodo fue encontrado.

            if (nodo.izquierdo == null || nodo.derecho == null) { // Verifica si posee cero o un hijo.

                NodoAVL temp; // Variable auxiliar para almacenar el hijo existente.

                if (nodo.izquierdo != null) { // Comprueba existencia del hijo izquierdo.

                    temp = nodo.izquierdo; // Guarda referencia del hijo izquierdo.
                }

                else { // Se ejecuta si no existe hijo izquierdo.

                    temp = nodo.derecho; // Guarda referencia del hijo derecho.
                }

                if (temp == null) { // Verifica si el nodo era hoja.

                    nodo = null; // Elimina completamente el nodo.
                }

                else { // Se ejecuta si existe un único hijo.

                    nodo = temp; // Reemplaza el nodo eliminado por su hijo.
                }
            }

            else { // Se ejecuta cuando el nodo posee dos hijos.

                NodoAVL sucesor = obtenerMinimo(nodo.derecho); // Obtiene sucesor inorden.

                nodo.dato = sucesor.dato; // Reemplaza dato del nodo eliminado.

                nodo.derecho = eliminarRecursivo(nodo.derecho, sucesor.dato); // Elimina sucesor duplicado.
            }
        }

        if (nodo == null) { // Verifica si el nodo quedó vacío.

            return nodo; // Retorna null inmediatamente.
        }

        actualizarAltura(nodo); // Recalcula altura tras eliminación.

        int bf = balance(nodo); // Obtiene nuevo balance AVL.

        if (bf < -1 && balance(nodo.izquierdo) <= 0) { // Detecta caso Izquierda-Izquierda.

            return rotarDerecha(nodo); // Corrige usando rotación derecha.
        }

        if (bf > 1 && balance(nodo.derecho) >= 0) { // Detecta caso Derecha-Derecha.

            return rotarIzquierda(nodo); // Corrige usando rotación izquierda.
        }

        if (bf < -1 && balance(nodo.izquierdo) > 0) { // Detecta caso Izquierda-Derecha.

            nodo.izquierdo = rotarIzquierda(nodo.izquierdo); // Primera rotación izquierda.

            return rotarDerecha(nodo); // Segunda rotación derecha.
        }

        if (bf > 1 && balance(nodo.derecho) < 0) { // Detecta caso Derecha-Izquierda.

            nodo.derecho = rotarDerecha(nodo.derecho); // Primera rotación derecha.

            return rotarIzquierda(nodo); // Segunda rotación izquierda.
        }

        return nodo; // Retorna nodo balanceado tras eliminación.
    }

    NodoAVL obtenerMinimo(NodoAVL nodo) { // Obtiene el nodo mínimo del subárbol.

        while (nodo.izquierdo != null) { // Recorre continuamente hacia la izquierda.

            nodo = nodo.izquierdo; // Avanza hacia el menor elemento.
        }

        return nodo; // Retorna el nodo mínimo encontrado.
    }

    public void inorden() { // Método público encargado del recorrido inorder.

        inordenRecursivo(raiz); // Inicia recorrido desde la raíz.

        System.out.println(); // Salto de línea decorativo.
    }

    void inordenRecursivo(NodoAVL nodo) { // Recorre el árbol en orden ascendente.

        if (nodo != null) { // Verifica que el nodo exista.

            inordenRecursivo(nodo.izquierdo); // Recorre izquierda.

            System.out.print(nodo.dato + " "); // Muestra nodo actual.

            inordenRecursivo(nodo.derecho); // Recorre derecha.
        }
    }

    public void preorden() { // Método público encargado del recorrido preorden.

        preordenRecursivo(raiz); // Inicia recorrido desde la raíz.

        System.out.println(); // Salto decorativo.
    }

    void preordenRecursivo(NodoAVL nodo) { // Recorre el árbol en preorden.

        if (nodo != null) { // Verifica existencia del nodo.

            System.out.print(nodo.dato + " "); // Muestra primero el nodo actual.

            preordenRecursivo(nodo.izquierdo); // Recorre izquierda.

            preordenRecursivo(nodo.derecho); // Recorre derecha.
        }
    }
}