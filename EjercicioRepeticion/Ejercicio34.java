package EjercicioRepeticion;

/**
 * Ej 34: Escribe un programa que pida dos nÃºmeros por teclado y que luego mezcle en dos nÃºmeros diferentes los dÃ­gitos pares y los impares. Se van comprobando los dÃ­gitos de la siguiente manera: primer dÃ­gito del primer nÃºmero, primer dÃ­gito del segundo nÃºmero, segundo dÃ­gito del primer nÃºmero, segundo dÃ­gito del segundo nÃºmero, tercer dÃ­gito del primer nÃºmeroâ€¦ Para facilitar el ejercicio, podemos suponer que el usuario introducirÃ¡ dos nÃºmeros de la misma longitud y que siempre habrÃ¡ al menos un dÃ­gito par y uno impar. Usa long en lugar de int donde sea necesario para admitir nÃºmeros largos. Ejemplo 1: Por favor, introduzca un nÃºmero: 9402 Introduzca otro nÃºmero: 6782 El nÃºmero formado por los dÃ­gitos pares es 640822 El nÃºmero formado por los dÃ­gitos impares es 97 Ejemplo 2: Por favor, introduzca un nÃºmero: 137 Introduzca otro nÃºmero: 909 El nÃºmero formado por los dÃ­gitos pares es 0 El nÃºmero formado por los dÃ­gitos impares es 19379.
 */
public class Ejercicio34 {
    public static void main(String[] args) {
        // Declaracion de variables
        System.out.print("Por favor, introduzca un nÃºmero: ");
        long numeroIntroducido1 = Long.parseLong(System.console().readLine());
        System.out.print("Introduzca otro nÃºmero: ");
        long numeroIntroducido2 = Long.parseLong(System.console().readLine());
        long numero = numeroIntroducido1;
        long volteado1 = 0;
        int longitud = 0;
        if (numero == 0) {
            longitud = 1;
        }
        while (numero > 0) {
            volteado1 = (volteado1 * 10) + (numero % 10);
            numero /= 10;
            longitud++;
        } // while
        numero = numeroIntroducido2;
        long volteado2 = 0;
        while (numero > 0) {
            volteado2 = (volteado2 * 10) + (numero % 10);
            numero /= 10;
        } // while
        long resultadoPares = 0;
        long resultadoImpares = 0;
        int digito;
        for (int i = 0; i < longitud; i++) {
            digito = (int) (volteado1 % 10);
            if ((digito % 2) == 0) {
                resultadoPares = resultadoPares * 10 + digito;
            } else {
                resultadoImpares = resultadoImpares * 10 + digito;
            }
            digito = (int) (volteado2 % 10);
            if ((digito % 2) == 0) {
                resultadoPares = resultadoPares * 10 + digito;
            } else {
                resultadoImpares = resultadoImpares * 10 + digito;
            }
            volteado1 /= 10;
            volteado2 /= 10;
        }
        System.out.println("El nÃºmero formado por los dÃ­gitos pares es: " + resultadoPares);
        System.out.println("El nÃºmero formado por los dÃ­gitos impares es: " + resultadoImpares);
    }// Fin del metodo main ()
}// Fin de la clase