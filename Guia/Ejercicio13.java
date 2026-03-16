package Guia;

import java.util.Scanner;

/**
 * Ej13: Escribe un programa que ordene tres nÃºmeros enteros introducidos por teclado.
 */
public class Ejercicio13 {
    public static void main(String[] args) {
        //Declaracion de variables
        int[] n = new int[10];
        int i;
        
        System.out.println("Por favor, introduzca 10 nÃºmeros enteros.");
        System.out.println("Pulse la tecla INTRO despuÃ©s de introducir cada nÃºmero.");
    
        for (i = 0; i < 10; i++) {
          n[i] = Integer.parseInt(System.console().readLine());
        }
        
        System.out.println("\nLos nÃºmeros introducidos, al revÃ©s, son los siguientes:");
        for (i = 9; i >= 0; i--) {
          System.out.println(n[i]);
        }
    }//Fin del metodo main ()
}//Fin de la clase