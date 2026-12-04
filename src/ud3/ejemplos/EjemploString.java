package ud3.ejemplos;

import java.util.Arrays;

public class EjemploString {
    public static void main(String[] args) {
        System.out.println('\u0000');
        System.out.println('\u0061');
        System.out.println('\u0062');
        System.out.println('\uFFFF');

        char caracterP = 'A';
        Character caracter = 'A';
        System.out.println(caracterP);
        System.out.println(caracter);      
        
        caracter = Character.toLowerCase(caracter);

        System.out.println(caracter);      

        String saludo = "Hola";
        String texto = "En un \"lugar\" de la mancha \u2661";
        String texto2 = "en un \"lugar\" de la mancha \u2661";

        System.out.println(texto == texto2);
        System.out.println(texto.equals(texto2));
        System.out.println(texto.equalsIgnoreCase(texto2));

        System.out.println("A".compareTo("B"));
        System.out.println("a".compareToIgnoreCase("A"));
        System.out.println("B".compareTo("A"));

        texto2 = "Hola";
        System.out.println(texto);

        String texto3 = """
                1. Crear
                2. Insertar
                3. Borrar
                4. Actualizar
                5. Listar
                """;



        System.out.println(texto3);


        System.out.println("Hola Mundo".regionMatches(5, "Hola", 0, 4));
        String saludo2 = "Hola Mundo";
        for (int i = saludo2.length() - 1; i >= 0 ; i--) {
            System.out.print(saludo2.charAt(i));
        }

        System.out.println();


        for (int i = 0; i < saludo2.length(); i++) {
            if (Character.isSpaceChar(saludo2.charAt(i)))
                System.out.println(i);
        }

        String aux = "";
        for (int i = 0; i < saludo2.length(); i++) {
            if (!Character.isSpaceChar(saludo2.charAt(i)))
                aux += saludo2.charAt(i);
        }
        System.out.println(aux);

        saludo2 = saludo2.substring(0, 4);
        System.out.println();

        System.out.println(saludo2);


        String linea = "Pepe,Vazquez,Lopez,7,9,10";
        String[] partes = linea.split(",");
        System.out.println(Arrays.toString(partes));

        System.out.println("Fin de Programa");
    }
}
