// Subclase que hereda de Producto
public class Alimento extends Producto {
    private String fechaCaducidad;

    public Alimento(String nombre, double precio, String fechaCaducidad) {
        super(nombre, precio);
        this.fechaCaducidad = fechaCaducidad;
    }

    // Implementación del método abstracto (Polimorfismo)
    @Override
    public void mostrarDetalles() {
        System.out.println("🍎 ALIMENTO: " + nombre + " | Precio: $" + precio + " | Caduca: " + fechaCaducidad);
    }
}
