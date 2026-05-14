public class main {
    public static void main(String[] args) {

        String palabraBuscar = "Java";
        String[][] matrizDatos = new String[3][3];
        matrizDatos[0][0] = "Java";
        matrizDatos[0][1] = "Python";
        matrizDatos[0][2] = "Java";
        matrizDatos[1][0] = "C++";
        matrizDatos[1][1] = "Java";
        matrizDatos[1][2] = "Go";
        matrizDatos[2][0] = "Java";
        matrizDatos[2][1] = "Rust";
        matrizDatos[2][2] = "Java";

        BuscarPalabraHilos hilo1 = new BuscarPalabraHilos(0, 1, matrizDatos, palabraBuscar);
        BuscarPalabraHilos hilo2 = new BuscarPalabraHilos(1, 2, matrizDatos, palabraBuscar);
        BuscarPalabraHilos hilo3 = new BuscarPalabraHilos(2, 3, matrizDatos, palabraBuscar);

        hilo1.start();
        hilo2.start();
        hilo3.start();

        try{
            hilo1.join();
            hilo2.join();
            hilo3.join();
        } catch (Exception e) {
            System.out.println("Error " + e.getMessage());
        }

        System.out.println("Palabra buscada: " + palabraBuscar);
        System.out.println("Hilo1 encontro:" + hilo1.getContador());
        System.out.println("Hilo1 encontro:" + hilo2.getContador());
        System.out.println("Hilo1 encontro:" + hilo3.getContador());

        System.out.println("---------------------------------------");
        System.out.println("En total la palabra " + palabraBuscar + " aparece " + hilo1.getTotal() + " veces.");
    }
}
