package Ejercicios.eliminacionavl;

public class AVLTree { // Clase encargada de administrar todas las operaciones del árbol AVL.

    NodoAVL raiz; // Referencia principal al nodo raíz del árbol AVL.

    int altura(NodoAVL nodo) { // Método encargado de obtener la altura de un nodo específico.

        if (nodo == null) { // Verifica si el nodo no existe.

            return 0; // Un nodo nulo posee altura cero.
        }

        return nodo.altura; // Retorna la altura almacenada en el nodo.
    }

    int balance(NodoAVL nodo) { // Calcula el factor de equilibrio AVL.

        if (nodo == null) { // Verifica si el nodo es inexistente.

            return 0; // Un nodo vacío se considera balanceado.
        }

        return altura(nodo.derecho) - altura(nodo.izquierdo); // Calcula la diferencia entre altura derecha e izquierda.
    }

    void actualizarAltura(NodoAVL nodo) { // Recalcula la altura real del nodo.

        nodo.altura = 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho)); // La altura depende del subárbol más profundo más el nivel actual.
    }

    NodoAVL rotarIzquierda(NodoAVL x) { // Ejecuta una rotación simple izquierda.

        NodoAVL y = x.derecho; // El hijo derecho asciende como nueva raíz del subárbol.

        NodoAVL temp = y.izquierdo; // Guarda temporalmente el subárbol izquierdo de y.

        y.izquierdo = x; // El nodo original pasa a ser hijo izquierdo.

        x.derecho = temp; // Se reconecta el subárbol temporal.

        actualizarAltura(x); // Recalcula altura del nodo descendido.

        actualizarAltura(y); // Recalcula altura de la nueva raíz.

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

    void insertar(int dato) { // Método público utilizado para insertar elementos.

        raiz = insertarRecursivo(raiz, dato); // Inicia inserción recursiva desde la raíz.
    }

    NodoAVL insertarRecursivo(NodoAVL nodo, int dato) { // Inserta y balancea automáticamente.

        if (nodo == null) { // Verifica si existe espacio vacío.

            return new NodoAVL(dato); // Crea un nuevo nodo AVL.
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

    void eliminar(int dato) { // Método público utilizado para eliminar elementos del AVL.

        raiz = eliminarRecursivo(raiz, dato); // Inicia la eliminación desde la raíz.
    }

    NodoAVL eliminarRecursivo(NodoAVL nodo, int dato) { // Elimina nodos respetando reglas BST y AVL.

        if (nodo == null) { // Verifica si el nodo no existe.

            return nodo; // Retorna null porque el elemento no fue encontrado.
        }

        if (dato < nodo.dato) { // Comprueba si el dato buscado es menor.

            nodo.izquierdo = eliminarRecursivo(nodo.izquierdo, dato); // Continúa eliminación sobre el subárbol izquierdo.
        }

        else if (dato > nodo.dato) { // Comprueba si el dato buscado es mayor.

            nodo.derecho = eliminarRecursivo(nodo.derecho, dato); // Continúa eliminación sobre el subárbol derecho.
        }

        else { // Se ejecuta cuando el nodo a eliminar fue encontrado.

            if (nodo.izquierdo == null || nodo.derecho == null) { // Verifica si el nodo posee cero o un hijo.

                NodoAVL temp; // Variable auxiliar para almacenar el hijo existente.

                if (nodo.izquierdo != null) { // Comprueba si existe hijo izquierdo.

                    temp = nodo.izquierdo; // Guarda referencia del hijo izquierdo.
                }

                else { // Se ejecuta si no existe hijo izquierdo.

                    temp = nodo.derecho; // Guarda referencia del hijo derecho.
                }

                if (temp == null) { // Verifica si el nodo era hoja.

                    nodo = null; // Elimina completamente el nodo.
                }

                else { // Se ejecuta cuando existe un único hijo.

                    nodo = temp; // Reemplaza el nodo eliminado por su hijo.
                }
            }

            else { // Se ejecuta cuando el nodo posee dos hijos.

                NodoAVL sucesor = obtenerMinimo(nodo.derecho); // Obtiene el sucesor inorden desde el subárbol derecho.

                nodo.dato = sucesor.dato; // Reemplaza el dato del nodo eliminado por el sucesor.

                nodo.derecho = eliminarRecursivo(nodo.derecho, sucesor.dato); // Elimina recursivamente el sucesor duplicado.
            }
        }

        if (nodo == null) { // Verifica si el nodo quedó vacío tras eliminación.

            return nodo; // Retorna null inmediatamente.
        }

        actualizarAltura(nodo); // Recalcula altura después de eliminar.

        int bf = balance(nodo); // Obtiene nuevo factor de equilibrio.

        if (bf < -1 && balance(nodo.izquierdo) <= 0) { // Detecta caso Izquierda-Izquierda.

            return rotarDerecha(nodo); // Corrige usando rotación simple derecha.
        }

        if (bf > 1 && balance(nodo.derecho) >= 0) { // Detecta caso Derecha-Derecha.

            return rotarIzquierda(nodo); // Corrige usando rotación simple izquierda.
        }

        if (bf < -1 && balance(nodo.izquierdo) > 0) { // Detecta caso Izquierda-Derecha.

            nodo.izquierdo = rotarIzquierda(nodo.izquierdo); // Primera rotación izquierda.

            return rotarDerecha(nodo); // Segunda rotación derecha.
        }

        if (bf > 1 && balance(nodo.derecho) < 0) { // Detecta caso Derecha-Izquierda.

            nodo.derecho = rotarDerecha(nodo.derecho); // Primera rotación derecha.

            return rotarIzquierda(nodo); // Segunda rotación izquierda.
        }

        return nodo; // Retorna nodo balanceado después de eliminar.
    }

    NodoAVL obtenerMinimo(NodoAVL nodo) { // Obtiene el nodo con menor valor del subárbol.

        while (nodo.izquierdo != null) { // Recorre continuamente hacia la izquierda.

            nodo = nodo.izquierdo; // Avanza hasta encontrar el menor elemento.
        }

        return nodo; // Retorna el nodo mínimo encontrado.
    }

    void inorden() { // Método público para recorrido inorden.

        inordenRecursivo(raiz); // Inicia recorrido desde la raíz.

        System.out.println(); // Salto de línea decorativo.
    }

    void inordenRecursivo(NodoAVL nodo) { // Recorre el árbol en orden ascendente.

        if (nodo != null) { // Comprueba existencia del nodo.

            inordenRecursivo(nodo.izquierdo); // Recorre izquierda.

            System.out.print(nodo.dato + " "); // Imprime valor actual.

            inordenRecursivo(nodo.derecho); // Recorre derecha.
        }
    }
}