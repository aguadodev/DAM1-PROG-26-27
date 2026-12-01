package ud3.ejemplos;

import java.util.Arrays;
import java.util.Random;

public class Matrices {
    public static void main(String[] args) {
        
        int datos[][] = matrizAleatoria(5, 5);

        imprimir(datos);

        imprimirDiagonalPrincipal(datos);





        System.out.println("datos: " + datos);
        System.out.println("Arrays.toString(datos): " + Arrays.toString(datos));
        System.out.println("Arrays.deepToString(datos): " + Arrays.deepToString(datos));

        System.out.println("Fin de Programa");

    }












    public static void imprimir(int[][] datos) {
        for (int i = 0; i < datos.length; i++) {
            for (int j = 0; j < datos[i].length; j++)
                System.out.printf("%4d", datos[i][j]);
            System.out.println();
        }
    }

    public static int[][] matrizAleatoria(int numFilas, int numCols) {
        Random rnd = new Random();
        int t[][] = new int[numFilas][numCols];
        for (int i = 0; i < t.length; i++)
            for (int j = 0; j < t[i].length; j++)
                t[i][j] = rnd.nextInt(10) + 1;
        return t;
    }
}
