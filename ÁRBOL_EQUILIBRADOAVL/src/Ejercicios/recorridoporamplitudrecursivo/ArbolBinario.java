package Ejercicios.recorridoporamplitudrecursivo;

public class ArbolBinario { // Clase encargada de administrar toda la lógica del árbol binario.

    Nodo raiz; // Referencia principal al nodo raíz del árbol.

    public void insertar(int dato) { // Método público utilizado para insertar elementos dentro del árbol.

        raiz = insertarRecursivo(raiz, dato); // Inicia el proceso recursivo de inserción desde la raíz.
    }

    private Nodo insertarRecursivo(Nodo nodo, int dato) { // Inserta nodos respetando las propiedades del BST.

        if (nodo == null) { // Verifica si existe una posición vacía dentro del árbol.

            return new Nodo(dato); // Crea y retorna un nuevo nodo con el dato recibido.
        }

        if (dato < nodo.dato) { // Comprueba si el dato debe ubicarse a la izquierda.

            nodo.izquierdo = insertarRecursivo(nodo.izquierdo, dato); // Inserta recursivamente sobre el subárbol izquierdo.
        }

        else if (dato > nodo.dato) { // Comprueba si el dato debe ubicarse a la derecha.

            nodo.derecho = insertarRecursivo(nodo.derecho, dato); // Inserta recursivamente sobre el subárbol derecho.
        }

        return nodo; // Retorna el nodo actualizado tras la inserción.
    }

    public int altura(Nodo nodo) { // Método encargado de calcular la altura total del árbol.

        if (nodo == null) { // Verifica si el nodo no existe.

            return 0; // Un nodo nulo tiene altura cero.
        }

        return 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho)); // Calcula la altura tomando el subárbol más profundo.
    }

    public void recorridoAmplitudRecursivo() { // Método público encargado de iniciar el recorrido por amplitud.

        int h = altura(raiz); // Calcula previamente la altura total del árbol.

        for (int nivel = 1; nivel <= h; nivel++) { // Recorre todos los niveles existentes del árbol.

            System.out.print("Nivel " + nivel + ": "); // Muestra el nivel actual que será recorrido.

            mostrarNivel(raiz, nivel); // Muestra todos los nodos pertenecientes al nivel actual.

            System.out.println(); // Realiza un salto de línea para separar visualmente cada nivel.
        }
    }

    private void mostrarNivel(Nodo nodo, int nivel) { // Método recursivo encargado de mostrar nodos de un nivel específico.

        if (nodo == null) { // Verifica si el nodo actual no existe.

            return; // Finaliza la llamada recursiva porque no hay nodos que mostrar.
        }

        if (nivel == 1) { // Comprueba si se alcanzó el nivel solicitado.

            System.out.print(nodo.dato + " "); // Imprime el valor almacenado en el nodo actual.
        }

        else if (nivel > 1) { // Verifica si todavía faltan niveles por descender.

            mostrarNivel(nodo.izquierdo, nivel - 1); // Continúa el recorrido sobre el subárbol izquierdo disminuyendo el nivel.

            mostrarNivel(nodo.derecho, nivel - 1); // Continúa el recorrido sobre el subárbol derecho disminuyendo el nivel.
        }
    }

    public void inorden() { // Método público encargado de ejecutar el recorrido inorder.

        inordenRecursivo(raiz); // Inicia el recorrido desde la raíz.

        System.out.println(); // Salto de línea decorativo.
    }

    private void inordenRecursivo(Nodo nodo) { // Método recursivo utilizado para recorrer el árbol en orden ascendente.

        if (nodo != null) { // Verifica que el nodo exista antes de recorrerlo.

            inordenRecursivo(nodo.izquierdo); // Recorre primero el subárbol izquierdo.

            System.out.print(nodo.dato + " "); // Muestra el valor actual del nodo.

            inordenRecursivo(nodo.derecho); // Recorre finalmente el subárbol derecho.
        }
    }
}