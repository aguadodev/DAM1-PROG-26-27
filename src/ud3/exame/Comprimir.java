package ud3.exame;

import java.util.Arrays;

public class Comprimir {
    static int[] comprimir(int t[]) {
        if (t == null)
            return null;
        if (t.length == 0)
            return new int[0];

        int[] tr = new int[0];
        int valor = t[0];
        int repeticiones = 1;
        for (int i = 1; i < t.length; i++) {
            if (t[i] == valor) {
                repeticiones++;
            } else {
                tr = Arrays.copyOf(tr, tr.length + 2);
                tr[tr.length - 2] = valor;
                tr[tr.length - 1] = repeticiones;
                valor = t[i];
                repeticiones = 1;
            }
        }
        // Añade un último valor si es necesario
        if (tr.length == 0 || tr[tr.length - 2] != valor) {
            tr = Arrays.copyOf(tr, tr.length + 2);
            tr[tr.length - 2] = valor;
            tr[tr.length - 1] = repeticiones;

        }
        return tr;
    }

    public static void main(String[] args) {
        int[] t = { 5, 5, 5, 2, 2, 7, 5, 5 };
        System.out.println(Arrays.toString(comprimir(t)));

        int[] t2 = { 1, 2, 3 };
        System.out.println(Arrays.toString(comprimir(t2)));

        int[] t3 = { 4, 4, 4, 4 };
        System.out.println(Arrays.toString(comprimir(t3)));

        int[] t4 = { 9 };
        System.out.println(Arrays.toString(comprimir(t4)));

        int[] t5 = { 0, 0, -1, -1, -1, 0 };
        System.out.println(Arrays.toString(comprimir(t5)));

        int[] t6 = {};
        System.out.println(Arrays.toString(comprimir(t6)));

        int[] t7 = null;
        System.out.println(Arrays.toString(comprimir(t7)));
    }
}
