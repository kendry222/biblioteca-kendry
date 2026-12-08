package logica;

import estructuras.*;
import modelo.*;
import persistencia.ArchivoCSV;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;

public class Biblioteca {
    private ListaDoble<Libro> catalogo;
    private ListaDoble<Lector> lectores;
    private ListaDoble<Prestamo> prestamosActivos;
    private Pila<Prestamo> ultimasDevoluciones;
    private Map<String, Cola<Lector>> reservasPorLibro;
    private static final double MULTA_POR_DIA = 10.0;
    private static final int DIAS_PRESTAMO = 14;

    public Biblioteca() {
        catalogo = new ListaDoble<>();
        lectores = new ListaDoble<>();
        prestamosActivos = new ListaDoble<>();
        ultimasDevoluciones = new Pila<>();
        reservasPorLibro = new HashMap<>();
    }

    public boolean agregarLibro(Libro libro) {
        if (libro == null || buscarLibro(libro.getIsbn()) != null) return false;
        catalogo.insertarFinal(libro);
        return true;
    }

    public Libro buscarLibro(String isbn) {
        NodoDoble<Libro> nodo = catalogo.buscar(l -> l.getIsbn().equalsIgnoreCase(isbn));
        return nodo == null ? null : nodo.dato;
    }

    public boolean eliminarLibro(String isbn) {
        NodoDoble<Libro> nodo = catalogo.buscar(l -> l.getIsbn().equalsIgnoreCase(isbn));
        if (nodo == null || !nodo.dato.isDisponible()) return false;
        return catalogo.eliminar(nodo);
    }

    public void listarCatalogo() {
        if (catalogo.estaVacia()) { System.out.println("Catálogo vacío."); return; }
        catalogo.recorrer(l -> System.out.println("  " + l));
    }

    public boolean agregarLector(Lector lector) {
        if (lector == null || buscarLector(lector.getCarnet()) != null) return false;
        lectores.insertarFinal(lector);
        return true;
    }

    public Lector buscarLector(String carnet) {
        NodoDoble<Lector> nodo = lectores.buscar(l -> l.getCarnet().equalsIgnoreCase(carnet));
        return nodo == null ? null : nodo.dato;
    }

    public void listarLectores() {
        if (lectores.estaVacia()) { System.out.println("Sin lectores registrados."); return; }
        lectores.recorrer(l -> System.out.println("  " + l));
    }

    public String prestar(String isbn, String carnet) {
        Libro libro = buscarLibro(isbn);
        Lector lector = buscarLector(carnet);
        if (libro == null) return "Libro no encontrado.";
        if (lector == null) return "Lector no encontrado.";
        if (!libro.isDisponible()) return "Libro no disponible. Use 'Reservar'.";
        if (lector.getMultasPendientes() > 0) return "El lector tiene multas pendientes.";

        Prestamo p = new Prestamo(libro, lector, LocalDate.now());
        libro.setDisponible(false);
        prestamosActivos.insertarFinal(p);
        return "Préstamo registrado: " + libro.getTitulo() + " -> " + lector.getNombre()
                + " (vence " + LocalDate.now().plusDays(DIAS_PRESTAMO) + ")";
    }

    public String devolver(String isbn) {
        Libro libro = buscarLibro(isbn);
        if (libro == null) return "Libro no encontrado.";
        if (libro.isDisponible()) return "Ese libro no está prestado.";

        NodoDoble<Prestamo> nodo = prestamosActivos.buscar(p -> p.getLibro().getIsbn().equalsIgnoreCase(isbn));
        if (nodo == null) return "No hay préstamo activo para ese libro.";

        Prestamo p = nodo.dato;
        p.setFechaDevolucion(LocalDate.now());
        long dias = ChronoUnit.DAYS.between(p.getFechaPrestamo(), LocalDate.now());
        double multa = 0;
        if (dias > DIAS_PRESTAMO) {
            multa = (dias - DIAS_PRESTAMO) * MULTA_POR_DIA;
            p.getLector().agregarMulta(multa);
        }
        prestamosActivos.eliminar(nodo);
        libro.setDisponible(true);
        ultimasDevoluciones.push(p);

        String msg = "Devuelto: " + libro.getTitulo() + " por " + p.getLector().getNombre();
        if (multa > 0) msg += " | Multa: $" + String.format("%.2f", multa);

        Cola<Lector> cola = reservasPorLibro.get(isbn);
        if (cola != null && !cola.estaVacia()) {
            Lector siguiente = cola.desencolar();
            msg += "\n  Reserva atendida: " + siguiente.getNombre() + " puede retirar el libro.";
        }
        return msg;
    }

