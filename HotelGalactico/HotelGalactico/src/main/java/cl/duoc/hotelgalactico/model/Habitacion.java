package cl.duoc.hotelgalactico.model;

public abstract class Habitacion {
    protected int numHabitacion, capacidadPasajero;

    public Habitacion(int numHabitacion, int capacidadPasajero) {
        this.numHabitacion = numHabitacion;
        this.capacidadPasajero = capacidadPasajero;
    }

    public int getNumHabitacion() {
        return numHabitacion;
    }

    public void setNumHabitacion(int numHabitacion) {
        this.numHabitacion = numHabitacion;
    }

    public int getCapacidadPasajero() {
        return capacidadPasajero;
    }

    public void setCapacidadPasajero(int capacidadPasajero) {
        this.capacidadPasajero = capacidadPasajero;
    }

    public abstract double precioFinal();

}
