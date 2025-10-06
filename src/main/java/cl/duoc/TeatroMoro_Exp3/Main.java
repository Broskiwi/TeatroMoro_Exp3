package cl.duoc.TeatroMoro_Exp3;

public class Main {

    public static void main(String[] args) {
        SistemaTeatro sistema = new SistemaTeatro();

        //Crear evento
        sistema.agregarEvento(1, "Los Rugrats - Live Action");

        //Agregar descuentos
        sistema.agregarDescuento("Estudiante", 0.10, "Descuento para estudiantes");
        sistema.agregarDescuento("Tercera edad", 0.15, "Descuento para Tercera edad");

        //Agregar clientes
        sistema.agregarCliente("Juan", "Tercera Edad", 61);
        sistema.agregarCliente("Ana", "Estudiante", 21);

        //Prueba 1: Agregar venta
        sistema.registrarVenta(1, 1, 10000, 1);
        sistema.registrarVenta(2, 2, 10000, 1);

        //Prueba 2: Agregar venta con asiento ocupado (error esperado)
        sistema.registrarVenta(1, 1, 10000, 1);

        //Prueba 3: Actualizar cliente
        sistema.actualizarCliente(1, "Juanito", "Regular", 63);

        //Prueba 4: Verificar integridad
        sistema.verificarIntegridadDatos();

        //Prueba 5: Eliminar venta
        sistema.eliminarVenta(1);

        //Prueba 6: Verificar integridad después de eliminar venta
        sistema.verificarIntegridadDatos();

        //Prueba 7: Datos invalidos
        sistema.actualizarCliente(1, "", "Regular", 150);

        //Prueba 8: Eliminar cliente con ventas
        sistema.eliminarCliente(2);

        sistema.mostrarVentas();
    }
}