package Evaluacion;

import java.util.Scanner;

/**
 * Calcula la nota de un trimestre de la asignatura ProgramaciÃ³n . El programa pedirÃ¡ las dos notas que ha sacado el alumno en los dos primeros controles. Si la media de los dos controles da un nÃºmero mayor o igual a 5, el alumno estÃ¡ aprobado y se mostrarÃ¡ la media. En caso de que la media sea un nÃºmero menor que 5, el alumno habrÃ¡ tenido que hacer el examen de recuperaciÃ³n que se califica como apto o no apto , por tanto se debe preguntar al usuario Â¿CuÃ¡l ha sido el resultado de la recuperaciÃ³n? (apto/no apto) . Si el resultado de la recuperaciÃ³n es apto , la nota serÃ¡ un 5; en caso contrario, se mantiene la nota media anterior. (.
 */
public class Ejerciocio8 {
    public static void main(String[] args) {
        // Declaracion de variables
        Double nota1, nota2, media, respuesta, noapto, apto;
        Scanner in = new Scanner(System.in);
        System.out.println("_______________________________");
        System.out.println("\tMedia de dos notas y boletin");
        System.out.println("-------------------------------");
        System.out.print("Introduzca la primera nota: ");
        nota1 = in.nextDouble();
        System.out.print("Introduzca la segunda nota: ");
        nota2 = in.nextDouble();
        media = (nota1 + nota2) / 3;
        System.out.println("Â¿CuÃ¡l ha sido el resultado de la recuperaciÃ³n? (apto/no apto)");
        respuesta = in.nextDouble();
        System.out.printf("La media es %.2f\n", media);
        if (media < 5) {
            System.out.println("Reprovado !!!");
        } else if (media >= 5) {
            System.out.println("Aprovado !!!");
        }
    }// Fin del metodo main ()
}// Fin de la clase
