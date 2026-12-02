package ud3.ejemplos;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class EjemplosAPI {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();
        int[] numeros = { 1, 2, 3 };
        Arrays.toString(numeros);
        LocalDate hoy = LocalDate.now();
        LocalTime ahora = LocalTime.now();
        LocalDateTime hoyAhora = LocalDateTime.now();

        LocalTime horaAnterior = LocalTime.of(10, 30, 0);
        Duration duracion = Duration.between(horaAnterior, LocalTime.now());
        System.out.println(duracion);
        System.out.println("Segundos: " + duracion.getSeconds());
        System.out.println("Nanosegundos: " + duracion.getNano());

        // Obtiene tiempoTranscurrido entre una fecha anterior y el día actual
        LocalDate fechaAnterior = LocalDate.of(2024, 9, 9);
        String fecha = "15/10/2026";
        LocalDate fechaUsuario = LocalDate.parse(fecha, DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        Period periodo = Period.between(fechaAnterior, LocalDate.now());
        System.out.println(periodo);
        System.out.println(periodo.getDays());

        Integer numero = 7;
        System.out.println(numero);

        Integer a = Integer.valueOf("FFFF", 16); 
        System.out.println(a);

        /*
         * double unCentimo = 0.01;
         * double suma = unCentimo + unCentimo + unCentimo + unCentimo + unCentimo +
         * unCentimo;
         * System.out.println(suma);
         * 
         * 
         * 
         * BigDecimal centimo = new BigDecimal(0.01);
         * BigDecimal sumaExacta = new BigDecimal(0);
         * sumaExacta =
         * sumaExacta.add(centimo).add(centimo).add(centimo).add(centimo).add(centimo).
         * add(centimo);
         * System.out.println(sumaExacta);
         */
    }
}
