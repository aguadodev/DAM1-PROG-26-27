package ud3.ejercicios;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Arrays;

import ud3.proyecto.util.OpenMeteo;

public class HorarioSemanal {
    public static void main(String[] args) {
        LocalTime[][] horario = {
            // Horas de entrada
            {
                LocalTime.of(9, 0),
                LocalTime.of(9, 0),
                LocalTime.of(9, 0),
                LocalTime.of(9, 0),
                LocalTime.of(9, 0)                
            },
            // Horas de salida
            {
                LocalTime.of(18, 0),
                LocalTime.of(18, 0),
                LocalTime.of(18, 0),
                LocalTime.of(18, 0),
                LocalTime.of(18, 0)                
            }
        };

        informeHorarioSemanal(horario);

    }



    public static void informeHorarioSemanal(LocalTime[][] horario) {
        int totalSegundosTrabajados = 0;
        long maxSegundosTrabajados = -1;
        int diaMasTrabajado = -1;
        LocalTime horaSalidaMasTarde = LocalTime.of(0,0,0); 
        int diaSalidaMasTarde = -1;


        for (int i = 0; i < horario[0].length; i++) {
            LocalTime horaEntrada = horario[0][i];
            LocalTime horaSalida = horario[1][i];
            Duration duracion = Duration.between(horaEntrada, horaSalida);

            long segundosTrabajados = duracion.getSeconds();

            totalSegundosTrabajados += segundosTrabajados;
            if (segundosTrabajados > maxSegundosTrabajados) {
                maxSegundosTrabajados = segundosTrabajados;
                diaMasTrabajado = i;
            }

            if (horaSalida.isAfter(horaSalidaMasTarde) || horaSalida.equals(horaSalidaMasTarde)) { // Equivalente a (!horaSalidaMasTarde.isAfter(horaSalida))
                horaSalidaMasTarde = horaSalida;
                diaSalidaMasTarde = i;
            }
                
            System.out.println("Segundos trabajados día " + i + ": " + duracion);

        }

        System.out.println("Total de segundos trabajados esta semana: " + totalSegundosTrabajados);
        System.out.println("Día que más ha trabajado: " + diaMasTrabajado + " (" + maxSegundosTrabajados + " segundos)");
        System.out.println("Día que ha salido más tarde: " + diaSalidaMasTarde + " (" + horaSalidaMasTarde + ")");
        

    }


}
