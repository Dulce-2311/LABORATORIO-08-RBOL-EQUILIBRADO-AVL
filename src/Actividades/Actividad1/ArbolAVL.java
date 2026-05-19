package Actividades.Actividad1;

public class ArbolAVL {

    NodoAVL raiz;

    // método para obtener la altura de un nodo
    public int altura(NodoAVL nodo) {

        // si el nodo no existe su altura es 0
        if (nodo == null) {
            return 0;
        }

        return nodo.altura;
    }

    // aquí calculamos el factor de equilibrio
    public int balance(NodoAVL nodo) {

        if (nodo == null) {
            return 0;
        }

        // altura derecha - altura izquierda
        return altura(nodo.derecha) - altura(nodo.izquierda);
    }

    //Agregamos las rotaciones:
        // rotación simple izquierda
    public NodoAVL rotarIzquierda(NodoAVL x) {

        // el hijo derecho sube
        NodoAVL y = x.derecha;

        // guardamos temporalmente el subárbol izquierdo de y
        NodoAVL temp = y.izquierda;

        // hacemos la rotación
        y.izquierda = x;
        x.derecha = temp;

        // actualizamos alturas
        x.altura = 1 + Math.max(altura(x.izquierda), altura(x.derecha));

        y.altura = 1 + Math.max(altura(y.izquierda), altura(y.derecha));

        // retornamos la nueva raíz
        return y;
    }

    // rotación simple derecha
    public NodoAVL rotarDerecha(NodoAVL y) {

        // el hijo izquierdo sube
        NodoAVL x = y.izquierda;

        // guardamos temporalmente el subárbol derecho de x
        NodoAVL temp = x.derecha;

        // hacemos la rotación
        x.derecha = y;
        y.izquierda = temp;

        // actualizamos alturas
        y.altura = 1 + Math.max(altura(y.izquierda), altura(y.derecha));

        x.altura = 1 + Math.max(altura(x.izquierda), altura(x.derecha));

        // retornamos la nueva raíz
        return x;
    }

    //Agregamos métodos de inserción:
    // método público para insertar
public void insertar(int dato) {

    // aquí empezamos la inserción desde la raíz
    raiz = insertar(raiz, dato);
}

// método recursivo de inserción
public NodoAVL insertar(NodoAVL nodo, int dato) {

    // inserción normal tipo BST
    // si encontramos un espacio vacío creamos el nodo
    if (nodo == null) {
        return new NodoAVL(dato);
    }

    // si el dato es menor va a la izquierda
    if (dato < nodo.dato) {

        // seguimos buscando por la izquierda
        nodo.izquierda = insertar(nodo.izquierda, dato);

    }

    // si el dato es mayor va a la derecha
    else if (dato > nodo.dato) {

        // seguimos buscando por la derecha
        nodo.derecha = insertar(nodo.derecha, dato);

    }

    // no se permiten repetidos
    else {
        return nodo;
    }

    // actualizamos altura del nodo
    // usamos el subárbol más alto + 1
    nodo.altura = 1 + Math.max(altura(nodo.izquierda), altura(nodo.derecha));

    // calculamos balance
    // bf = altura derecha - altura izquierda
    int bf = balance(nodo);

    // CASO IZQUIERDA - IZQUIERDA
    // el árbol se cargó mucho hacia la izquierda
    if (bf < -1 && dato < nodo.izquierda.dato) {

        System.out.println("Desbalance IZQUIERDA-IZQUIERDA en nodo: " + nodo.dato);

        // se arregla con rotación simple derecha
        return rotarDerecha(nodo);
    }

    // CASO DERECHA - DERECHA
    // el árbol se cargó mucho hacia la derecha
    if (bf > 1 && dato > nodo.derecha.dato) {

        System.out.println("Desbalance DERECHA-DERECHA en nodo: " + nodo.dato);

        // se arregla con rotación simple izquierda
        return rotarIzquierda(nodo);
    }

    // CASO IZQUIERDA - DERECHA
    // primero va a la izquierda y luego a la derecha
    if (bf < -1 && dato > nodo.izquierda.dato) {

        System.out.println("Desbalance IZQUIERDA-DERECHA en nodo: " + nodo.dato);

        // primero rotamos izquierda
        nodo.izquierda = rotarIzquierda(nodo.izquierda);

        // luego rotamos derecha
        return rotarDerecha(nodo);
    }

    // CASO DERECHA - IZQUIERDA
    // primero va a la derecha y luego a la izquierda
    if (bf > 1 && dato < nodo.derecha.dato) {

        System.out.println("Desbalance DERECHA-IZQUIERDA en nodo: " + nodo.dato);

        // primero rotamos derecha
        nodo.derecha = rotarDerecha(nodo.derecha);

        // luego rotamos izquierda
        return rotarIzquierda(nodo);
    }

    // si no hubo desbalance retornamos el nodo normal
    return nodo;
}
// método para mostrar el árbol
public void mostrarArbol() {

    mostrarArbol(raiz, "", true);
}

// método recursivo para imprimir el árbol
private void mostrarArbol(NodoAVL nodo, String espacio, boolean esRaiz) {

    if (nodo != null) {

        // mostramos el nodo actual
        System.out.println(
                espacio +
                (esRaiz ? "└── " : "├── ") +
                nodo.dato +
                " (bf=" + balance(nodo) + ")"
        );

        // recorremos izquierda
        mostrarArbol(nodo.izquierda, espacio + "    ", false);

        // recorremos derecha
        mostrarArbol(nodo.derecha, espacio + "    ", false);
    }
}

}