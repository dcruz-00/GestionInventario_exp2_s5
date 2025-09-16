package gestioninventario.model;

import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Clase Inventario
 * Gestiona productos mediante operaciones CRUD.
 */
public class Inventario {

    private final Scanner scanner = new Scanner(System.in);
    private final HashMap<Integer, Producto> productos;

    public Inventario() {
        productos = new HashMap<>();
        productos.put(1, new Producto(1, "Polera Basica Hombre", "Linda polera blanca", 14990, 8));
        productos.put(2, new Producto(2, "Jeans Skinny Mujer", "Lindo Jeans", 39990, 10));
        productos.put(3, new Producto(3, "Chaqueta de Cuero", "Buena chaqueta", 79990, 3));
        productos.put(4, new Producto(4, "Zapatillas Air Max", "Zapatillas deportivas", 89990, 6));
        productos.put(5, new Producto(5, "Vestido Estampado", "Vestido formal lindo", 29990, 12));
        productos.put(6, new Producto(6, "Poleron Oversize", "Poleron de algodon", 34990, 7));
    }

    /**
     * Genera por pantalla un informe de todos los productos en el inventario.
     */
    public void generarInforme() {
        System.out.println("\n== INFORME DE PRODUCTOS ==");
        if (productos.isEmpty()) {
            System.out.println("No hay productos disponibles.");
        } else {
            for (Producto p : productos.values()) {
                System.out.println(p);
            }
        }
    }

    /**
     * Agrega un producto al inventario.
     * @param producto producto a agregar
     */
    public void agregarProducto(Producto producto) {
        productos.put(producto.getId(), producto);
    }

    /**
     * Permite ingresar un nuevo producto desde consola con validaciones.
     */
    public void ingresarProducto() {
        try {
            System.out.println("\n== AGREGAR PRODUCTO ==");

            System.out.print("Ingrese el ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            if (productos.containsKey(id)) {
                System.out.println("El ID ya existe. Intente con otro.");
                return;
            }

            System.out.print("Ingrese el nombre del producto: ");
            String nombre = scanner.nextLine();

            System.out.print("Ingrese la descripcion del producto: ");
            String descripcion = scanner.nextLine();

            double precio;
            do {
                System.out.print("Ingrese el precio del producto (>0): ");
                precio = scanner.nextDouble();
                if (precio <= 0) {
                    System.out.println("Precio invalido. Debe ser mayor a 0.");
                }
            } while (precio <= 0);

            int stock;
            do {
                System.out.print("Ingrese el stock del producto (>=0): ");
                stock = scanner.nextInt();
                if (stock < 0) {
                    System.out.println("Stock invalido. No puede ser negativo.");
                }
            } while (stock < 0);
            scanner.nextLine();

            Producto nuevo = new Producto(id, nombre, descripcion, precio, stock);
            agregarProducto(nuevo);
            System.out.println("Producto agregado con exito.");
        } catch (InputMismatchException e) {
            System.out.println("Entrada invalida. Intente nuevamente con numeros.");
            scanner.nextLine();
        }
    }

    /**
     * Elimina un producto por su ID.
     */
    public void eliminarProducto() {
        try {
            System.out.print("\nIngrese el ID del producto a eliminar: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            if (productos.remove(id) != null) {
                System.out.println("Producto eliminado.");
            } else {
                System.out.println("No existe producto con ese ID.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada invalida. Debe ingresar un numero.");
            scanner.nextLine();
        }
    }

    /**
     * Actualiza el precio o stock de un producto existente.
     */
    public void actualizarInformacion() {
        try {
            System.out.print("\nIngrese el ID del producto a actualizar: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            Producto p = productos.get(id);

            if (p == null) {
                System.out.println("No se encontro el producto.");
                return;
            }

            System.out.println("Producto encontrado: " + p);
            System.out.println("1) Actualizar precio");
            System.out.println("2) Actualizar stock");
            int opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> {
                    double nuevoPrecio;
                    do {
                        System.out.print("Ingrese el nuevo precio (>0): ");
                        nuevoPrecio = scanner.nextDouble();
                    } while (nuevoPrecio <= 0);
                    p.actualizarPrecio(nuevoPrecio);
                    System.out.println("Precio actualizado.");
                }
                case 2 -> {
                    int nuevoStock;
                    do {
                        System.out.print("Ingrese el nuevo stock (>=0): ");
                        nuevoStock = scanner.nextInt();
                    } while (nuevoStock < 0);
                    p.actualizarStock(nuevoStock);
                    System.out.println("Stock actualizado.");
                }
                default -> System.out.println("Opcion no valida.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada invalida. Debe ingresar un numero.");
            scanner.nextLine();
        }
    }

    /**
     * Busca un producto por su nombre (ignora mayúsculas/minúsculas).
     * @return el producto encontrado o null
     */
    public Producto buscarProductoPorNombre() {
        System.out.print("\nIngrese el nombre del producto: ");
        String nombreBuscar = scanner.nextLine();

        for (Producto p : productos.values()) {
            if (p.getNombre().equalsIgnoreCase(nombreBuscar)) {
                System.out.println("Producto encontrado: " + p);
                return p;
            }
        }
        return null;
    }

    /**
     * Busca un producto por su ID.
     * @return el producto encontrado o null
     */
    public Producto buscarProductoPorId() {
        try {
            System.out.print("\nIngrese el ID del producto: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            Producto p = productos.get(id);
            if (p != null) {
                System.out.println("Producto encontrado: " + p);
                return p;
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada invalida. Debe ingresar un numero.");
            scanner.nextLine();
        }
        return null;
    }
}
