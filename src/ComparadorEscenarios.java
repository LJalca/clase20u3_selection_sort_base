public class ComparadorEscenarios {

    public void comparar(String nombreEscenario, int[] datos, BubbleSortOptimizado bubble, InsertionSort insertion) {
        MetricasOrdenamiento mBubble = bubble.ordenar(datos);
        MetricasOrdenamiento mInsertion = insertion.ordenar(datos);

        System.out.println("Escenario " + nombreEscenario + ": " + mInsertion.resumenDatos());
        System.out.println("  Bubble Opt. | comp=" + mBubble.getComparaciones() + ", intercambios=" + mBubble.getMovimientos());
        System.out.println("  Insertion   | comp=" + mInsertion.getComparaciones() + ", desplazamientos=" + mInsertion.getMovimientos());
    }
}
