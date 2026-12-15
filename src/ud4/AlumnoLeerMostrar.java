package ud4;

import java.util.Scanner;

public class AlumnoLeerMostrar {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Alumno alumno = leerAlumno(sc);
        mostrar(alumno);

        Alumno alumno2 = leerAlumno(sc);
        mostrar(alumno2);


        sc.close();
    }

    /**
     * Construye y devuelve un objeto alumno cuyos datos se leen de consola
     * @return Alumno creado
     */
    public static Alumno leerAlumno(Scanner sc) {
        

        // ....

        
        return null;
    }    

    /**
     * Muestra por consola los detalles de un Alumno
     * @param alumno Alumno a mostrar
     */
    private static void mostrar(Alumno alumno) {
    }
}
