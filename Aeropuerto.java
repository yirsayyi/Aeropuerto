package Aeropuerto;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Aeropuerto {

    // Colas (FIFO)
    Queue<Pasajero> colaCheckIn = new LinkedList<>();
    Queue<Pasajero> colaSeguridad = new LinkedList<>();

    // Pila (LIFO)
    Stack<Maleta> pilaEquipaje = new Stack<>();

    int capacidadVuelo = 3;
    int pasajerosAbordados = 0;
    int maletasProcesadas = 0;

    // RF01
    public void registrarPasajero(Pasajero p) {
        System.out.println("Registrado: " + p.getDatos());
        colaCheckIn.add(p);
    }

    // RF03
    public void atenderCheckIn() {
        if (!colaCheckIn.isEmpty()) {
            Pasajero p = colaCheckIn.poll();
            System.out.println(p.nombre + " pasa a seguridad");
            colaSeguridad.add(p);
        } else {
            System.out.println("No hay pasajeros en check-in");
        }
    }

    // RF07
    public void abordarPasajero() {
        if (pasajerosAbordados >= capacidadVuelo) {
            System.out.println("Vuelo lleno ❌");
            return;
        }

        if (!colaSeguridad.isEmpty()) {
            Pasajero p = colaSeguridad.poll();
            System.out.println(p.nombre + " abordó el avión ✈️");
            pasajerosAbordados++;

            if (p.tieneEquipaje) {
                agregarEquipaje(new Maleta("M-" + p.id, 10 + Math.random() * 10));
            }

        } else {
            System.out.println("No hay pasajeros en seguridad");
        }
    }

    // RF05
    public void agregarEquipaje(Maleta m) {
        pilaEquipaje.push(m);
        System.out.println("Equipaje agregado: " + m.getInfo());
    }

    // RF06
    public void retirarEquipaje() {
        if (!pilaEquipaje.isEmpty()) {
            System.out.println("Descargando: " + pilaEquipaje.pop().getInfo());
            maletasProcesadas++; // contar
        } else {
            System.out.println("No hay equipaje");
        }
    }

    // RF09
    public void mostrarEstado() {
        System.out.println("\n--- ESTADO DEL SISTEMA ---");
        System.out.println("Check-in: " + colaCheckIn.size());
        System.out.println("Seguridad: " + colaSeguridad.size());
        System.out.println("Equipaje: " + pilaEquipaje.size());
        System.out.println("Abordados: " + pasajerosAbordados);
    }

    // RF10
    public void generarReporte() {
        System.out.println("\n--- REPORTE FINAL ---");
        System.out.println("Pasajeros abordados: " + pasajerosAbordados);
        System.out.println("Maletas procesadas: " + maletasProcesadas);
    }

    // MAIN (simulación)
    public static void main(String[] args) {
        Aeropuerto a = new Aeropuerto();

        // Registrar pasajeros
        a.registrarPasajero(new Pasajero("Juan", "1", true));
        a.registrarPasajero(new Pasajero("Maria", "2", false));
        a.registrarPasajero(new Pasajero("Carlos", "3", true));
        a.registrarPasajero(new Pasajero("Ana", "4", true));

        // Simulación
        a.mostrarEstado();

        a.atenderCheckIn();
        a.atenderCheckIn();

        a.abordarPasajero();
        a.abordarPasajero();

        a.atenderCheckIn();
        a.atenderCheckIn();

        a.abordarPasajero();
        a.abordarPasajero(); // aquí puede llenarse

        a.mostrarEstado();

        // Descargar equipaje
        while (!a.pilaEquipaje.isEmpty()) {
            a.retirarEquipaje();
        }
        a.generarReporte();
    }

}
