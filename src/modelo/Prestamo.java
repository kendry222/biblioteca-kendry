package modelo;

import java.time.LocalDate;

public class Prestamo {
    private Libro libro;
    private Lector lector;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    public Prestamo(Libro libro, Lector lector, LocalDate fechaPrestamo) {
        this.libro = libro;
        this.lector = lector;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = null;
    }

    public Libro getLibro() { return libro; }
    public Lector getLector() { return lector; }
    public LocalDate getFechaPrestamo() { return fechaPrestamo; }
    public LocalDate getFechaDevolucion() { return fechaDevolucion; }
    public void setFechaDevolucion(LocalDate fechaDevolucion) { this.fechaDevolucion = fechaDevolucion; }

    @Override
    public String toString() {
        return libro.getTitulo() + " -> " + lector.getNombre() + " | Prestado: " + fechaPrestamo
                + " | Devuelto: " + (fechaDevolucion == null ? "Pendiente" : fechaDevolucion);
    }
}