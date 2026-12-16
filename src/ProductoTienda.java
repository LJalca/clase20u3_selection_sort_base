import java.util.Locale;

public class ProductoTienda {
    private final String codigo;
    private final String nombre;
    private final double precio;

    public ProductoTienda(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return codigo + "-" + nombre + " ($" + String.format(Locale.US, "%.2f", precio) + ")";
    }
}
