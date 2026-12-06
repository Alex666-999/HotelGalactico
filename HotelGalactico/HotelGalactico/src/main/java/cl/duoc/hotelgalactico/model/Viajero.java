package cl.duoc.hotelgalactico.model;

import java.util.Date;

public class Viajero {
    protected String nombre;
    protected String clan; //Es su apellido
    protected String IdGalactico; //Es su rut
    protected String planetOrigen;
    protected Date nacimiento;

    public Viajero(String nombre, String clan, String idGalactico, String planetOrigen, Date nacimiento) {
        this.nombre = nombre;
        this.clan = clan;
        IdGalactico = idGalactico;
        this.planetOrigen = planetOrigen;
        this.nacimiento = nacimiento;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getClan() {
        return clan;
    }

    public void setClan(String clan) {
        this.clan = clan;
    }

    public String getIdGalactico() {
        return IdGalactico;
    }

    public void setIdGalactico(String idGalactico) {
        IdGalactico = idGalactico;
    }

    public String getPlanetOrigen() {
        return planetOrigen;
    }

    public void setPlanetOrigen(String planetOrigen) {
        this.planetOrigen = planetOrigen;
    }

    public Date getNacimiento() {
        return nacimiento;
    }

    public void setNacimiento(Date nacimiento) {
        this.nacimiento = nacimiento;
    }
}
