package cl.duoc.TeatroMoro_Exp3;

public class Descuento {
    private String tipo;
    private double porcentaje;
    private String descripcion;

    public Descuento(String tipo, double porcentaje, String descripcion) {
        this.tipo = tipo;
        this.porcentaje = porcentaje;
        this.descripcion = descripcion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(double porcentaje) {
        this.porcentaje = porcentaje;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
