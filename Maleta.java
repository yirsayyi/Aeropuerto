package Aeropuerto;

public class Maleta {

    // Atributos privados (encapsulamiento)
    private String id;
    private double peso;

    public Maleta(String id, double peso) {
        this.id = id;
        this.peso = peso;
    }

    public String getId() { return id; }
    public double getPeso() { return peso; }

    public String getInfo() {
        // Redondea el peso a 1 decimal para mejor legibilidad
        double pesoRedondeado = Math.round(peso * 10.0) / 10.0;
        return "Maleta " + id + " - Peso: " + pesoRedondeado + " kg";
    }
}