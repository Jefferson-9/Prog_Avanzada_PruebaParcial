public class BuscarPalabraHilos extends Thread{
    private int inicio;
    private int fin;
    private String[][] matrizDatos;
    private String palabra;
    private int contador = 0;
    private static int total;

    public BuscarPalabraHilos(int inicio, int fin, String[][] matrizDatos, String palabra){
        this.inicio = inicio;
        this.fin = fin;
        this.matrizDatos = matrizDatos;
        this.palabra = palabra;
    }
    public void run() {
        for(int i = inicio; i <= fin; i++){
            for(int j = 0; j < fin; j++){
                if(palabra.equalsIgnoreCase(matrizDatos[i][j])){
                    synchronized (this) {
                        contador++;
                        total++;
                    }
                }

            }
        }
    }

    public int getContador() {
        return contador;
    }

    public int getTotal() {
        return total;
    }
}
