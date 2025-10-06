package cl.duoc.TeatroMoro_Exp3;

import java.awt.*;
import java.util.ArrayList;

public class SistemaTeatro {

    //Arreglos
    private Asiento[] asientos = new Asiento[100];
    private Cliente[] clientes = new Cliente[100];
    private Venta[] ventas = new Venta[100];

    //ArrayLists
    private ArrayList<Evento> eventos;
    private ArrayList<Descuento> descuentos;

    //Contadores para controlar posiciones en los arreglos
    private int contadorClientes = 0;
    private int contadorVentas = 0;

    //Variables estaticas constantes de descuento
    private static final double DESCUENTO_ESTUDIANTE = 0.10;
    private static final double DESCUENTO_TERCERA_EDAD = 0.15;

    public SistemaTeatro() {
        this.eventos = new ArrayList<>();
        this.descuentos = new ArrayList<>();
        inicializarAsientos();
    }

    //Metodo inicializador
    public void inicializarAsientos(){
        int numero = 1;
        String[] filas = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J"};
        for (String fila : filas){
            for (int i = 1; i <= 10; i++) {
                assert asientos != null;
                asientos[numero - 1] = new Asiento(numero,fila);
                numero++;
            }
        }
    }

    //Métodos del sistema

    public boolean validarDatosVenta(int idCliente, int numAsiento, double precioBase){
        if (idCliente <= 0){
            System.out.println("Error: ID de cliente invalido");
            return false;
        }
        if (numAsiento < 1 || numAsiento > 100){
            System.out.println("Error: Número de asiento fuera de rango (1-100)");
            return false;
        }
        if (precioBase <= 0){
            System.out.println("Error: Precio debe ser mayor a 0");
            return false;
        }
        return true;
    }

    public void agregarCliente(String nombre, String tipoCliente, int edad) {
        contadorClientes++;
        clientes[contadorClientes - 1] = new Cliente(contadorClientes, nombre, tipoCliente, edad);
        System.out.println("Cliente agregado: " + nombre);
    }

    public Cliente buscarClienteporId(int id){
        for (int i = 0; i < contadorClientes; i++){
            if (clientes[i] != null && clientes[i].getId() == id){
                return clientes[i];
            }
        }
        return null;
    }

    public Asiento buscarAsientoporNumero(int numero){
        for (Asiento a : asientos){
            if (a.getNumero() == numero){
                return a;
            }
        }
        return null;
    }

    public Evento buscarEventoporId(int id){
        for (Evento e : eventos){
            if (e.getId() == id){
                return e;
            }
        }
        return null;
    }

    private double calcularPrecioFinal(Cliente cliente, double precioBase){
        double descuento = 0.0;

        if (cliente.getTipoCliente().equalsIgnoreCase("Estudiante")) {
            descuento = DESCUENTO_ESTUDIANTE;
        } else if (cliente.getTipoCliente().equalsIgnoreCase("Tercera edad")) {
            descuento = DESCUENTO_TERCERA_EDAD;
        }
        return precioBase * (1 - descuento);
    }

    public void registrarVenta(int idCliente, int numAsiento, double precioBase, int idEvento){

        if (!validarDatosVenta(idCliente,numAsiento,precioBase)){
            return;
        }

        Cliente cliente = buscarClienteporId(idCliente);
        Asiento asiento = buscarAsientoporNumero(numAsiento);
        Evento evento = buscarEventoporId(idEvento);

        if (cliente == null){
            System.out.println("Error: Cliente no encontrado");
            return;
        }
        if (asiento == null){
            System.out.println("Error: Asiento no encontrado");
            return;
        }
        if (asiento.isOcupado()){
            System.out.println("Error: Asiento ocupado");
            return;
        }
        if (evento == null){
            System.out.println("Error: Evento no encontrado");
            return;
        }

        double precioFinal = calcularPrecioFinal(cliente, precioBase);
        contadorVentas++;
        Venta venta = new Venta(contadorVentas, idCliente, numAsiento, precioFinal);

        ventas[contadorVentas - 1] = venta;
        asiento.setOcupado(true);
        asiento.setIdVenta(contadorVentas);

        evento.getListaVentas().add(venta);

        System.out.println("Venta registrada correctamente. Precio final: " + precioFinal);
    }

    public boolean actualizarVenta(int idVenta, int nuevoIdCliente, int nuevoNumAsiento){
        for (int i = 0; i < contadorVentas; i++){
            if (ventas[i] != null && ventas[i].getId() == idVenta){
                Cliente cliente = buscarClienteporId(nuevoIdCliente);
                if (cliente == null){
                    System.out.println("Error: Nuevo cliente no existe");
                    return false;
                }

                Asiento nuevoAsiento = buscarAsientoporNumero(nuevoNumAsiento);
                if (nuevoAsiento == null || (nuevoAsiento.isOcupado()) && nuevoAsiento.getIdVenta() != idVenta){
                    System.out.println("Error: Nuevo asiento no disponible");
                    return false;
                }

                Asiento asientoAnterior = buscarAsientoporNumero(ventas[i].getNumeroAsiento());
                if (asientoAnterior != null){
                    asientoAnterior.setOcupado(false);
                    asientoAnterior.setIdVenta(0);
                }

                ventas[i].setIdCliente(nuevoIdCliente);
                ventas[i].setId(idVenta);

                System.out.println("Venta actualizada exitosamente");
                return true;
            }
        }
        System.out.println("Error: Venta no encontrado");
        return false;
    }

