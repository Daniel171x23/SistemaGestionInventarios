// Subclase que hereda de Producto
public class Ropa extends Producto {
    private String talla;

    public Ropa(String nombre, double precio, String talla) {
        super(nombre, precio);
        this.talla = talla;
    }

    // Implementación del método abstracto (Polimorfismo)
    @Override
    public void mostrarDetalles() {
        System.out.println("👕 ROPA: " + nombre + " | Precio: $" + precio + " | Talla: " + talla);
    }
}
