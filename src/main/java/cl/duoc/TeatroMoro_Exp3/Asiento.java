package cl.duoc.TeatroMoro_Exp3;

public class Asiento {

    private final int numero;
    private final String fila;
    private boolean ocupado;
    private int idVenta;

    public Asiento(int numero, String fila) {
        this.numero = numero;
        this.fila = fila;
        this.ocupado = false;
        this.idVenta = 0;
    }

    public int getNumero() {
        return numero;
    }

    public String getFila() {
        return fila;
    }

    public boolean isOcupado() {
        return ocupado;
    }

    public void setOcupado(boolean ocupado) {
        this.ocupado = ocupado;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }
}
