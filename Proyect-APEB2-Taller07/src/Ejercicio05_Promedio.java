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
 * reporte como el que sigue: Kimberly Gonzalez promedio: 10,00 promedio
 * cualitativo ? Mark Hogan promedio: 10,00 promedio cualitativo ? Teresa
 * Martinez promedio: 9,10 promedio cualitativo ? Julia Johnson promedio: 7,00
 * promedio cualitativo ? Mark Cook promedio: 6,10 promedio cualitativo ?
 * Jennifer Manning promedio: 4,00 promedio cualitativo ? Juan Vasquez promedio:
 * 8,00 promedio cualitativo ? @author Emilio González, Juan Castillo @version
 * 1.0
 */
public class Ejercicio05_Promedio {
    public static void main(String[] args) {
        double promedios[] = {10, 10, 9.1, 7, 6.1, 4, 8};
        String estudiantes[] = {"Kimberly Gonzalez", "Mark Hogan", "Teresa Martinez",
            "Julia Johnson", "Mark Cook", "Jennifer Manning", "Juan Vasquez"};
        System.out.println("NOMBRE ESTUDIANTE\tPROMEDIO\t   CUALITATIVO");
        System.out.println("===================================================");
        for (int i = 0; i < estudiantes.length; i++) {
            String cualitativo = "";
            if (promedios[i] >= 9.0 && promedios[i] <= 10.0) {
                cualitativo = "Sobresaliente";
            } else if (promedios[i] >= 6.0 && promedios[i] < 9.0) {
                cualitativo = "Bueno";
            } else if (promedios[i] >= 0.0 && promedios[i] < 6.0) {
                cualitativo = "Regular";
            }
            System.out.printf("%-22s %10.2f   %-15s%n", estudiantes[i], promedios[i], cualitativo);
        }
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
NOMBRE ESTUDIANTE	PROMEDIO	   CUALITATIVO
===================================================
Kimberly Gonzalez           10.00   Sobresaliente  
Mark Hogan                  10.00   Sobresaliente  
Teresa Martinez              9.10   Sobresaliente  
Julia Johnson                7.00   Bueno          
Mark Cook                    6.10   Bueno          
Jennifer Manning             4.00   Regular        
Juan Vasquez                 8.00   Bueno          
BUILD SUCCESSFUL (total time: 0 seconds)
 */
