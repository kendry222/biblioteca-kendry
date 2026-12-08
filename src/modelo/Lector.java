package modelo;

public class Lector {
    private String carnet;
    private String nombre;
    private double multasPendientes;

    public Lector(String carnet, String nombre) {
        this.carnet = carnet;
        this.nombre = nombre;
        this.multasPendientes = 0.0;
    }

    public String getCarnet() {
        return carnet;
    }

    public String getNombre() {
        return nombre;
    }

    public double getMultasPendientes() {
        return multasPendientes;
    }

    public void setMultasPendientes(double multasPendientes) {
        this.multasPendientes = multasPendientes;
    }

    public void agregarMulta(double monto) {
        this.multasPendientes += monto;
    }

    @Override
    public String toString() {
        return carnet + " | " + nombre + " | Multas: $" + String.format("%.2f", multasPendientes);
    }
}