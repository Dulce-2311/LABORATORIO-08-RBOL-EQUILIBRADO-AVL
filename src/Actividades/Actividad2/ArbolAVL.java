package Actividades.Actividad2;

public class ArbolAVL {

    NodoAVL raiz;

    // obtener altura
    public int altura(NodoAVL nodo) {

        if (nodo == null) {
            return 0;
        }

        return nodo.altura;
    }

    // calcular balance
    public int balance(NodoAVL nodo) {

        if (nodo == null) {
            return 0;
        }

        return altura(nodo.derecha) - altura(nodo.izquierda);
    }

    // rotación izquierda
    public NodoAVL rotarIzquierda(NodoAVL x) {

        NodoAVL y = x.derecha;
        NodoAVL temp = y.izquierda;

        y.izquierda = x;
        x.derecha = temp;

        x.altura = 1 + Math.max(altura(x.izquierda), altura(x.derecha));

        y.altura = 1 + Math.max(altura(y.izquierda), altura(y.derecha));

        return y;
    }

    // rotación derecha
    public NodoAVL rotarDerecha(NodoAVL y) {

        NodoAVL x = y.izquierda;
        NodoAVL temp = x.derecha;

        x.derecha = y;
        y.izquierda = temp;

        y.altura = 1 + Math.max(altura(y.izquierda), altura(y.derecha));

        x.altura = 1 + Math.max(altura(x.izquierda), altura(x.derecha));

        return x;
    }

    // insertar
    public void insertar(int dato) {

        raiz = insertar(raiz, dato);
    }

    public NodoAVL insertar(NodoAVL nodo, int dato) {

        if (nodo == null) {
            return new NodoAVL(dato);
        }

        if (dato < nodo.dato) {

            nodo.izquierda = insertar(nodo.izquierda, dato);

        } else if (dato > nodo.dato) {

            nodo.derecha = insertar(nodo.derecha, dato);

        } else {
            return nodo;
        }

        nodo.altura = 1 + Math.max(altura(nodo.izquierda), altura(nodo.derecha));

        int bf = balance(nodo);

        // izquierda izquierda
        if (bf < -1 && dato < nodo.izquierda.dato) {
            return rotarDerecha(nodo);
        }

        // derecha derecha
        if (bf > 1 && dato > nodo.derecha.dato) {
            return rotarIzquierda(nodo);
        }

        // izquierda derecha
        if (bf < -1 && dato > nodo.izquierda.dato) {

            nodo.izquierda = rotarIzquierda(nodo.izquierda);

            return rotarDerecha(nodo);
        }

        // derecha izquierda
        if (bf > 1 && dato < nodo.derecha.dato) {

            nodo.derecha = rotarDerecha(nodo.derecha);

            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    // buscar el menor del subárbol
    public NodoAVL menorNodo(NodoAVL nodo) {

        NodoAVL actual = nodo;

        while (actual.izquierda != null) {
            actual = actual.izquierda;
        }

        return actual;
    }

    // eliminar nodo
    public NodoAVL eliminar(NodoAVL nodo, int dato) {

        // búsqueda tipo BST
        if (nodo == null) {
            return nodo;
        }

        if (dato < nodo.dato) {

            nodo.izquierda = eliminar(nodo.izquierda, dato);

        } else if (dato > nodo.dato) {

            nodo.derecha = eliminar(nodo.derecha, dato);

        }

        // nodo encontrado
        else {

            // caso 1 o caso 2
            if (nodo.izquierda == null || nodo.derecha == null) {

                NodoAVL temp;

                if (nodo.izquierda != null) {
                    temp = nodo.izquierda;
                } else {
                    temp = nodo.derecha;
                }

                // sin hijos
                if (temp == null) {

                    temp = nodo;
                    nodo = null;

                }

                // un hijo
                else {

                    nodo = temp;
                }

            }

            // caso 3
            else {

                NodoAVL temp = menorNodo(nodo.derecha);

                nodo.dato = temp.dato;

                nodo.derecha = eliminar(nodo.derecha, temp.dato);
            }
        }

        if (nodo == null) {
            return nodo;
        }

        // actualizar altura
        nodo.altura = 1 + Math.max(altura(nodo.izquierda), altura(nodo.derecha));

        int bf = balance(nodo);

        // izquierda izquierda
        if (bf < -1 && balance(nodo.izquierda) <= 0) {

            System.out.println("Rotación simple derecha");

            return rotarDerecha(nodo);
        }

        // izquierda derecha
        if (bf < -1 && balance(nodo.izquierda) > 0) {

            nodo.izquierda = rotarIzquierda(nodo.izquierda);

            System.out.println("Rotación doble derecha");

            return rotarDerecha(nodo);
        }

        // derecha derecha
        if (bf > 1 && balance(nodo.derecha) >= 0) {

            System.out.println("Rotación simple izquierda");

            return rotarIzquierda(nodo);
        }

        // derecha izquierda
        if (bf > 1 && balance(nodo.derecha) < 0) {

            nodo.derecha = rotarDerecha(nodo.derecha);

            System.out.println("Rotación doble izquierda");

            return rotarIzquierda(nodo);
        }

        return nodo;
    }

    // método público eliminar
    public void eliminar(int dato) {

        raiz = eliminar(raiz, dato);
    }

    // mostrar árbol
    public void mostrarArbol() {

        mostrarArbol(raiz, "", true);
    }

    private void mostrarArbol(NodoAVL nodo, String espacio, boolean raiz) {

        if (nodo != null) {

            System.out.println(
                    espacio +
                    (raiz ? "└── " : "├── ") +
                    nodo.dato +
                    " (bf=" + balance(nodo) + ")"
            );

            mostrarArbol(nodo.izquierda, espacio + "    ", false);

            mostrarArbol(nodo.derecha, espacio + "    ", false);
        }
    }
}