package ud3.ejercicios;

import java.util.Scanner;

/** @author Miguel Lores Penas */

public class Espacios {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce una frase: ");
        String frase = sc.nextLine();

        sc.close();

        System.out.println(contarEspacios(frase));
    }

    public static int contarEspacios(String cad) {
        int espacios = 0;

        for (int i = 0; i < cad.length(); i++) {
            if (Character.isSpaceChar(cad.charAt(i))) {
                espacios++;
            }
        }

        return espacios;
    }
}
