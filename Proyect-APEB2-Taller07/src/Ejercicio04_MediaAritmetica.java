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
        int cantElementos = 13;
        int suma = 0, arriba = 0, abajo = 0;
        double media;
        for (int i = 0; i < cantElementos; i++) {
            suma += arreglo[i];
        }
        media = (double) suma / cantElementos;
        for (int i = 0; i < cantElementos; i++) {
           if(arreglo[i] > media){
               arriba++;
            }else if( arreglo[i] < media){
                abajo++;            
        }
        }
        System.out.println("Promedio De La Medida Aritmetica: " + media);
        System.out.println("Elementos Arriba De La Media Aritmetica: " + arriba);
        System.out.println("Elementos Abajo De La Media Aritmetica: " + abajo);
                
    }
}

/***
 * EVIDENCIA DEL RUN:
 * Promedio De La Medida Aritmetica: 9.538461538461538
 * Elementos Arriba De La Media Aritmetica: 8
 * Elementos Abajo De La Media Aritmetica: 5
 */