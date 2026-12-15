package ud4;

import java.util.Scanner;

public class AlumnosLeerMostrarArray {
    public static void main(String[] args) {
        Alumno[] alumnos = new Alumno[30];

        // Leer datos de entrada
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < alumnos.length; i++) {
            alumnos[i] = AlumnoLeerMostrar.leerAlumno(sc);
        }
        sc.close();


        // Mostrar datos de alumnos
        for (Alumno alumno : alumnos) {
            AlumnoLeerMostrar.mostrar(alumno);
        }

    }
}
