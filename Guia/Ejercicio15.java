package Guia;
/*
* Ej15:
* Escribe un programa que pinte una pirÃ¡mide rellena con un carÃ¡cter introducido por teclado
* que podrÃ¡ ser una letra, un nÃºmero o un sÃ­mbolo como *, +,-, $, &, etc. El programa debe
* permitir al usuario mediante un menÃº elegir si el vÃ©rtice de la pirÃ¡mide estÃ¡ apuntando hacia
* arriba, hacia abajo, hacia la izquierda o hacia la derecha.
*/
import java.util.Scanner;
/**
 * Resuelve el ejercicio 15 del paquete Guia.
 */
public class Ejercicio15 {
    public static void main(String[] args) {
        //Declaracion de variables
        int opcion;
        String r;
        Scanner in = new Scanner(System.in);
        System.out.print("Introduzca un carÃ¡cter de relleno: ");
        r=in.next();
        System.out.println("\tMenu");
        System.out.println("----------------------------------");
        System.out.println("1. Con el vÃ©rtice hacia arriba");
        System.out.println("2. Con el vÃ©rtice hacia abajo");
        System.out.println("3. Con el vÃ©rtice hacia la izquierda");
        System.out.println("4. Con el vÃ©rtice hacia la derecha");
        System.out.println("5. Salir");
        System.out.print("Elija una opcion: ");
        opcion=in.nextInt();
        switch(opcion) 
        {
          case 1:
          {
            System.out.println("  " + r);
            System.out.println(" " + r + r + r);
            System.out.println(r + r + r + r + r);
          }
          break;
          case 2:
          {
            System.out.println(r + r + r + r + r);
            System.out.println(" " + r + r + r);
            System.out.println("  " + r);
          }
          break;
          case 3:
          {
            System.out.println("    " + r);
            System.out.println("  " + r + " " + r);
            System.out.println(r + " " + r + " " + r);
            System.out.println("  " + r + " " + r);
            System.out.println("    " + r);
          }
          break;
          case 4:
          {
            System.out.println(r);
            System.out.println(r + " " + r);
            System.out.println(r + " " + r + " " + r);
            System.out.println(r + " " + r);
            System.out.println(r);
          }
          break;
          case 5:
            {
                System.exit(0);
            }
            default:
                System.out.println("Opcion Invalida !!!");
        }
    }//Fin del metodo main ()
}//Fin de la clase