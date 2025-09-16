package gestioninventario.app;

import gestioninventario.model.Inventario;
import gestioninventario.vista.MenuPrincipal;

/**
 * Clase principal que ejecuta la app.
 */
public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();
        try (MenuPrincipal menu = new MenuPrincipal(inventario)) {
            menu.menuInteractivo();
        }
    }
}
