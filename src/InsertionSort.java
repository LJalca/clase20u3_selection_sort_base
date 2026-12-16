import java.util.Arrays;

public class InsertionSort {

    public MetricasOrdenamiento ordenar(int[] original) {
        int[] datos = Arrays.copyOf(original, original.length);
        int comparaciones = 0;
        int desplazamientos = 0;

        for (int i = 1; i < datos.length; i++) {
            int clave = datos[i];
            int j = i - 1;
            while (j >= 0) {
                comparaciones++;
                if (datos[j] > clave) {
                    datos[j + 1] = datos[j];
                    desplazamientos++;
                    j--;
                } else {
                    break;
                }
            }
            datos[j + 1] = clave;
        }
        return new MetricasOrdenamiento(datos, comparaciones, desplazamientos);
    }
}
