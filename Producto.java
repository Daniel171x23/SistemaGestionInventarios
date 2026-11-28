// Clase abstracta que define el comportamiento común de todos los productos
public abstract class Producto {
    // Atributos comunes (protected para que las subclases puedan usarlos)
    protected String nombre;
    protected double precio;

    // Constructor de la clase abstracta
    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    // Método abstracto: obliga a las subclases a implementarlo a su manera
    public abstract void mostrarDetalles();
    
    // Método concreto (común para todos)
    public double getPrecio() {
        return precio;
    }
}
