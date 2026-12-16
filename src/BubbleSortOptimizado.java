import java.util.Arrays;

public class BubbleSortOptimizado {

    public MetricasOrdenamiento ordenar(int[] original) {
        int[] datos = Arrays.copyOf(original, original.length);
        int n = datos.length;
        int comparaciones = 0;
        int intercambios = 0;

        for (int i = 0; i < n - 1; i++) {
            boolean huboIntercambio = false;
            for (int j = 0; j < n - 1 - i; j++) {
                comparaciones++;
                if (datos[j] > datos[j + 1]) {
                    int temp = datos[j];
                    datos[j] = datos[j + 1];
                    datos[j + 1] = temp;
                    intercambios++;
                    huboIntercambio = true;
                }
            }
            if (!huboIntercambio) {
                break;
            }
        }
        return new MetricasOrdenamiento(datos, comparaciones, intercambios);
    }
}
