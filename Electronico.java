// Subclase que hereda de Producto
public class Electronico extends Producto {
    private int garantiaMeses;

    public Electronico(String nombre, double precio, int garantiaMeses) {
        super(nombre, precio); // Llama al constructor de la clase padre
        this.garantiaMeses = garantiaMeses;
    }

    // Implementación del método abstracto (Polimorfismo)
    @Override
    public void mostrarDetalles() {
        System.out.println("💻 ELECTRÓNICO: " + nombre + " | Precio: $" + precio + " | Garantía: " + garantiaMeses + " meses");
    }
}
