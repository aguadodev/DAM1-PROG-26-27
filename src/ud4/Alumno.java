package ud4;

import java.time.LocalDate;
import java.util.Scanner;

public class Alumno {
    // Atributos o Propiedades
    String nombre;
    String apellido1;
    String apellido2;
    LocalDate fechaNacimiento;
    double notaProgramacion;
    double notaContornos;
    // ...


  
    String iniciales() {
        String iniciales = "" + nombre.charAt(0) + apellido1.charAt(0) + apellido2.charAt(0);
        return iniciales.toUpperCase();
    }

    public String nombreCompleto() {
        String nomCompleto = apellido1 + " " + apellido2 + ", " + nombre;
        return nomCompleto;
    }



    /**
     * Construye y devuelve un objeto alumno cuyos datos se leen de consola
     * 
     * @return Alumno creado
     */
    public static Alumno leerAlumno(Scanner sc) {
        System.out.println("INTRODUCE LOS DATOS DE UN ALUMNO/A: ");
        Alumno alumno = new Alumno();
        System.out.print("Nombre: ");
        alumno.nombre = sc.nextLine();
        System.out.print("Apellido1: ");
        alumno.apellido1 = sc.nextLine();
        System.out.print("Apellido2: ");
        alumno.apellido2 = sc.nextLine();
        System.out.print("Fecha Nacimiento \"AAAA-MM-DD\": ");
        alumno.fechaNacimiento = LocalDate.parse(sc.nextLine());
        System.out.print("Nota Programación: ");
        alumno.notaProgramacion = sc.nextDouble();
        System.out.print("Nota Contornos: ");
        alumno.notaContornos = sc.nextDouble();
        return alumno;
    }

    /**
     * Muestra por consola los detalles de un Alumno
     * 
     * @param alumno Alumno a mostrar
     */
    public void mostrar() {
        System.out.println("DATOS DE ALUMNO/A:");
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Apellido1: " + this.apellido1);
        System.out.println("Apellido2: " + this.apellido2);
        System.out.println("Fecha Nacimiento: " + this.fechaNacimiento);
        System.out.println("Nota Programación: " + this.notaProgramacion);
        System.out.println("Nota Contornos: " + this.notaContornos);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Alumno alumno = leerAlumno(sc);

        alumno.mostrar();
        System.out.println();

        System.out.println(alumno.iniciales());
    }

}
