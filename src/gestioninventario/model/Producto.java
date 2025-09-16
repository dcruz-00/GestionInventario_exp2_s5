package gestioninventario.model;

/**
 * Clase Producto
 * Representa un producto de la tienda con atributos básicos.
 */
public class Producto {
    private int id;
    private String nombre;
    private String descripcion;
    private double precio;
    private int stock;

    /**
     * Constructor de Producto.
     * @param id identificador único
     * @param nombre nombre del producto
     * @param descripcion breve descripción
     * @param precio precio unitario (>0)
     * @param stock cantidad disponible (>=0)
     */
    public Producto(int id, String nombre, String descripcion, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    /**
     * Actualiza el precio del producto.
     * @param nuevoPrecio nuevo precio (>0)
     */
    public void actualizarPrecio(double nuevoPrecio) {
        if (nuevoPrecio > 0) {
            this.precio = nuevoPrecio;
        }
    }

    /**
     * Actualiza el stock disponible.
     * @param nuevoStock nuevo valor de stock (>=0)
     */
    public void actualizarStock(int nuevoStock) {
        if (nuevoStock >= 0) {
            this.stock = nuevoStock;
        }
    }

    @Override
    public String toString() {
        return String.format("[%d] %s - %s | $%.2f | Stock: %d",
                id, nombre, descripcion, precio, stock);
    }
}
