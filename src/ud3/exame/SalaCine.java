package ud3.exame;

import java.util.Arrays;

public class SalaCine {
    static int[] buscarAsientos(boolean[][] sala, int n) {
        if (sala == null || sala.length == 0 || n <= 0)
            return null;

        int[] asiento = new int[2];
        for (int i = 0; i < sala.length; i++) {
            int contAsientosLibresSeguidos = 0;
            for (int j = 0; j < sala[i].length; j++) {
                if (!sala[i][j]) {
                    // Si empezamos a contar un hueco guardamos el asiento de inicio
                    if (contAsientosLibresSeguidos == 0) {
                        asiento[0] = i;
                        asiento[1] = j;
                    }
                    contAsientosLibresSeguidos++;
                    // Si el hueco es suficientemente grande
                    if (contAsientosLibresSeguidos == n) 
                        return asiento;

                } else {
                    contAsientosLibresSeguidos = 0;
                }
            }
        }
        // Si no hemos encontrado hueco
        return null;
    }

    public static void main(String[] args) {
        boolean[][] sala = {
            {true, true, false, false, true, false},
            {false, false, false, true, false, false},
            {true, false, false, false, false, true}
        };

        System.out.println(Arrays.toString(buscarAsientos(sala, 1)));
        System.out.println(Arrays.toString(buscarAsientos(sala, 2)));
        System.out.println(Arrays.toString(buscarAsientos(sala, 3)));
        System.out.println(Arrays.toString(buscarAsientos(sala, 4)));
        System.out.println(Arrays.toString(buscarAsientos(sala, 5)));
        System.out.println(Arrays.toString(buscarAsientos(sala, 0)));

        for (int i = 0; i < sala.length; i++) {
            Arrays.fill(sala[i], false);
        }
        System.out.println(Arrays.toString(buscarAsientos(sala, 3)));

        for (int i = 0; i < sala.length; i++) {
            Arrays.fill(sala[i], true);
        }
        System.out.println(Arrays.toString(buscarAsientos(sala, 1)));

        System.out.println(Arrays.toString(buscarAsientos(null, 2)));
    }
}
