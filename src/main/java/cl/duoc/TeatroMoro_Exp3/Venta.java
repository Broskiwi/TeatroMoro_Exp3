package cl.duoc.TeatroMoro_Exp3;

public class Venta {

    //Atributos

    private int id;
    private int idCliente;
    private int numeroAsiento;
    private double precioFinal;

    //Constructor

    public Venta(int id, int idCliente, int numeroAsiento, double precioFinal) {
        this.id = id;
        this.idCliente = idCliente;
        this.numeroAsiento = numeroAsiento;
        this.precioFinal = precioFinal;
    }

    //Getters y Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getNumeroAsiento() {
        return numeroAsiento;
    }

    public void setNumeroAsiento(int numeroAsiento) {
        this.numeroAsiento = numeroAsiento;
    }

    public double getPrecioFinal() {
        return precioFinal;
    }

    public void setPrecioFinal(double precioFinal) {
        this.precioFinal = precioFinal;
    }

    @Override
    public String toString(){
        return "Venta{" +
                "id=" + id +
                ", idCliente=" + idCliente +
                ", numeroAsiento=" +  numeroAsiento +
                ", precioFinal=" + precioFinal +
                '}';
    }
}
