import java.util.Arrays;

public class OrdenadorObjetosSelection {

    public ProductoTienda[] ordenarPorPrecio(ProductoTienda[] original) {
        if (original == null) {
            return new ProductoTienda[0];
        }

        ProductoTienda[] datos = Arrays.copyOf(original, original.length);

        for (int i = 0; i < datos.length - 1; i++) {
            int indiceMin = i;

            for (int j = i + 1; j < datos.length; j++) {
                if (datos[j].getPrecio() < datos[indiceMin].getPrecio()) {
                    indiceMin = j;
                }
            }

            if (indiceMin != i) {
                ProductoTienda temp = datos[i];
                datos[i] = datos[indiceMin];
                datos[indiceMin] = temp;
            }
        }

        return datos;
    }
}
