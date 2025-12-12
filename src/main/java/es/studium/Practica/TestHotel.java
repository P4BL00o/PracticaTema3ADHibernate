package es.studium.Practica;

import java.util.List;

public class TestHotel {

    public static void main(String[] args) {
        // Inicializamos el gestor
        HotelManager gestor = new HotelManager();
        System.out.println(">>> Conexión con Hibernate inicializada correctamente <<<");

        // 1. CREAR clientes con datos nuevos (terminados en N)
        System.out.println("\n>>> CREANDO CLIENTES...");
        Cliente cliente1 = new Cliente(0, "Pablon", "Gautier Gonzalezn", "pablon@ejemplo.com", "12345678N", "claven123");
        Cliente cliente2 = new Cliente(0, "Jorgen", "Gallardo Valverden", "jorgen@ejemplo.com", "23456789N", "claven456");
        gestor.crear(cliente1);
        gestor.crear(cliente2);
        System.out.println("Clientes creados e insertados en la base de datos.");

        // 2. LEER clientes
        System.out.println("\n>>> LEYENDO CLIENTES...");
        List<Cliente> clientes = gestor.leerClientes();
        for (Cliente c : clientes) {
            System.out.println("Cliente encontrado: " + c);
        }

        // 3. MODIFICAR un cliente (ejemplo: cambiar el email y la clave de Pablon)
        System.out.println("\n>>> MODIFICANDO CLIENTE...");
        Cliente nuevosDatos = new Cliente(0, "Pablon", "Gautier Gonzalezn", "pablonNuevo@ejemplo.com", "12345678N", "claven999");
        gestor.modificar(cliente1.getIdCliente(), nuevosDatos);
        System.out.println("Cliente con id " + cliente1.getIdCliente() + " modificado.");

        // Mostrar después de modificar
        System.out.println("\n>>> LISTADO TRAS MODIFICAR:");
        clientes = gestor.leerClientes();
        for (Cliente c : clientes) {
            System.out.println("Cliente: " + c);
        }

        // 4. ELIMINAR un cliente (ejemplo: eliminar a Jorgen)
        System.out.println("\n>>> ELIMINANDO CLIENTE...");
        gestor.eliminar(cliente2.getIdCliente());
        System.out.println("Cliente con id " + cliente2.getIdCliente() + " eliminado.");

        // Mostrar después de eliminar
        System.out.println("\n>>> LISTADO TRAS ELIMINAR:");
        clientes = gestor.leerClientes();
        for (Cliente c : clientes) {
            System.out.println("Cliente: " + c);
        }

        // Cerrar la conexión
        gestor.cerrar();
        System.out.println("\n>>> Conexión cerrada correctamente <<<");
    }
}