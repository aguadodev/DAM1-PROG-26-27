package ud4;

public class Persona {
   String nombre;
   byte edad;
   double estatura;
   final String dni = null; // Una vez asignado no podrá cambiarse    

   public static void main(String[] args) {
    Persona p = new Persona();
    p.dni = "123123123Z";
   }
}
