package ud3;

public class StringsUtil {

    public static int contarEspacios(String cad) {
        int espacios = 0;

        for (int i = 0; i < cad.length(); i++)
            if (Character.isSpaceChar(cad.charAt(i)))
                espacios++;

        return espacios;
    }

    static String invertirCadena(String cad) {
        String newString = "";
        for (int i = cad.length() - 1; i >= 0; i--)
            newString += cad.charAt(i);

        return newString;
    }

    public static String sinVocales(String fraseInicial) {
        if (fraseInicial == null) {
            return null;
        }
        
        StringBuilder fraseADevolver = new StringBuilder("");
        
        for (int i = 0; i < fraseInicial.length(); i++) {
            char letra = fraseInicial.charAt(i);
            if (!esVocal(letra)) {
                fraseADevolver.append(letra);
            }
        }
        return String.valueOf(fraseADevolver);
    }


    
    private static boolean esVocal(char letra) {
        String vocales = "aeiou";
        return vocales.contains(String.valueOf(Character.toLowerCase(letra)));
    }




    public static void main(String[] args) {
        System.out.println(sinVocales("Me gusta Programar"));
    }


}
