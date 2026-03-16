package EjercicioRepeticion;

import java.util.Scanner;

/**
 * Ej 29: Escribe un programa que muestre por pantalla todos los nÃºmeros enteros positivos menores a uno leÃ­do por teclado que no sean divisibles entre otro tambiÃ©n leÃ­do de igual forma.
 */
public class Ejercicio29 {
  public static void main(String[] args) {
    int numeroGrande, numeroPequeno, cuenta = 0, suma = 0, i;
    Scanner in = new Scanner(System.in);
    System.out.print("Introduzca un nÃºmero entero positivo (relativamente grande): ");
    numeroGrande = in.nextInt();
    System.out.print("Introduzca otro nÃºmero (relativamente pequeÃ±o): ");
    numeroPequeno = in.nextInt();
    System.out.print("Los nÃºmeros enteros positivos menores que " + numeroGrande);
    System.out.println(" que no son divisibles entre " + numeroPequeno + " son los siguientes:");
    for (i = 1; i < numeroGrande; i++) {
      if ((i % numeroPequeno) != 0) {
        System.out.print(i + " ");
      }
    } // Din de for
  }// Fin del metodo main ()
}// Fin de la clase