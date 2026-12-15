/**
 * Ejercicio 05: Dados los siguientes arreglos
 * double[] promedios = {10, 10, 9.1, 7, 6.1, 4, 8};
 * String[] estudiantes = {"Kimberly Gonzalez", "Mark Hogan", "Teresa Martinez",
 * "Julia Johnson", "Mark Cook", "Jennifer Manning", "Juan Vasquez"};
 * Genere los datos para el arreglo
 * String[] promediosCualitativos = new String[7];
 * Promedio Regular son todas las notas >=0 y <=5.9
 * Promedio Bueno son todas las notas >=6 y <=8.9
 * Promedio Sobresaliente son todas las notas >=9 y <=10 Finalmente presentar un
 * reporte como el que sigue: 
 * Kimberly Gonzalez promedio: 10,00 promedio cualitativo ? 
 * Mark Hogan promedio: 10,00 promedio cualitativo ? 
 * Teresa Martinez promedio: 9,10 promedio cualitativo ? 
 * Julia Johnson promedio: 7,00 promedio cualitativo ? 
 * Mark Cook promedio: 6,10 promedio cualitativo ?
 * Jennifer Manning promedio: 4,00 promedio cualitativo ? 
 * Juan Vasquez promedio: 8,00 promedio cualitativo ? 
 * @author Emilio González, Juan Castillo 
 * @version 1.0
 */
public class Ejercicio05_Promedio {
    public static void main(String[] args) {
        double promedios[] = {10, 10, 9.1, 7, 6.1, 4, 8};
        String estudiantes[] = {"Kimberly Gonzalez", "Mark Hogan", "Teresa Martinez",
            "Julia Johnson", "Mark Cook", "Jennifer Manning", "Juan Vasquez"};
        for (int i = 0; i < 7; i++) {
            String cualitativo;
            if (promedios[i] >= 9) {
                cualitativo = "Promedio Sobresaliente";
            } else if (promedios[i] >= 6) {
                cualitativo = "Promedio Bueno";
            } else {
                cualitativo = "Promedio Regular";
            }
            System.out.println(estudiantes[i] + " promedio: " + promedios[i] + " promedio cualitativo " + cualitativo);
        }
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
    Kimberly Gonzalez promedio: 10.0 promedio cualitativo Promedio Sobresaliente
    Mark Hogan promedio: 10.0 promedio cualitativo Promedio Sobresaliente
    Teresa Martinez promedio: 9.1 promedio cualitativo Promedio Sobresaliente
    Julia Johnson promedio: 7.0 promedio cualitativo Promedio Bueno
    Mark Cook promedio: 6.1 promedio cualitativo Promedio Bueno
    Jennifer Manning promedio: 4.0 promedio cualitativo Promedio Regular
    Juan Vasquez promedio: 8.0 promedio cualitativo Promedio Bueno
    BUILD SUCCESSFUL (total time: 0 seconds)
 */