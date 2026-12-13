import java.util.Scanner;
/**
 * Ejercicio 06: Analice el siguiente código:
 * Scanner entrada = new Scanner(System.in);
 * String[] estudiantes = {"Kimberly", "Hogan", "Teresa", "Luis", "Mark", "Jennifer", "Alcides"};
 * String inicial;
 * boolean bandera = true;
 * while(bandera){
    System.out.println("Ingrese una letra");
    inicial = entrada.nextLine();
 }
 * Modifique el ciclo repetitivo para que salga del mismo, cuando el usuario ingrese por 
 * teclado una letra que coincida con la primera letra de los "nombres" contenidos en del arreglo estudiantes. 
 * Debe usar un ciclo repetitivo para recorrer el arreglo estudiantes, y no quemar de forma constante dichas 
 * iniciales, imagine que estudiantes podría contener millón de nombres, por lo que fijar iniciales, es ineficiente.
 * @author Juan Castillo, Emilio Gonzalez.
 * @version 1.0
 */
public class Ejercicio06_EstudiantesNombres {
    public static void main(String[] args) {
     Scanner entrada = new Scanner(System.in);
        String[] estudiantes = {"Kimberly", "Hogan", "Teresa", "Luis", "Mark", "Jennifer", "Alcides"};
        int nombres = 7;
        boolean bandera = true;
        String inicial;
        while(bandera){
            System.out.println("Ingrese una letra: ");
            inicial = entrada.nextLine();
            char letraUsuario = inicial.charAt(0);
            for (int i = 0; i < nombres; i++) {
                char primeraLetra = estudiantes[i].charAt(0);
                if(letraUsuario == primeraLetra){
                    bandera = false;
                }   
            }              
            }
 }
}

/***
 * EVIDENCIA DEL RUN:
 * Ingrese una letra: 
 * X
 * Ingrese una letra: 
 * U
 * Ingrese una letra: 
 * Ñ
 * Ingrese una letra: 
 * Ñ
 * Ingrese una letra: 
 * V
 * Ingrese una letra: 
 * T
 * BUILD SUCCESSFUL (total time: 15 seconds)
 */