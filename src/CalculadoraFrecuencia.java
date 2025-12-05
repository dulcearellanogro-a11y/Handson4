import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CalculadoraFrecuencia {

    public static List<FilaFrecuencia> calcularTabla(int[] datos) {
        Arrays.sort(datos);

        int n = datos.length;
        int min = datos[0];
        int max = datos[n - 1];

        int k = (int) Math.ceil(1 + 3.322 * Math.log10(n));
        int rango = max - min + 1;
        int amplitud = (int) Math.ceil((double) rango / k);

        List<FilaFrecuencia> tabla = new ArrayList<>();
        int li = min;
        int faAcum = 0;
        double fraAcum = 0.0;

        for (int i = 1; i <= k; i++) {
            int ls = li + amplitud - 1;
            int f = 0;
            for (int v : datos) {
                if (v >= li && v <= ls) f++;
            }

            double pm = (li + ls) / 2.0;
            faAcum += f;
            double fr = (double) f / n;
            fraAcum += fr;

            tabla.add(new FilaFrecuencia(i, li, ls, f, pm, faAcum, fr, fraAcum));

            li = ls + 1;
        }

        return tabla;
    }
}
