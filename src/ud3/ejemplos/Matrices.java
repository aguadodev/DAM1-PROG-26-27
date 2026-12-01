package ud3.ejemplos;

import java.util.Random;

import ud2.Util;
import ud3.ArraysUtil;

public class Matrices {
    public static void main(String[] args) {
        
        System.out.println("Matriz Cuadrada");
        int matrizCuadrada[][] = matrizAleatoria(5, 5);
        imprimir(matrizCuadrada);
        imprimirDiagonalPrincipal(matrizCuadrada);
        int[] diagonalSecundaria = elementosDiagonalSecundaria(matrizCuadrada);  
        ArraysUtil.imprimir(diagonalSecundaria);      

        System.out.println("Matriz Horizontal");
        int matrizHorizontal[][] = matrizAleatoria(3, 5);
        imprimir(matrizHorizontal);
        imprimirDiagonalPrincipal(matrizHorizontal);
        ArraysUtil.imprimir(elementosDiagonalSecundaria(matrizHorizontal));

        System.out.println("Matriz Vertical");
        int matrizVertical[][] = matrizAleatoria(5, 2);
        imprimir(matrizVertical);
        imprimirDiagonalPrincipal(matrizVertical);
        ArraysUtil.imprimir(elementosDiagonalSecundaria(matrizVertical));





        //int[] diagonal = elementosDiagonalPrincipal(datos);

        //int suma = sumarDiagonalSecundaria(datos);

        

        /* OTRAS FORMAS DE (INTENTAR) IMPRIMIR MATRICES 
        System.out.println("datos: " + datos);
        System.out.println("Arrays.toString(datos): " + Arrays.toString(datos));
        System.out.println("Arrays.deepToString(datos): " + Arrays.deepToString(datos));
        */

        System.out.println("Fin de Programa");

    }

    public static int[] elementosDiagonalSecundaria(int[][] t) {
        int longitudDiagonal = Math.min(t.length, t[0].length);
        int[] diagonalSecundaria = new int[longitudDiagonal];

        for (int i = 0; i < longitudDiagonal; i++) 
            diagonalSecundaria[i] = t[i][longitudDiagonal - i - 1];

        return diagonalSecundaria;
    }

    public static void imprimirDiagonalPrincipal(int[][] t) {
        int longitudDiagonal = Math.min(t.length, t[0].length);
        for (int i = 0; i < longitudDiagonal; i++) 
            System.out.print(t[i][i] + " ");
        System.out.println();
    }

    public static void imprimir(int[][] datos) {
        for (int i = 0; i < datos.length; i++) {
            for (int j = 0; j < datos[i].length; j++)
                System.out.printf("%4d", datos[i][j]);
            System.out.println();
        }
    }

    public static int[][] matrizAleatoria(int numFilas, int numCols) {
        Random rnd = new Random(1);
        int t[][] = new int[numFilas][numCols];
        for (int i = 0; i < t.length; i++)
            for (int j = 0; j < t[i].length; j++)
                t[i][j] = rnd.nextInt(10) + 1;
        return t;
    }
}
