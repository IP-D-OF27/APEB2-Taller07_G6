/**
 * Ejercicio 01: Con el objetivo de practicar el uso del ciclo repetitivo 
 * for, se propone que dado un límite, se presenten las siguientes figuras. Por 
 * ejemplo si el límite es 4:
   Figura 1: 
    *   
    **
    ***
    ****
   Figura 2:
     *
    ***
   *****
  *******
   Figura 3:
     *
    ***
   *****
  *******
   *****
    ***
     *
 * @author Emilio González, Juan Castillo
 * @version 1.0
 */
import java.util.Scanner;
public class Ejercicio01_Figuras {
    public static void main(String[] args) {
        int lim;
        Scanner tcl = new Scanner(System.in);
        System.out.print("Deme lim: ");
        lim = tcl.nextInt();
        System.out.println("FIGURA 1");
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
        System.out.println("FIGURA 2");
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= lim-i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println("FIGURA 3");
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= lim - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
        for (int i = lim - 1; i >= 1; i--) {
            for (int j = 1; j <= lim - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }        
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run:
Deme lim: 20
FIGURA 1
*
**
***
****
*****
******
*******
********
*********
**********
***********
************
*************
**************
***************
****************
*****************
******************
*******************
********************
FIGURA 2
                   *
                  ***
                 *****
                *******
               *********
              ***********
             *************
            ***************
           *****************
          *******************
         *********************
        ***********************
       *************************
      ***************************
     *****************************
    *******************************
   *********************************
  ***********************************
 *************************************
***************************************
FIGURA 3
                   *
                  ***
                 *****
                *******
               *********
              ***********
             *************
            ***************
           *****************
          *******************
         *********************
        ***********************
       *************************
      ***************************
     *****************************
    *******************************
   *********************************
  ***********************************
 *************************************
***************************************
 *************************************
  ***********************************
   *********************************
    *******************************
     *****************************
      ***************************
       *************************
        ***********************
         *********************
          *******************
           *****************
            ***************
             *************
              ***********
               *********
                *******
                 *****
                  ***
                   *
BUILD SUCCESSFUL (total time: 2 seconds)
 */