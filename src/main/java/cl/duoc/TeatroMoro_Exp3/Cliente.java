package cl.duoc.TeatroMoro_Exp3;

public class Cliente {

    private final int id;
    private String nombre;
    private String tipoCliente;
    private int edad;

    public Cliente(int id, String nombre, String tipoCliente, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.tipoCliente = tipoCliente;
        this.edad = edad;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoCliente() {
        return tipoCliente;
    }

    public void setTipoCliente(String tipoCliente) {
        this.tipoCliente = tipoCliente;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
}
