/**
 * Ejercicio 03: "Genera una aplicación que permita ingresar valores a un arreglo
 * de cadenas. El arreglo almacena el número de elementos que el usuario lo
 * disponga. Se puede plantear el escenario que se ingresen nombres de marcas de
 * vehículos.
 * Por ejemplo, si el usuario decide ingresar 5 marcas; el arreglo solo debe
 * permitir ingresar ese número de elementos.
 * Considerar las siguientes excepciones, no se contabilizan dentro del número de
 * elementos, marcas que empiecen con las letras A, C, T.
 *
 * @author Emilio González, Juan Castillo
 * @version 1.0
 */
import java.util.Scanner;
public class Ejercicio03_ArregloCadenas {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int posicion = 0;
        System.out.print("Cuantas marcas desea registrar??: ");
        int n = tcl.nextInt();
        tcl.nextLine();
        String marcas[] = new String[n];
        while (posicion < n) {
            System.out.print("Ingrese la marca: ");
            String marca = tcl.nextLine();
            if (marca.isEmpty()) {
                System.out.println("No puede estar vacio: ");
                marca = tcl.nextLine();
            }
            char inicial = marca.charAt(0);
            if (inicial == 'A' || inicial == 'a' || inicial == 'C' || inicial == 'c' || inicial == 'T' || inicial == 't') {
                System.out.println("Las marcas con A, C o T no se contabilizan. Intente otra");
            } else {
                marcas[posicion] = marca;
                posicion++;
            }
        }
        System.out.println("Marcas ingresadas:");
        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + ". " + marcas[i]);
        }
    }
}
/**
 * *
 * EVIDENCIA DEL RUN: 
 * run:
    Cuantas marcas desea registrar??: 5
    Ingrese la marca: Toyota
    Las marcas con A, C o T no se contabilizan. Intente otra
    Ingrese la marca: KFC
    Ingrese la marca: Supermaxi
    Ingrese la marca: Iphone
    Ingrese la marca: Apple
    Las marcas con A, C o T no se contabilizan. Intente otra
    Ingrese la marca: Panasonic
    Ingrese la marca: McDonalds
    Marcas ingresadas:
    1. KFC
    2. Supermaxi
    3. Iphone
    4. Panasonic
    5. McDonalds
    BUILD SUCCESSFUL (total time: 1 minute 28 seconds)
 */