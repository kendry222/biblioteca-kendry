package estructuras;

public class ListaDoble<T> {
    private NodoDoble<T> cabeza;
    private NodoDoble<T> cola;
    private int tamanio;

    public ListaDoble() {
        cabeza = null;
        cola = null;
        tamanio = 0;
    }

    public boolean estaVacia() { return cabeza == null; }
    public int getTamanio() { return tamanio; }
    public NodoDoble<T> getCabeza() { return cabeza; }

    public void insertarFinal(T dato) {
        NodoDoble<T> nuevo = new NodoDoble<>(dato);
        if (estaVacia()) {
            cabeza = cola = nuevo;
        } else {
            nuevo.anterior = cola;
            cola.siguiente = nuevo;
            cola = nuevo;
        }
        tamanio++;
    }

    public void insertarInicio(T dato) {
        NodoDoble<T> nuevo = new NodoDoble<>(dato);
        if (estaVacia()) {
            cabeza = cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
        }
        tamanio++;
    }

    public NodoDoble<T> buscar(java.util.function.Predicate<T> criterio) {
        NodoDoble<T> actual = cabeza;
        while (actual != null) {
            if (criterio.test(actual.dato)) return actual;
            actual = actual.siguiente;
        }
        return null;
    }

    public boolean eliminar(NodoDoble<T> nodo) {
        if (nodo == null) return false;
        if (nodo.anterior != null) nodo.anterior.siguiente = nodo.siguiente;
        else cabeza = nodo.siguiente;

        if (nodo.siguiente != null) nodo.siguiente.anterior = nodo.anterior;
        else cola = nodo.anterior;

        nodo.anterior = null;
        nodo.siguiente = null;
        tamanio--;
        return true;
    }

    public void recorrer(java.util.function.Consumer<T> accion) {
        NodoDoble<T> actual = cabeza;
        while (actual != null) {
            accion.accept(actual.dato);
            actual = actual.siguiente;
        }
    }

    public void recorrerInverso(java.util.function.Consumer<T> accion) {
        NodoDoble<T> actual = cola;
        while (actual != null) {
            accion.accept(actual.dato);
            actual = actual.anterior;
        }
    }
}