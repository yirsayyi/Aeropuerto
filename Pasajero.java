package Aeropuerto;

public class Pasajero {

    // Atributos privados (encapsulamiento)
    private String nombre;
    private String id;
    private boolean tieneEquipaje;

    public Pasajero(String nombre, String id, boolean tieneEquipaje) {
        this.nombre = nombre;
        this.id = id;
        this.tieneEquipaje = tieneEquipaje;
    }

    public String getNombre() { return nombre; }
    public String getId() { return id; }
    public boolean isTieneEquipaje() { return tieneEquipaje; }

    public String getDatos() {
        return nombre + " (ID: " + id + ")";
    }
}