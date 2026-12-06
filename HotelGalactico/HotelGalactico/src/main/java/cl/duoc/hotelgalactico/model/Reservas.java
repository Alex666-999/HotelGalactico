package cl.duoc.hotelgalactico.model;

public class Reservas {
    protected Viajero viajero;
    protected NaveEspacial nave;
    protected Habitacion habitacion;
    protected int cantDias;
    protected int costoTotal;


    public Reservas(Viajero viajero, NaveEspacial nave, Habitacion habitacion, int cantDias,int costoTotal) {
        this.viajero = viajero;
        this.nave = nave;
        this.habitacion = habitacion;
        this.cantDias = cantDias;
        this.costoTotal = costoTotal;
    }

    public Viajero getViajero() {
        return viajero;
    }

    public void setViajero(Viajero viajero) {
        this.viajero = viajero;
    }

    public NaveEspacial getNave() {
        return nave;
    }

    public void setNave(NaveEspacial nave) {
        this.nave = nave;
    }

    public Habitacion getHabitacion() {
        return habitacion;
    }

    public void setHabitacion(Habitacion habitacion) {
        this.habitacion = habitacion;
    }

    public int getCantDias() {
        return cantDias;
    }

    public void setCantDias(int cantDias) {
        this.cantDias = cantDias;
    }

    public int getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(int costoTotal) {
        this.costoTotal = costoTotal;
    }
}
