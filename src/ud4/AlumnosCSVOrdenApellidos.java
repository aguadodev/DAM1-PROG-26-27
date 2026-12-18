package ud4;

import java.time.LocalDate;
import java.util.Arrays;

import ud3.proyecto.util.Ficheros;

public class AlumnosCSVOrdenApellidos {

    public static void main(String[] args) {
        // Cargar datos de alumnos del fichero CSV
        String[] lineasFichero = Ficheros.leerLineas("src\\ud4\\alumnos.csv");

        // Formato CSV: nombre;apellido1;apellido2;fechaNacimiento;notaProgramacion;notaContornos

        // Generar array de objetos alumno
        Alumno[] alumnos = new Alumno[lineasFichero.length - 1];
        for (int i = 1; i < lineasFichero.length; i++) {
            String[] atributos = lineasFichero[i].split(";");
            Alumno alumno = new Alumno();
            alumno.nombre = atributos[0];
            alumno.apellido1 = atributos[1];
            alumno.apellido2 = atributos[2];
            alumno.fechaNacimiento = LocalDate.parse(atributos[3]);
            alumno.notaProgramacion = Double.parseDouble(atributos[4]);
            alumno.notaContornos = Double.parseDouble(atributos[5]);
            alumnos[i - 1] = alumno;
        }

        // Imprimir listado de nombres completos ordenado alfabéticamente por apellidos
        String[] nombresCompletos = new String[alumnos.length];
        for (int i = 0; i < alumnos.length; i++) {
            nombresCompletos[i] = alumnos[i].nombreCompleto();
        }

        Arrays.sort(nombresCompletos);

        System.out.println("Nombres ordenados alabéticamente");
        System.out.println("================================");
        for (String nombreCompleto : nombresCompletos) {
            System.out.println(nombreCompleto);
        }

    }
}
