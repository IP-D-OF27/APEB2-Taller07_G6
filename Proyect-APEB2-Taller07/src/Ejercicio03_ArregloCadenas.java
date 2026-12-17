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
import java.util.Arrays;
public class Ejercicio03_ArregloCadenas {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int tamano;
        System.out.print("Cuantas marcas desea registrar??: ");
        tamano = tcl.nextInt();
        String marca;
        String marcas[] = new String[tamano];
        for (int i = 0; i < marcas.length; i++) {
            while (true) {
                System.out.print("Deme marca: ");
                marca = tcl.next();
                char inicia = marca.charAt(0);
                if (inicia != 'A' && inicia != 'C' && inicia != 'T') {
                    break;
                } else {
                    System.out.println("No se aceptan marcas que inicien con A, C o T");
                }
            }
            marcas[i] = marca;
        }
        System.out.println("Marcas Validas: " + Arrays.toString(marcas));
    }
}
/**
 * *
 * EVIDENCIA DEL RUN: 
 * run:
    Cuantas marcas desea registrar??: 5 
    Deme marca: Toyota
    No se aceptan marcas que inicien con A, C o T
    Deme marca: Casio
    No se aceptan marcas que inicien con A, C o T
    Deme marca: Kia
    Deme marca: McDonalds
    Deme marca: Supermaxi
    Deme marca: Apple
    No se aceptan marcas que inicien con A, C o T
    Deme marca: Samsung
    Deme marca: Mitsubishi
    Marcas Validas: [Kia, McDonalds, Supermaxi, Samsung, Mitsubishi]
    BUILD SUCCESSFUL (total time: 46 seconds)
 */