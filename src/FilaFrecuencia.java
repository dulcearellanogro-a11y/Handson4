public class FilaFrecuencia {

    public int clase;
    public int limiteInf;
    public int limiteSup;
    public int frecuencia;
    public double puntoMedio;
    public int fa;
    public double fr;
    public double fra;
    public double porcentaje;

    public FilaFrecuencia(int clase, int li, int ls, int frecuencia, double puntoMedio,
                          int fa, double fr, double fra) {
        this.clase = clase;
        this.limiteInf = li;
        this.limiteSup = ls;
        this.frecuencia = frecuencia;
        this.puntoMedio = puntoMedio;
        this.fa = fa;
        this.fr = fr;
        this.fra = fra;
        this.porcentaje = fr * 100.0;
    }
}
