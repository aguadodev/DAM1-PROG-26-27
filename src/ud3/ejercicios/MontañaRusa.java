package ud3.ejercicios;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;

import org.junit.Test;

/** @author Daniel Méndez */

public class MontañaRusa {
    public static void main(String[] args) {
        int[] alturas = { 3, 2, 3, 4, 5, 4, 3, 4, 3, 2, 1, 2, 1, 0 };
        System.out.println("En total hay : " + contarPicos(alturas) + " picos.");
        System.out.println(Arrays.toString(getPicos(alturas)));
    }

    public static int contarPicos(int[] alturas) {
        int picos = 0;
        for (int i = 0; i < alturas.length; i++) {
            int alturaAnterior = 0;
            int alturaSiguiente = 0;
            if (i == alturas.length - 1) {
                alturaSiguiente = alturas[0];
            } else {
                alturaSiguiente = alturas[i + 1];
            }
            if (i == 0) {
                alturaAnterior = alturas[alturas.length - 1];
            } else {
                alturaAnterior = alturas[i - 1];
            }

            if (alturas[i] > alturaAnterior && alturas[i] > alturaSiguiente) {
                picos++;
                System.out.println("Hay un pico en la posición " + i);
            }
        }
        return picos;
    }

    public static int[] getPicos(int[] alturas) {
        int[] picos = new int[0];
        for (int i = 0; i < alturas.length; i++) {
            int alturaAnterior = 0;
            int alturaSiguiente = 0;
            if (i == alturas.length - 1) {
                alturaSiguiente = alturas[0];
            } else {
                alturaSiguiente = alturas[i + 1];
            }
            if (i == 0) {
                alturaAnterior = alturas[alturas.length - 1];
            } else {
                alturaAnterior = alturas[i - 1];
            }

            if (alturas[i] > alturaAnterior && alturas[i] > alturaSiguiente) {
                // Añade la posición del pico i al array de picos.
                picos = Arrays.copyOf(picos, picos.length + 1);
                picos[picos.length - 1] = i;
            }
        }
        return picos;
    }    

    @Test
    public void testContarPicos_CasoBase() {
        int[] alturas = { 1, 2, 3, 2, 1 };
        assertEquals(1, contarPicos(alturas));
    }

    @Test
    public void testContarPicos_MultiplesPicos() {
        int[] alturas = { 1, 2, 3, 2, 1, 0, 1, 2, 3, 2, 1 };
        assertEquals(2, contarPicos(alturas));
    }

    @Test
    public void testContarPicos_PicoAlFinal() {
        int[] alturas = { 1, 2, 3, 4, 5 };
        assertEquals(1, contarPicos(alturas));
    }

    @Test
    public void testContarPicos_PicoEnInicio() {
        int[] alturas = { 5, 4, 3, 2, 3, 4, 4 };
        assertEquals(1, contarPicos(alturas));
    }

    @Test
    public void testContarPicos_MontañaCircularSinPicos() {
        int[] alturas = { 3, 2, 1, 2, 3 };
        assertEquals(0, contarPicos(alturas));
    }

}
