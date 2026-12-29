import java.util.Arrays;

public class BuscadorCatalogo {
    private final AlgoritmosOrdenamiento algoritmos = new AlgoritmosOrdenamiento();

    // TODO 3: Ordenar una copia del arreglo de codigos usando algoritmos.quickSort(copia)
    // y aplicar busqueda binaria iterativa para ubicar codigoObjetivo.
    // Retornar el indice en el arreglo ordenado, o -1 si no existe.
    public int ordenarYBuscar(int[] codigos, int codigoObjetivo) {
        int[] copia = Arrays.copyOf(codigos, codigos.length);
        algoritmos.quickSort(copia);
        int izquierda = 0;
        int derecha = copia.length - 1;
        while (izquierda <= derecha) {
            int medio = izquierda + (derecha - izquierda) / 2;
            if (copia[medio] == codigoObjetivo) {
                return medio;
            } else if (copia[medio] < codigoObjetivo) {
                izquierda = medio + 1;
            } else {
                derecha = medio - 1;
            }
        }
        return -1;
    }
}
