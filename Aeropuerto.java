package Aeropuerto;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Aeropuerto {

    // Colas FIFO: el primero en llegar es el primero en ser atendido
    Queue<Pasajero> colaCheckIn = new LinkedList<>();
    Queue<Pasajero> colaSeguridad = new LinkedList<>();

    // Pila LIFO: la última maleta en entrar es la primera en salir
    Stack<Maleta> pilaEquipaje = new Stack<>();

    int capacidadVuelo = 4;
    int capacidadCola = 10;
    int pasajerosAbordados = 0;
    int maletasProcesadas = 0;

    // RF01 - Registrar pasajero
    public void registrarPasajero(Pasajero p) {
        // Validar que los datos no esten vacios
        if (p == null || p.getNombre().isBlank() || p.getId().isBlank()) {
            System.out.println("Error: datos del pasajero no pueden estar vacíos.");
            return;
        }
        // Validar capacidad máxima de la cola
        if (colaCheckIn.size() >= capacidadCola) {
            System.out.println("Cola de check-in llena. No se puede registrar a " + p.getNombre());
            return;
        }
        System.out.println("Registrado: " + p.getDatos());
        colaCheckIn.add(p);
    }

    // RF03 - Atender check-in y mover pasajero a seguridad
    public void atenderCheckIn() {
        if (!colaCheckIn.isEmpty()) {
            Pasajero p = colaCheckIn.poll(); // poll() extrae el primero de la cola (FIFO)
            System.out.println(p.getNombre() + " completó check-in y pasa a seguridad.");

            // Validar capacidad de la cola de seguridad (RF04)
            if (colaSeguridad.size() >= capacidadCola) {
                System.out.println("Cola de seguridad llena. " + p.getNombre() + " debe esperar.");
                colaCheckIn.add(p); // Devolver a la cola de check-in
                return;
            }
            colaSeguridad.add(p);
        } else {
            System.out.println("No hay pasajeros en la cola de check-in.");
        }
    }

    // RF07 - Abordar pasajero desde la cola de seguridad
    public void abordarPasajero() {
        // RF08: verificar que el vuelo no esté lleno
        if (pasajerosAbordados >= capacidadVuelo) {
            System.out.println("Vuelo lleno. Capacidad máxima (" + capacidadVuelo + ") alcanzada.");
            return;
        }
        if (!colaSeguridad.isEmpty()) {
            Pasajero p = colaSeguridad.poll();
            System.out.println(p.getNombre() + " abordó el avión ");
            pasajerosAbordados++;

            // RF05: si tiene equipaje, agregar maleta a la pila
            if (p.isTieneEquipaje()) {
                double peso = Math.round((10 + Math.random() * 10) * 10.0) / 10.0;
                agregarEquipaje(new Maleta("M-" + p.getId(), peso));
            }
        } else {
            System.out.println("No hay pasajeros en la cola de seguridad.");
        }
    }

    // RF05 - Agregar maleta a la pila
    public void agregarEquipaje(Maleta m) {
        pilaEquipaje.push(m); // push() apila la maleta encima de las anteriores
        System.out.println("Equipaje agregado: " + m.getInfo());
    }

    // RF06 - Retirar maleta de la pila
    public void retirarEquipaje() {
        if (!pilaEquipaje.isEmpty()) {
            System.out.println("Descargando: " + pilaEquipaje.pop().getInfo()); // pop() saca la cima de la pila
            maletasProcesadas++;
        } else {
            System.out.println("No hay equipaje en la pila.");
        }
    }

    // RF09 - Mostrar estado actual del sistema
    public void mostrarEstado() {
        System.out.println("\n===== ESTADO DEL SISTEMA =====");
        System.out.println("Cola check-in   : " + colaCheckIn.size());
        System.out.println("Cola seguridad  : " + colaSeguridad.size());
        System.out.println("Pila equipaje   : " + pilaEquipaje.size());
        System.out.println("Abordados       : " + pasajerosAbordados + " / " + capacidadVuelo);
        System.out.println("==============================\n");
    }

    // RF10 - Reporte final
    public void generarReporte() {
        System.out.println("\n===== REPORTE FINAL =====");
        System.out.println("Pasajeros abordados : " + pasajerosAbordados);
        System.out.println("Maletas procesadas  : " + maletasProcesadas);
        System.out.println("=========================\n");
    }

    public static void main(String[] args) {
        Aeropuerto a = new Aeropuerto();

        // Registrar pasajeros (true = tiene equipaje)
        a.registrarPasajero(new Pasajero("Juan", "1", true));

        a.registrarPasajero(new Pasajero("Maria", "2", false));

        a.registrarPasajero(new Pasajero("Carlos", "3", true));

        a.registrarPasajero(new Pasajero("Ana", "4", true));

        a.registrarPasajero(new Pasajero("", "", false)); // Prueba validación datos vacíos

        a.mostrarEstado();

        // Atender check-in y abordar
        a.atenderCheckIn();
        a.atenderCheckIn();
        a.abordarPasajero();
        a.abordarPasajero();

        a.atenderCheckIn();
        a.atenderCheckIn();
        a.abordarPasajero();
        a.abordarPasajero(); // Este es rechazado: vuelo lleno

        a.mostrarEstado();

        // Descargar equipaje en orden LIFO
        while (!a.pilaEquipaje.isEmpty()) {
            a.retirarEquipaje();
        }

        a.generarReporte();
    }
}