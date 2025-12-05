import java.util.List;

public class ImprimirTabla {

    public static void imprimir(List<FilaFrecuencia> tabla, int n) {
        System.out.println("Clase | Límite de clase |  f  |  Xc  | Fa |  fr  |  fra | Porcentaje %");
        System.out.println("-----------------------------------------------------------------------");

        for (FilaFrecuencia f : tabla) {
            System.out.printf("%5d | %3d - %3d       | %3d | %5.1f | %3d | %.2f | %.2f | %6.2f%%\n",
                    f.clase, f.limiteInf, f.limiteSup,
                    f.frecuencia, f.puntoMedio, f.fa,
                    f.fr, f.fra, f.porcentaje);
        }

        System.out.println("-----------------------------------------------------------------------");
        System.out.printf("TOTAL   n = %d\n", n);
    }
}
