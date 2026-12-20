import java.util.Arrays;

public class SelectionSort {

    public MetricasOrdenamiento ordenar(int[] original) {
        if (original == null) {
            return new MetricasOrdenamiento(new int[0], 0, 0);
        }

        int[] datos = Arrays.copyOf(original, original.length);
        int comparaciones = 0;
        int intercambios = 0;

        for (int i = 0; i < datos.length - 1; i++) {
            int indiceMin = i;

            for (int j = i + 1; j < datos.length; j++) {
                comparaciones++;
                if (datos[j] < datos[indiceMin]) {
                    indiceMin = j;
                }
            }

            if (indiceMin != i) {
                int temp = datos[i];
                datos[i] = datos[indiceMin];
                datos[indiceMin] = temp;
                intercambios++;
            }
        }

        return new MetricasOrdenamiento(datos, comparaciones, intercambios);
    }
}