    public void listarPrestamosActivos() {
        if (prestamosActivos.estaVacia()) { System.out.println("Sin préstamos activos."); return; }
        prestamosActivos.recorrer(p -> System.out.println("  " + p));
    }

    public String reservar(String isbn, String carnet) {
        Libro libro = buscarLibro(isbn);
        Lector lector = buscarLector(carnet);
        if (libro == null) return "Libro no encontrado.";
        if (lector == null) return "Lector no encontrado.";
        if (libro.isDisponible()) return "El libro está disponible; puede prestarse directamente.";

        reservasPorLibro.computeIfAbsent(isbn, k -> new Cola<>()).encolar(lector);
        return "Reserva registrada para " + lector.getNombre() + " en '" + libro.getTitulo() + "'.";
    }

    public void verReservas(String isbn) {
        Cola<Lector> cola = reservasPorLibro.get(isbn);
        if (cola == null || cola.estaVacia()) { System.out.println("Sin reservas para ese libro."); return; }
        System.out.println("Reservas para ISBN " + isbn + ":");
        int i = 1;
        for (Lector l : cola.aLista()) {
            System.out.println("  " + i++ + ". " + l.getNombre() + " (" + l.getCarnet() + ")");
        }
    }

    public void verUltimasDevoluciones(int n) {
        if (ultimasDevoluciones.estaVacia()) { System.out.println("Sin devoluciones registradas."); return; }
        System.out.println("Últimas devoluciones (más reciente primero):");
        Pila<Prestamo> aux = new Pila<>();
        int count = 0;
        while (!ultimasDevoluciones.estaVacia() && count < n) {
            Prestamo p = ultimasDevoluciones.pop();
            System.out.println("  " + p);
            aux.push(p);
            count++;
        }
        while (!aux.estaVacia()) ultimasDevoluciones.push(aux.pop());
    }

    public Libro buscarLibroRecursivo(String texto) {
        return buscarLibroRecursivo(catalogo.getCabeza(), texto.toLowerCase());
    }

    private Libro buscarLibroRecursivo(NodoDoble<Libro> nodo, String texto) {
        if (nodo == null) return null;
        Libro l = nodo.dato;
        if (l.getTitulo().toLowerCase().contains(texto) || l.getAutor().toLowerCase().contains(texto)) {
            return l;
        }
        return buscarLibroRecursivo(nodo.siguiente, texto);
    }

    public double sumarMultasRecursivo(String carnet) {
        Lector lector = buscarLector(carnet);
        if (lector == null) return -1;
        double base = lector.getMultasPendientes();
        return base + sumarMultasPrestamosRecursivo(prestamosActivos.getCabeza(), carnet);
    }

    private double sumarMultasPrestamosRecursivo(NodoDoble<Prestamo> nodo, String carnet) {
        if (nodo == null) return 0;
        Prestamo p = nodo.dato;
        double extra = 0;
        if (p.getLector().getCarnet().equalsIgnoreCase(carnet) && p.getFechaDevolucion() == null) {
            long dias = ChronoUnit.DAYS.between(p.getFechaPrestamo(), LocalDate.now());
            if (dias > DIAS_PRESTAMO) extra = (dias - DIAS_PRESTAMO) * MULTA_POR_DIA;
        }
        return extra + sumarMultasPrestamosRecursivo(nodo.siguiente, carnet);
    }

    public void guardar() {
        ArchivoCSV.guardarLibros(catalogo);
        ArchivoCSV.guardarLectores(lectores);
        ArchivoCSV.guardarPrestamos(prestamosActivos);
    }

    public void cargar() {
        ArchivoCSV.cargarLibros(catalogo);
        ArchivoCSV.cargarLectores(lectores);
        ArchivoCSV.cargarPrestamos(prestamosActivos, this);
        prestamosActivos.recorrer(p -> {
            Libro l = buscarLibro(p.getLibro().getIsbn());
            if (l != null) l.setDisponible(false);
        });
    }

    public ListaDoble<Libro> getCatalogo() { return catalogo; }
    public ListaDoble<Lector> getLectores() { return lectores; }
    public ListaDoble<Prestamo> getPrestamosActivos() { return prestamosActivos; }
}