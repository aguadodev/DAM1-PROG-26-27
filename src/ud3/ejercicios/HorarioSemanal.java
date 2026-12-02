package ud3.ejercicios;

import java.time.LocalTime;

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
    }
}
