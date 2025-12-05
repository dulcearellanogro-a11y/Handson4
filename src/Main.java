import java.util.List;

 class TablaDeFrecuencia {

    public static void main(String[] args) {

        int[] datos = DataSet.getDatos();
        List<FilaFrecuencia> tabla = CalculadoraFrecuencia.calcularTabla(datos);

        ImprimirTabla.imprimir(tabla, datos.length);

        int amplitud = tabla.get(0).limiteSup - tabla.get(0).limiteInf + 1;

        double media = CalculadoraTendenciaCentral.calcularMedia(tabla, datos.length);
        double mediana = CalculadoraTendenciaCentral.calcularMediana(tabla, datos.length, amplitud);
        double moda = CalculadoraTendenciaCentral.calcularModa(tabla, amplitud);

        System.out.println("\n--- MEDIDAS DE TENDENCIA CENTRAL ---");
        System.out.printf("Media:   %.2f\n", media);
        System.out.printf("Mediana: %.2f\n", mediana);
        System.out.printf("Moda:    %.2f\n", moda);
    }
}
