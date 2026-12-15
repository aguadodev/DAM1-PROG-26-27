package ud4;

public class Persona {
   String nombre;
   byte edad;
   double estatura;
   //final String dni = null; // Una vez asignado no podrá cambiarse    

   public static void main(String[] args) {
      Persona p = null;
      
      System.out.println(p.nombre);

      p = new Persona();
      p.nombre = "Pepa";
      p.edad = 18;
      p.estatura = 1.87;

      Persona per2 = new Persona();

      System.out.println(p); // Imprime referencias
      System.out.println(per2);

      per2 = p;
      System.out.println(per2.nombre + " (" + p.edad + ")");

      System.out.println("Fin del programa");
    //p.dni = "123123123Z";
   }
}
