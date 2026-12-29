import java.util.Arrays;

public class EjecutorBenchmark {
    private final AlgoritmosOrdenamiento algoritmos = new AlgoritmosOrdenamiento();

    // TODO 1: Medir el tiempo real en milisegundos usando System.nanoTime()
    // sobre una COPIA del arreglo base (Arrays.copyOf) para no alterar la entrada.
    // Algoritmo: "BUBBLE", "MERGE" o "QUICK". Retornar (fin - inicio) / 1_000_000.0.
    public double medirMs(int[] base, String algoritmo) {
        int[] copia = Arrays.copyOf(base, base.length);
        long inicio = System.nanoTime();
        if ("BUBBLE".equals(algoritmo)) {
            algoritmos.bubbleSort(copia);
        } else if ("MERGE".equals(algoritmo)) {
            algoritmos.mergeSort(copia);
        } else {
            algoritmos.quickSort(copia);
        }
        long fin = System.nanoTime();
        return (fin - inicio) / 1_000_000.0;
    }
}
