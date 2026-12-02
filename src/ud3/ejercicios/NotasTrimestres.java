package ud3.ejercicios;

import java.util.Scanner;

/** @author Miguel Lores Penas */

public class NotasTrimestres {
    public static void main(String[] args) {
        final int ALUMNOS = 5;
        final int TRIMESTRES = 3;
        Scanner sc = new Scanner(System.in);
        int[][] notas = new int[TRIMESTRES][ALUMNOS];

        for (int trimestre = 0; trimestre < TRIMESTRES; trimestre++) {
            for (int alumno = 0; alumno < ALUMNOS; alumno++) {
                System.out.print("Nota del alumno " + (alumno + 1)
                        + " en el trimestre " + (trimestre + 1) + ": ");
                notas[trimestre][alumno] = sc.nextInt();
            }
        }

        System.out.print("Introduce la posición del alumno (1-" + ALUMNOS + "): ");
        int posicion = sc.nextInt() - 1;

        for (int trimestre = 0; trimestre < TRIMESTRES; trimestre++) {
            int suma = 0;
            for (int alumno = 0; alumno < ALUMNOS; alumno++) {
                suma += notas[trimestre][alumno];
            }
            System.out.println("Media del grupo en el trimestre " + (trimestre + 1)
                    + ": " + (double) suma / ALUMNOS);
        }

        int sumaAlumno = 0;
        for (int i = 0; i < notas.length; i++) {
             sumaAlumno += notas[i][posicion];
        }
        
        System.out.println("Media del alumno en la posición " + (posicion + 1)
                + ": " + (double) sumaAlumno / TRIMESTRES);

        sc.close();
    }
}
