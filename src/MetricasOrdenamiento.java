import java.util.Arrays;

public class MetricasOrdenamiento {
    private final int[] datosOrdenados;
    private final int comparaciones;
    private final int movimientos;

    public MetricasOrdenamiento(int[] datosOrdenados, int comparaciones, int movimientos) {
        this.datosOrdenados = datosOrdenados;
        this.comparaciones = comparaciones;
        this.movimientos = movimientos;
    }

    public int[] getDatosOrdenados() {
        return datosOrdenados;
    }

    public int getComparaciones() {
        return comparaciones;
    }

    public int getMovimientos() {
        return movimientos;
    }

    public String resumenDatos() {
        return Arrays.toString(datosOrdenados);
    }
}