    public boolean eliminarVenta(int idVenta){
        for (int i = 0; i < contadorVentas; i++){
            if (ventas[i] != null && ventas[i].getId() == idVenta){
                Asiento asiento = buscarAsientoporNumero(ventas[i].getNumeroAsiento());
                if (asiento != null){
                    asiento.setOcupado(false);
                    asiento.setIdVenta(0);
                }
                ventas[i] = null;
                compactarArregloVentas();
                contadorVentas--;
                System.out.println("Venta eliminada correctamente");
                return true;
            }
        }
        System.out.println("Error: Venta no encontrada");
        return false;
    }

    public boolean actualizarCliente(int id, String nuevoNombre, String nuevoTipo, int nuevaEdad){
        Cliente cliente = buscarClienteporId(id);
        if (cliente == null){
            System.out.println("Error: cliente no encontrado");
            return false;
        }

        if (nuevoNombre == null || nuevoNombre.trim().isEmpty()){
            System.out.println("Error: Nombre inválido");
            return false;
        }

        if (nuevaEdad < 0 || nuevaEdad > 100){
            System.out.println("Error: Edad inválida");
            return false;
        }
        cliente.setNombre(nuevoNombre);
        cliente.setTipoCliente(nuevoTipo);
        cliente.setEdad(nuevaEdad);
        System.out.println("Cliente actualizado exitosamente");
        return true;
    }

    public boolean eliminarCliente(int idCliente){
        if(tieneVentasAsociadas(idCliente)){
            System.out.println("Error: No se puede eliminar cliente con ventas asociadas");
            return false;
        }

        for (int i= 0; i < contadorClientes; i++){
            if (clientes[i] != null && clientes[i].getId() == idCliente){
                clientes[i] = null;
                compactarArregloClientes();
                contadorClientes--;
                System.out.println("Cliente eliminado exitosamente");
                return true;
            }
        }
        System.out.println("Error: Cliente no encontrado");
        return false;
    }

    public void compactarArregloClientes(){
        int posicion = 0;
        for (int i = 0; i < clientes.length; i++){
            if (clientes[i] != null){
                clientes[posicion] = clientes[i];
                posicion++;
            }
        }
        for (int i = posicion; i < clientes.length; i++){
            clientes[i] = null;
        }
    }

    public void compactarArregloVentas(){
        int posicion = 0;
        for (int i = 0; i < ventas.length; i++){
            if (ventas[i] != null){
                ventas[posicion] = ventas[i];
                posicion++;
            }
        }
        for (int i = posicion; i < ventas.length; i++){
            ventas[i] = null;
        }
    }

    public void agregarEvento(int id, String nombre){
        Evento nuevoEvento = new Evento(id, nombre, new ArrayList<>());
        eventos.add(nuevoEvento);
        System.out.println("Evento agregado: " + nombre);
    }

    public void agregarDescuento(String tipo, double porcentaje, String descripcion){
        Descuento desc = new Descuento(tipo, porcentaje, descripcion);
        descuentos.add(desc);
        System.out.println("Descuento agregado: " + tipo + " - " + porcentaje * 100 + "%");
    }

    public void eliminarDescuento(String tipo){
        descuentos.removeIf(descuento -> descuento.getTipo().equalsIgnoreCase(tipo));
        System.out.println("Descuento eliminado: " + tipo);
    }

    public boolean verificarIntegridadDatos(){
        System.out.println("=== Validando integridad de los datos ===");
        boolean todoOk = true;

        for (int i = 0; i < contadorVentas; i++){
            if (ventas[i] != null){
                Cliente c = buscarClienteporId(ventas[i].getIdCliente());
                if (c == null){
                    System.out.println("Error: Venta " + ventas[i].getId() + " tiene cliente inexistente");
                    todoOk = false;
                }

                Asiento a = buscarAsientoporNumero(ventas[i].getNumeroAsiento());
                if (a != null && a.getIdVenta() != ventas[i].getId()){
                    System.out.println("Error: Asiento inconsistente: " + ventas[i].getNumeroAsiento());
                    todoOk = false;
                }
            }
        }
        if (todoOk){
            System.out.println("Integridad de datos verificada correctamente");
        }
        return todoOk;
    }

    public boolean tieneVentasAsociadas(int idCliente){
        for (int i = 0; i < contadorVentas; i++){
            if (ventas[i] != null && ventas[i].getIdCliente() == idCliente){
                return true;
            }
        }
        return false;
    }

    public void mostrarVentas(){
        System.out.println("=== Ventas Registradas ===");
        for (int i = 0; i < contadorVentas; i++){
            System.out.println(ventas[i]);
        }
    }
}
