package cl.duoc.hotelgalactico.model;

public class NaveEspacial {
    protected String codigoNave,modelo;

    public NaveEspacial(String codigoNave, String modelo) {
        this.codigoNave = codigoNave;
        this.modelo = modelo;
    }

    public String getCodigoNave() {
        return codigoNave;
    }

    public void setCodigoNave(String codigoNave) {
        this.codigoNave = codigoNave;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
}
