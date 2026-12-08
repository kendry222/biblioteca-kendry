package estructuras;

public class Pila<T> {
    private NodoPila<T> cima;
    private int tamanio;

    public Pila() {
        cima = null;
        tamanio = 0;
    }

    public void push(T dato) {
        NodoPila<T> nuevo = new NodoPila<>(dato);
        nuevo.siguiente = cima;
        cima = nuevo;
        tamanio++;
    }

    public T pop() {
        if (estaVacia()) return null;
        T dato = cima.dato;
        cima = cima.siguiente;
        tamanio--;
        return dato;
    }

    public T peek() {
        return estaVacia() ? null : cima.dato;
    }

    public boolean estaVacia() { return cima == null; }
    public int getTamanio() { return tamanio; }

    public java.util.List<T> aLista() {
        java.util.List<T> lista = new java.util.ArrayList<>();
        NodoPila<T> actual = cima;
        while (actual != null) {
            lista.add(actual.dato);
            actual = actual.siguiente;
        }
        return lista;
    }
}