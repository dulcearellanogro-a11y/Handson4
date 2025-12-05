import java.util.List;

public class CalculadoraTendenciaCentral {

    public static double calcularMedia(List<FilaFrecuencia> tabla, int n) {
        double suma = 0.0;
        for (FilaFrecuencia fila : tabla) {
            suma += fila.frecuencia * fila.puntoMedio;
        }
        return suma / n;
    }

    public static double calcularMediana(List<FilaFrecuencia> tabla, int n, int amplitud) {
        double mitad = n / 2.0;
        FilaFrecuencia claseMediana = null;
        int Fprev = 0;

        for (int i = 0; i < tabla.size(); i++) {
            if (tabla.get(i).fa >= mitad) {
                claseMediana = tabla.get(i);
                Fprev = (i == 0) ? 0 : tabla.get(i - 1).fa;
                break;
            }
        }

        if (claseMediana == null) return Double.NaN;

        double Li = claseMediana.limiteInf;
        double fi = claseMediana.frecuencia;

        return Li + ((mitad - Fprev) / fi) * amplitud;
    }

    public static double calcularModa(List<FilaFrecuencia> tabla, int amplitud) {
        int indexModal = 0;
        int maxF = -1;
        for (int i = 0; i < tabla.size(); i++) {
            if (tabla.get(i).frecuencia > maxF) {
                maxF = tabla.get(i).frecuencia;
                indexModal = i;
            }
        }

        FilaFrecuencia modaClase = tabla.get(indexModal);
        int fi = modaClase.frecuencia;
        int fPrev = (indexModal == 0) ? 0 : tabla.get(indexModal - 1).frecuencia;
        int fNext = (indexModal == tabla.size() - 1) ? 0 : tabla.get(indexModal + 1).frecuencia;

        double Li = modaClase.limiteInf;
        double numerator = fi - fPrev;
        double denominator = (fi - fPrev) + (fi - fNext);

        if (denominator == 0) return Li;

        return Li + (numerator / denominator) * amplitud;
    }
}
