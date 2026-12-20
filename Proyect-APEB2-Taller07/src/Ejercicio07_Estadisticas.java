/**
 * Ejercicio 07: El primer ciclo paralelo C, cuenta con 24 estudiantes, de los
 * cuales al finalizar el ciclo, la Dirección de la carrera de Computación a
 * solicitado las siguientes estadísticas en función a los promedios obtenidos
 * del ciclo por estudiantes (use 1 arreglo, no matrices, y para el promedio por
 * estudiante, no ingrese el valor, si se debe autogenerar).
 * Promedio del ciclo, del paralelo C.
 * Listado de estudiantes con su nota por encima del promedio.
 * Listado de estudiantes con su nota por debajo del promedio.
 * Estudiante con la mejor calificación.
 * Estudiante con la calificación mas baja.
 *
 * @author Emilio González, Juan Castillo
 * @version 1.0
 */
public class Ejercicio07_Estadisticas {
    public static void main(String[] args) {
        double notas[] = new double[24];
        double suma = 0;
        int posMejor = 0, posPeor = 0;
        for (int i = 0; i < notas.length; i++) {
            notas[i] = Math.random() * 10;
            suma += notas[i];
            if (notas[i] > notas[posMejor]) {
                posMejor = i;
            }
            if (notas[i] < notas[posPeor]) {
                posPeor = i;
            }
        }
        double promedio = suma / notas.length;
        System.out.printf("Promedio Ciclo del paralelo C: %.2f%n", promedio);
        System.out.println("Estudiantes encima del promedio");
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > promedio) {
                System.out.printf("Estudiante %d: %.2f%n", (i + 1), notas[i]);
            }
        }
        System.out.println("Estudiantes debajo del promedio");
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] < promedio) {
                System.out.printf("Estudiante %d: %.2f%n", (i + 1), notas[i]);
            }
        }
        System.out.printf("Mejor calificacion: Estudiante %d con: %.2f%n", (posMejor + 1), notas[posMejor]);
        System.out.printf("Peor calificacion: Estudiante %d con: %.2f%n", (posPeor + 1), notas[posPeor]);
    }
}
/**
 * *
 * EVIDENCIA DEL RUN: 
 *  Promedio Ciclo del paralelo C: 4.39
    Estudiantes encima del promedio
    Estudiante 2: 6.76
    Estudiante 3: 7.22
    Estudiante 6: 5.58
    Estudiante 8: 6.92
    Estudiante 10: 5.20
    Estudiante 11: 9.21
    Estudiante 12: 5.40
    Estudiante 14: 8.27
    Estudiante 18: 7.16
    Estudiante 20: 8.15
    Estudiante 22: 7.85
    Estudiantes debajo del promedio
    Estudiante 1: 3.71
    Estudiante 4: 2.81
    Estudiante 5: 1.51
    Estudiante 7: 1.92
    Estudiante 9: 2.92
    Mejor calificacion: Estudiante 11 con: 9.21
    Peor calificacion: Estudiante 17 con: 0.36
    BUILD SUCCESSFUL (total time: 0 seconds)
 */