package ud3.ejercicios;

public class InvertirCadena {

    public static void main(String[] args) {
        System.out.println(invertirCadena("jorge"));
        System.out.println("----");
    }

    static String invertirCadena(String cad) {
        String newString = "";
        for (int i = cad.length() - 1; i >= 0; i--) 
            newString += cad.charAt(i);
        
        return newString;
    }

}
