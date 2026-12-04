package ud3;

public class StringsUtil {


    public static int contarEspacios(String cad) {
        int espacios = 0;

        for (int i = 0; i < cad.length(); i++) 
            if (Character.isSpaceChar(cad.charAt(i))) 
                espacios++;

        return espacios;
    }    
}
