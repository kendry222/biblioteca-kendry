package estructuras;

public class NodoPila<T> {
    public T dato;
    public NodoPila<T> siguiente;

    public NodoPila(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}