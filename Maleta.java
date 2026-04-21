package Aeropuerto;

public class Maleta {

    String id;
    double peso;

    public Maleta(String id, double peso) {
        this.id = id;
        this.peso = peso;
    }

    public String getInfo() {
        return "Maleta " + id + " - Peso: " + peso + "kg";
    }

}
