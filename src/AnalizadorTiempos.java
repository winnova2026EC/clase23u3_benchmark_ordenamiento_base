public class AnalizadorTiempos {
    // TODO 2: Calcular el factor de aceleracion (speedup = tiempoLento / tiempoRapido)
    // evitando division por cero (retornar 0.0 si tiempoRapido <= 0.0),
    // e implementar algoritmoMasRapido(tBubble, tMerge, tQuick) retornando "Bubble", "Merge" o "Quick".
    public double calcularSpeedup(double tiempoLento, double tiempoRapido) {
        if (tiempoRapido <= 0.0) {
            return 0.0;
        }
        return tiempoLento / tiempoRapido;
    }

    public String algoritmoMasRapido(double tBubble, double tMerge, double tQuick) {
        if (tBubble <= tMerge && tBubble <= tQuick) {
            return "Bubble";
        } else if (tMerge <= tBubble && tMerge <= tQuick) {
            return "Merge";
        } else {
            return "Quick";
        }
    }
}
