package ud3.exame;

import java.util.Arrays;

public class NormalizarNombre {
    static String normalizarNombre(String nombre) {
        if (nombre == null)
            return "";

        // Eliminamos espacios laterales y pasamos a minúsculas
        nombre = nombre.toLowerCase().strip();

        if (nombre.length() == 0)
            return "";

        String[] particulas = { "de", "del", "la", "las", "los", "y" };

        String[] palabras = nombre.split(" ");

        String normalizado = toPrimeraMayuscula(palabras[0]);

        // Para las demás palabras
        for (int i = 1; i < palabras.length; i++) {
            if (!palabras[i].equals("")) {
                if (Arrays.binarySearch(particulas, palabras[i]) < 0) {
                    // Si no es una partícula ponemos su primera letra a mayúscula
                    normalizado += " " + toPrimeraMayuscula(palabras[i]);
                } else {
                    normalizado += " " + palabras[i];
                }
            }
        }
        return normalizado;
    }

    private static String toPrimeraMayuscula(String palabra) {
        char[] palabraArray = palabra.toCharArray();
        palabraArray[0] = Character.toUpperCase(palabraArray[0]);
        return String.valueOf(palabraArray);
    }

    public static void main(String[] args) {
        System.out.println(normalizarNombre("  maría   DEL carmen  "));
        System.out.println(normalizarNombre("JOSÉ LUIS"));
        System.out.println(normalizarNombre("de LA fuente"));
        System.out.println(normalizarNombre("juan    de    dios"));
        System.out.println(normalizarNombre("ÁLVARO y ÍÑIGO"));
        System.out.println(normalizarNombre("ana delia"));
        System.out.println(normalizarNombre("x"));
        System.out.println(normalizarNombre("   "));
        System.out.println(normalizarNombre(null));
    }
}
