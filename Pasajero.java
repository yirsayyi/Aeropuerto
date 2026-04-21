package Aeropuerto;

public class Pasajero {

    String nombre;
    String id;
    boolean tieneEquipaje;

    public Pasajero(String nombre, String id, boolean tieneEquipaje) {
        this.nombre = nombre;
        this.id = id;
        this.tieneEquipaje = tieneEquipaje;
    }

    public String getDatos() {
        return nombre + " (" + id + ")";
    }
}
