import estructuras.ListaDoble;
import logica.Biblioteca;
import modelo.*;

import java.util.Scanner;

public class Main {
    private static final Biblioteca bib = new Biblioteca();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        bib.cargar();
        int op;
        do {
            System.out.println("\n===== BIBLIOTECA ESCOLAR =====");
            System.out.println("1. Agregar libro");
            System.out.println("2. Buscar libro (por ISBN)");
            System.out.println("3. Eliminar libro");
            System.out.println("4. Listar catálogo");
            System.out.println("5. Agregar lector");
            System.out.println("6. Listar lectores");
            System.out.println("7. Prestar libro");
            System.out.println("8. Devolver libro");
            System.out.println("9. Reservar libro prestado");
            System.out.println("10. Ver reservas de un libro");
            System.out.println("11. Ver últimas devoluciones (Pila)");
            System.out.println("12. Ver préstamos activos");
            System.out.println("13. Buscar libro recursivo (título/autor)");
            System.out.println("14. Sumar multas recursivo (por carnet)");
            System.out.println("15. Guardar datos");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            op = leerInt();
            switch (op) {
                case 1: agregarLibro(); break;
                case 2: buscarLibro(); break;
                case 3: eliminarLibro(); break;
                case 4: bib.listarCatalogo(); break;
                case 5: agregarLector(); break;
                case 6: bib.listarLectores(); break;
                case 7: prestar(); break;
                case 8: devolver(); break;
                case 9: reservar(); break;
                case 10: verReservas(); break;
                case 11: verDevoluciones(); break;
                case 12: bib.listarPrestamosActivos(); break;
                case 13: buscarRecursivo(); break;
                case 14: sumarMultas(); break;
                case 15: bib.guardar(); System.out.println("Datos guardados."); break;
                case 0: bib.guardar(); System.out.println("Hasta luego."); break;
                default: System.out.println("Opción inválida.");
            }
        } while (op != 0);
    }

    private static void agregarLibro() {
        System.out.print("ISBN: "); String isbn = sc.nextLine().trim();
        if (isbn.isEmpty()) { System.out.println("ISBN inválido."); return; }
        System.out.print("Título: "); String t = sc.nextLine().trim();
        System.out.print("Autor: "); String a = sc.nextLine().trim();
        if (t.isEmpty() || a.isEmpty()) { System.out.println("Datos inválidos."); return; }
        System.out.println(bib.agregarLibro(new Libro(isbn, t, a)) ? "Libro agregado." : "ISBN duplicado.");
    }

    private static void buscarLibro() {
        System.out.print("ISBN: "); String isbn = sc.nextLine().trim();
        Libro l = bib.buscarLibro(isbn);
        System.out.println(l != null ? l : "No encontrado.");
    }

    private static void eliminarLibro() {
        System.out.print("ISBN: "); String isbn = sc.nextLine().trim();
        System.out.println(bib.eliminarLibro(isbn) ? "Eliminado." : "No se pudo eliminar (no existe o está prestado).");
    }

    private static void agregarLector() {
        System.out.print("Carnet: "); String c = sc.nextLine().trim();
        if (c.isEmpty()) { System.out.println("Carnet inválido."); return; }
        System.out.print("Nombre: "); String n = sc.nextLine().trim();
        if (n.isEmpty()) { System.out.println("Nombre inválido."); return; }
        System.out.println(bib.agregarLector(new Lector(c, n)) ? "Lector agregado." : "Carnet duplicado.");
    }

    private static void prestar() {
        System.out.print("ISBN: "); String isbn = sc.nextLine().trim();
        System.out.print("Carnet: "); String c = sc.nextLine().trim();
        System.out.println(bib.prestar(isbn, c));
    }

    private static void devolver() {
        System.out.print("ISBN: "); String isbn = sc.nextLine().trim();
        System.out.println(bib.devolver(isbn));
    }

    private static void reservar() {
        System.out.print("ISBN: "); String isbn = sc.nextLine().trim();
        System.out.print("Carnet: "); String c = sc.nextLine().trim();
        System.out.println(bib.reservar(isbn, c));
    }

    private static void verReservas() {
        System.out.print("ISBN: "); String isbn = sc.nextLine().trim();
        bib.verReservas(isbn);
    }

    private static void verDevoluciones() {
        System.out.print("¿Cuántas mostrar? "); int n = leerInt();
        if (n <= 0) { System.out.println("Cantidad inválida."); return; }
        bib.verUltimasDevoluciones(n);
    }

    private static void buscarRecursivo() {
        System.out.print("Texto (título o autor): "); String t = sc.nextLine().trim();
        if (t.isEmpty()) { System.out.println("Texto vacío."); return; }
        Libro l = bib.buscarLibroRecursivo(t);
        System.out.println(l != null ? l : "No encontrado (recursivo).");
    }

    private static void sumarMultas() {
        System.out.print("Carnet: "); String c = sc.nextLine().trim();
        double total = bib.sumarMultasRecursivo(c);
        if (total < 0) System.out.println("Lector no encontrado.");
        else System.out.println("Multas pendientes: $" + String.format("%.2f", total));
    }

    private static int leerInt() {
        try {
            int v = Integer.parseInt(sc.nextLine().trim());
            return v;
        } catch (Exception e) {
            return -1;
        }
    }
}