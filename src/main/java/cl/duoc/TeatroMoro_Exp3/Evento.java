package cl.duoc.TeatroMoro_Exp3;

import java.util.ArrayList;
import java.util.List;

public class Evento {
    private int id;
    private String nombre;
    private List<Venta> listaVentas = new ArrayList<>();

    public Evento(int id, String nombre, List<Venta> listaVentas) {
        this.id = id;
        this.nombre = nombre;
        this.listaVentas = listaVentas;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Venta> getListaVentas() {
        return listaVentas;
    }

    public void setListaVentas(List<Venta> listaVentas) {
        this.listaVentas = listaVentas;
    }
}
