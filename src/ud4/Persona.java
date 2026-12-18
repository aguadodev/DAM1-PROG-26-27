package ud4;

public class Persona {
   String nombre;
   byte edad;
   double estatura;
   //final String dni = null; // Una vez asignado no podrá cambiarse    


   void saludar(String nombre) {
      System.out.println(nombre + this.nombre);
      System.out.println("Encantado de conocerte");
   }


   void cumplirAnhos() {
      edad++;
   }


   void crecer(double incremento) {
      estatura += incremento;
   }






  public static void main(String[] args) {
      Persona p = null;
      
      //System.out.println(p.nombre);

      p = new Persona();
      p.nombre = "Pepa";
      p.edad = 18;
      p.estatura = 1.87;

      p.saludar("Hola, me llamo ");
      p.cumplirAnhos();
      p.crecer(0.03);

      System.out.println("Edad de " + p.nombre + ": " + p.edad + " años");
      System.out.println(p.nombre + " mide " + String.format("%.2f", p.estatura) + " metros");
      
      Persona per2 = null;
      per2 = new Persona();
      per2.nombre = "Marta";
      per2.saludar("Mi nombre es ");

      /*System.out.println(p); // Imprime referencias
      System.out.println(per2);

      per2 = p;
      System.out.println(per2.nombre + " (" + p.edad + ")");

      System.out.println("Fin del programa");
    //p.dni = "123123123Z";
    */
   }
}
