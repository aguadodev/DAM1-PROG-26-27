package ud3.ejercicios;

import java.util.Scanner;

/** @author Ángel Sorbet Méndez */

public class MatrizMagica {
    public static boolean esMagica(int[][] matriz) {

        // Matriz Vacía o Nula
        if (matriz == null || matriz.length == 0) {
            return false;
        }

        int filas = matriz.length;

        // Comprobar si la matriz es cuadrada:
        for (int i = 0; i < filas; i++) {
            if (matriz[i] == null || matriz[i].length != filas) {
                return false; // No es cuadrada o hay una fila nula
            }
        }

        // Suma de Referencia:
        int sumaReferencia = 0;
        for (int j = 0; j < filas; j++) {
            sumaReferencia += matriz[0][j];
        }

        // Suma de Filas y Columnas:
        for (int i = 0; i < filas; i++) {
            int sumaFila = 0;
            int sumaColumna = 0;
            for (int j = 0; j < filas; j++) {
                sumaFila += matriz[i][j];     // Suma de los elementos de la fila i
                sumaColumna += matriz[j][i];  // Suma de los elementos de la columna i
            }
            if (sumaFila != sumaReferencia || sumaColumna != sumaReferencia) {
                return false;
            }
        }
        return true;

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[4][4];

        // Entrada de Datos:
        System.out.println("\n--- Comprobador de Matriz Mágica (4x4) ---");
        System.out.println("Introduce los elementos de la matriz:");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
            }
        }
        sc.close();

        // Salida de Datos:
        if (esMagica(matriz)) {
            System.out.println("\n La matriz introducida es mágica");
        } else {
            System.out.println("\n La matriz introducida no es mágica");
        }

    }
}