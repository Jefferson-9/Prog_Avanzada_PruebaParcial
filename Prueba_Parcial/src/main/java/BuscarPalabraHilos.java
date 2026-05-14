public class BuscarPalabraHilos extends Thread {
    private int inicio;
    private int fin;
    private String[][] matrizDatos;
    private String palabra;
    private int contador = 0;
    private static int total = 0;

    public BuscarPalabraHilos(int inicio, int fin, String[][] matrizDatos, String palabra) {
        this.inicio = inicio;
        this.fin = fin;
        this.matrizDatos = matrizDatos;
        this.palabra = palabra;
    }

    @Override
    public void run() {
        // Ciclo externo para las filas
        for (int i = inicio; i <= fin; i++) {
            // CORRECCIÓN: El límite es la longitud de las columnas de la fila actual 'i'
            for (int j = 0; j < matrizDatos[i].length; j++) {

                if (palabra.equalsIgnoreCase(matrizDatos[i][j])) {
                    // El contador de instancia no necesita sincronización entre hilos
                    contador++;

                    // CORRECCIÓN: Bloqueo a nivel de clase para proteger la variable estática
                    synchronized (BuscarPalabraHilos.class) {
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