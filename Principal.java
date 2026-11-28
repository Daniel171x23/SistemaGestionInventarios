import java.util.ArrayList;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        // Creamos una lista de tipo Producto (aquí ocurre la magia del polimorfismo)
        List<Producto> inventario = new ArrayList<>();

        // Instanciamos las subclases
        inventario.add(new Electronico("Laptop HP", 15000.50, 12));
        inventario.add(new Alimento("Manzana Roja", 15.00, "2024-12-31"));
        inventario.add(new Ropa("Camisa de Mezclilla", 450.00, "M"));
        inventario.add(new Electronico("Smartphone", 8000.00, 6));

        System.out.println("--- INVENTARIO DE LA TIENDA ---");
        
        // Recorremos la lista y llamamos al mismo método para todos
        // El programa sabrá automáticamente qué versión de mostrarDetalles() usar
        for (Producto p : inventario) {
            p.mostrarDetalles(); // ¡Esto es POLIMORFISMO!
        }
    }
}
