package cl.duoc.hotelgalactico.model;

public class HabitacionEstandar extends Habitacion{

    public HabitacionEstandar(int numHabitacion, int capacidadPasajero) {
        super(numHabitacion, capacidadPasajero);
    }

    @Override
    public double precioFinal() {
        double precio = 15000;
        return precio;
    }
}
