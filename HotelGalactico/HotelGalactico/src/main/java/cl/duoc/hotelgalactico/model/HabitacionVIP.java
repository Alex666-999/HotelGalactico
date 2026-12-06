package cl.duoc.hotelgalactico.model;

public class HabitacionVIP extends Habitacion{
    private boolean  accesosExclusivos, jacuzziGravitacional;

    public HabitacionVIP(int numHabitacion, int capacidadPasajero, boolean accesosExclusivos, boolean jacuzziGravitacional) {
        super(numHabitacion, capacidadPasajero);
        setAccesosExclusivos(accesosExclusivos);
        setJacuzziGravitacional(jacuzziGravitacional);
    }


    public boolean isAccesosExclusivos() {
        return accesosExclusivos;
    }

    public void setAccesosExclusivos(boolean accesosExclusivos) {
        this.accesosExclusivos = accesosExclusivos;
    }

    public boolean isJacuzziGravitacional() {
        return jacuzziGravitacional;
    }

    public void setJacuzziGravitacional(boolean jacuzziGravitacional) {
        this.jacuzziGravitacional = jacuzziGravitacional;
    }

    @Override
    public double precioFinal() {
        double precio = 30000;
        if (jacuzziGravitacional){
            precio +=5000;
        }
        if (accesosExclusivos){
            precio += 10000;
        }
        return precio;
    }
}
