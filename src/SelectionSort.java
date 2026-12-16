import java.util.Arrays;

public class SelectionSort {

    // TODO 1: Implementar Selection Sort ascendente contando comparaciones e intercambios.
    // - Copiar original en un nuevo arreglo datos.
    // - En cada pasada i (0 hasta n - 2), buscar indiceMin desde j = i + 1 hasta n - 1.
    // - Incrementar comparaciones en cada evaluacion (datos[j] < datos[indiceMin]).
    // - Solo si indiceMin != i, intercambiar datos[i] con datos[indiceMin] e incrementar intercambios.
    // - Retornar new MetricasOrdenamiento(datos, comparaciones, intercambios).
    public MetricasOrdenamiento ordenar(int[] original) {
        int[] datos = Arrays.copyOf(original, original.length);
        return new MetricasOrdenamiento(datos, 0, 0);
    }
}
