package estructuras;

public class Cola<T> {
    private NodoCola<T> frente;
    private NodoCola<T> fin;
    private int tamanio;

    public Cola() {
        frente = null;
        fin = null;
        tamanio = 0;
    }

    public void encolar(T dato) {
        NodoCola<T> nuevo = new NodoCola<>(dato);
        if (estaVacia()) {
            frente = fin = nuevo;
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
        }
        tamanio++;
    }

    public T desencolar() {
        if (estaVacia()) return null;
        T dato = frente.dato;
        frente = frente.siguiente;
        if (frente == null) fin = null;
        tamanio--;
        return dato;
    }

    public T frente() {
        return estaVacia() ? null : frente.dato;
    }

    public boolean estaVacia() { return frente == null; }
    public int getTamanio() { return tamanio; }

    public java.util.List<T> aLista() {
        java.util.List<T> lista = new java.util.ArrayList<>();
        NodoCola<T> actual = frente;
        while (actual != null) {
            lista.add(actual.dato);
            actual = actual.siguiente;
        }
        return lista;
    }
}