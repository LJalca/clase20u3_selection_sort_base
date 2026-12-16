import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        BubbleSortOptimizado bubble = new BubbleSortOptimizado();
        InsertionSort insertion = new InsertionSort();
        SelectionSort selection = new SelectionSort();
        ComparadorEscenarios comparador = new ComparadorEscenarios();
        VerificadorEstabilidad verificador = new VerificadorEstabilidad();
        OrdenadorObjetosSelection ordenadorObj = new OrdenadorObjetosSelection();

        int[] aleatorio = {8, 3, 5, 1, 9, 2};
        comparador.comparar("Aleatorio", aleatorio, bubble, insertion);
        MetricasOrdenamiento mSelAle = selection.ordenar(aleatorio);
        System.out.println("  Selection   | comp=" + mSelAle.getComparaciones()
                + ", intercambios=" + mSelAle.getMovimientos() + " -> " + mSelAle.resumenDatos());

        int[] invertido = {6, 5, 4, 3, 2, 1};
        comparador.comparar("Invertido", invertido, bubble, insertion);
        MetricasOrdenamiento mSelInv = selection.ordenar(invertido);
        System.out.println("  Selection   | comp=" + mSelInv.getComparaciones()
                + ", intercambios=" + mSelInv.getMovimientos() + " -> " + mSelInv.resumenDatos());

        RegistroNota[] acta = {
            new RegistroNota("Ana", 9.0),
            new RegistroNota("Luis", 7.5),
            new RegistroNota("Carla", 9.0),
            new RegistroNota("Mateo", 8.0)
        };
        System.out.println("Estabilidad notas (Clase 19): " + Arrays.toString(verificador.ordenarPorNotaEstable(acta)));

        ProductoTienda[] catalogo = {
            new ProductoTienda("P01", "Teclado", 32.50),
            new ProductoTienda("P02", "Mouse", 14.00),
            new ProductoTienda("P03", "Monitor", 185.00),
            new ProductoTienda("P04", "Cable USB", 6.50)
        };
        System.out.println("Catalogo por precio (Selection): " + Arrays.toString(ordenadorObj.ordenarPorPrecio(catalogo)));
    }
}
