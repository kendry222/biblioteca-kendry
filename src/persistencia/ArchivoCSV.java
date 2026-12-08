package persistencia;

import estructuras.ListaDoble;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import logica.Biblioteca;
import modelo.*;

public class ArchivoCSV {
    private static final String DIR = "datos/";
    private static final String LIBROS = DIR + "libros.csv";
    private static final String LECTORES = DIR + "lectores.csv";
    private static final String PRESTAMOS = DIR + "prestamos.csv";

    private static void asegurarDir() {
        new File(DIR).mkdirs();
    }

    public static void guardarLibros(ListaDoble<Libro> lista) {
        asegurarDir();
        try (PrintWriter pw = new PrintWriter(new FileWriter(LIBROS))) {
            lista.recorrer(l -> pw.println(l.getIsbn() + "," + esc(l.getTitulo()) + "," + esc(l.getAutor()) + "," + l.isDisponible()));
        } catch (IOException e) { System.out.println("Error guardando libros: " + e.getMessage()); }
    }

    public static void guardarLectores(ListaDoble<Lector> lista) {
        asegurarDir();
        try (PrintWriter pw = new PrintWriter(new FileWriter(LECTORES))) {
            lista.recorrer(l -> pw.println(l.getCarnet() + "," + esc(l.getNombre()) + "," + l.getMultasPendientes()));
        } catch (IOException e) { System.out.println("Error guardando lectores: " + e.getMessage()); }
    }

    public static void guardarPrestamos(ListaDoble<Prestamo> lista) {
        asegurarDir();
        try (PrintWriter pw = new PrintWriter(new FileWriter(PRESTAMOS))) {
            lista.recorrer(p -> pw.println(p.getLibro().getIsbn() + "," + p.getLector().getCarnet() + "," + p.getFechaPrestamo()));
        } catch (IOException e) { System.out.println("Error guardando préstamos: " + e.getMessage()); }
    }

    public static void cargarLibros(ListaDoble<Libro> lista) {
        for (String[] f : leer(LIBROS, 4)) {
            Libro l = new Libro(f[0], f[1], f[2]);
            l.setDisponible(Boolean.parseBoolean(f[3]));
            lista.insertarFinal(l);
        }
    }

    public static void cargarLectores(ListaDoble<Lector> lista) {
        for (String[] f : leer(LECTORES, 3)) {
            Lector l = new Lector(f[0], f[1]);
            l.setMultasPendientes(Double.parseDouble(f[2]));
            lista.insertarFinal(l);
        }
    }

    public static void cargarPrestamos(ListaDoble<Prestamo> lista, Biblioteca bib) {
        for (String[] f : leer(PRESTAMOS, 3)) {
            Libro libro = bib.buscarLibro(f[0]);
            Lector lector = bib.buscarLector(f[1]);
            if (libro != null && lector != null) {
                lista.insertarFinal(new Prestamo(libro, lector, LocalDate.parse(f[2])));
            }
        }
    }

    private static List<String[]> leer(String ruta, int columnas) {
        List<String[]> filas = new ArrayList<>();
        File f = new File(ruta);
        if (!f.exists()) return filas;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) continue;
                String[] partes = linea.split(",", -1);
                if (partes.length == columnas) filas.add(partes);
            }
        } catch (IOException e) { System.out.println("Error leyendo " + ruta + ": " + e.getMessage()); }
        return filas;
    }

    private static String esc(String s) { return s == null ? "" : s.replace(",", ";"); }
}