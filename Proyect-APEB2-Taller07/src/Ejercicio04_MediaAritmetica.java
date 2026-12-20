/**
 * Ejercicio 04: Dado el arreglo; determinar cuantos elementos están arriba de la 
 * media aritmética y cuantos están por debajo de la medía aritmética.
 * int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
 * @author Juan Castillo, Emilio Gonzalez
 * @version 1.0
 */
public class Ejercicio04_MediaAritmetica {
    public static void main(String[] args) {
        int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        int suma = 0, arriba = 0, abajo = 0;
        double media;
        for (int i = 0; i < arreglo.length; i++) {
            suma += arreglo[i];
        }
        media = (double) suma / arreglo.length;
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] > media) {
                arriba++;
            } else if (arreglo[i] < media) {
                abajo++;
            }
        }
        System.out.println("Promedio de la Media Aritmetica: " + media);
        System.out.println("Elementos arriba de la Media Aritmetica: " + arriba);
        System.out.println("Elementos abajo de la Media Aritmetica: " + abajo);
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Promedio de la Media Aritmetica: 9.538461538461538
Elementos arriba de la Media Aritmetica: 8
Elementos abajo de la Media Aritmetica: 5
BUILD SUCCESSFUL (total time: 1 second)
*/
