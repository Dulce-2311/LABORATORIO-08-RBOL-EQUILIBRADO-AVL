package Actividades.Actividad1;

public class NodoAVL {

    int dato;
    int altura;

    NodoAVL izquierda;
    NodoAVL derecha;

    public NodoAVL(int dato) {
        this.dato = dato;
        this.altura = 1;

        this.izquierda = null;
        this.derecha = null;
    }

}