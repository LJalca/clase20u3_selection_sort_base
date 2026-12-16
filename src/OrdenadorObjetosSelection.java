import java.util.Arrays;

public class OrdenadorObjetosSelection {

    // TODO 2: Ordenar una copia del arreglo de ProductoTienda por su atributo precio (menor a mayor)
    // aplicando el algoritmo Selection Sort:
    // - Usar getPrecio() en la comparacion datos[j].getPrecio() < datos[indiceMin].getPrecio().
    // - Intercambiar solo cuando indiceMin != i al cierre de la pasada.
    // - Retornar el nuevo arreglo ordenado.
    public ProductoTienda[] ordenarPorPrecio(ProductoTienda[] original) {
        return Arrays.copyOf(original, original.length);
    }
}
