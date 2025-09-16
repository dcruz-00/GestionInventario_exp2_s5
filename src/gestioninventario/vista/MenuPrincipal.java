package gestioninventario.vista;

import gestioninventario.model.Inventario;
import gestioninventario.model.Producto;
import java.util.Scanner;

/**
 * Clase MenuPrincipal
 * Representa la interfaz de usuario en consola.
 */
public class MenuPrincipal implements AutoCloseable {

    private final Scanner scanner = new Scanner(System.in);
    private final Inventario inventario;

    public MenuPrincipal(Inventario inventario) {
        this.inventario = inventario;
    }

    /**
     * Inicia el menú interactivo para la gestión del inventario.
     */
    public void menuInteractivo() {
        int opcionMenu = -1;
        System.out.println("..:: Bienvenido a nuestra Tienda! ::..");

        do {
            mostrarMenu();
            if (scanner.hasNextInt()) {
                opcionMenu = scanner.nextInt();
                scanner.nextLine(); // limpiar buffer

                switch (opcionMenu) {
                    case 0 -> ejecutarPruebasManual();
                    case 1 -> inventario.generarInforme();
                    case 2 -> inventario.ingresarProducto();
                    case 3 -> inventario.eliminarProducto();
                    case 4 -> inventario.actualizarInformacion();
                    case 5 -> {
                        if (inventario.buscarProductoPorNombre() == null) {
                            System.out.println("Producto no encontrado.");
                        }
                    }
                    case 6 -> {
                        if (inventario.buscarProductoPorId() == null) {
                            System.out.println("Producto no encontrado.");
                        }
                    }
                    case 7 -> System.out.println("Saliendo del sistema...");
                    default -> System.out.println("Opcion no valida.");
                }
            } else {
                System.out.println("Entrada no valida. Ingrese un numero.");
                scanner.nextLine();
            }
        } while (opcionMenu != 7);
    }

    private void mostrarMenu() {
        String[] opcionesMenu = {
            "------------------------",
            "1) Mostrar productos disponibles.",
            "2) Agregar productos.",
            "3) Eliminar productos.",
            "4) Actualizar informacion de producto.",
            "5) Buscar productos por Nombre.",
            "6) Buscar productos por ID.",
            "7) Salir del programa.",
            "------------------------"
        };

        for (String opcion : opcionesMenu) {
            System.out.println(opcion);
        }
    }

    /**
     * Método de prueba que ejecuta pruebas unitarias y de integración, con el fin de testear componentes esenciales de nuestro sistema.
     */
    private void ejecutarPruebasManual() {
    System.out.println("\n== INICIANDO PRUEBAS MANUALES ==");

    // ========================
    // PRUEBAS UNITARIAS
    // ========================
    System.out.println("\n-- PRUEBAS UNITARIAS --");

    // 1) Crear producto y verificar atributos
    Producto p = new Producto(100, "Traje de banio Test", "Prueba", 500.0, 10);
    System.out.println("Producto creado: " + p);

    // 2) Actualizar precio
    p.actualizarPrecio(550.0);
    System.out.println("Precio actualizado: " + p.getPrecio());

    // 3) Actualizar stock
    p.actualizarStock(15);
    System.out.println("Stock actualizado: " + p.getStock());

    // ========================
    // PRUEBAS DE INTEGRACIÓN
    // ========================
    System.out.println("\n-- PRUEBAS DE INTEGRACION --");

    // 4) Agregar producto al inventario
    inventario.agregarProducto(p);
    System.out.println("Producto agregado al inventario.");
    inventario.generarInforme();

    // 5) Buscar producto por ID
    Producto buscadoId = inventario.buscarProductoPorId();
    if (buscadoId != null) {
        System.out.println("Busqueda por ID exitosa: " + buscadoId);
    }

    // 6) Buscar producto por nombre
    Producto buscadoNombre = inventario.buscarProductoPorNombre();
    if (buscadoNombre != null) {
        System.out.println("Busqueda por nombre exitosa: " + buscadoNombre);
    }

    // 7) Actualizar información desde inventario
    System.out.println("\nActualizando precio y stock desde inventario...");
    inventario.actualizarInformacion();
    inventario.generarInforme();

    // 8) Eliminar producto
    inventario.eliminarProducto();
    System.out.println("Producto eliminado del inventario.");
    inventario.generarInforme();

    System.out.println("\n== PRUEBAS MANUALES FINALIZADAS ==");
}


    @Override
    public void close() {
        scanner.close();
    }
}
