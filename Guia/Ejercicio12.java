package Guia;
/**
 * Ej12: Realiza un minicuestionario con 10 preguntas tipo test sobre las asignaturas que se imparten en el curso. Cada pregunta acertada sumarÃ¡ un punto. El programa mostrarÃ¡ al final la calificaciÃ³n obtenida. PÃ¡sale el minicuestionario a tus compaÃ±eros y pÃ­deles que lo hagan para ver quÃ© tal andan de conocimientos en las diferentes asignaturas del curso.
 */
public class Ejercicio12 {
    public static void main(String[] args) {
        //Declaracion de variables
        int puntos = 0;
        String respuesta;
        
        System.out.println("_______________________________");
		System.out.println("\tCuestionario");
		System.out.println("-------------------------------");     
        
        System.out.println("1. Â¿CuÃ¡l de los siguientes tipos de datos de Java tiene mÃ¡s precisiÃ³n?");
        System.out.println("a) int\nb) double\nc) float"); 
        System.out.print("=> ");
        respuesta = System.console().readLine();
        if (respuesta.equals("b")) {
          puntos++;
        }
    
        System.out.println("2. Â¿CuÃ¡l es el lenguaje que se utiliza para hacer consultas en las bases de datos");
        System.out.println("a) XML\nb) SELECT\nc) SQL"); 
        System.out.print("=> ");
        respuesta = System.console().readLine();  
        if (respuesta.equals("c")) {
          puntos++;
        }
    
        System.out.println("3. Para insertar un hiperenlace en una pÃ¡gina se utiliza la etiqueta...");
        System.out.println("a) href\nb) a\nc) link"); 
        System.out.print("=> ");
        respuesta = System.console().readLine();
        if (respuesta.equals("b")) {
          puntos++;
        }
        
        System.out.println("4. Â¿En quÃ© directorio se encuentran los archivos de configuraciÃ³n de Linux?");
        System.out.println("a) /etc\nb) /config\nc) /cfg"); 
        System.out.print("=> ");
        respuesta = System.console().readLine();
        if (respuesta.equals("a")) {
          puntos++;
        }
        
        System.out.println("5. Â¿CuÃ¡l de las siguientes memorias es volÃ¡til?");
        System.out.println("a) RAM\nb) EPROM\nc) ROM"); 
        System.out.print("=> ");
        respuesta = System.console().readLine();
        if (respuesta.equals("a")) {
          puntos++;
        }
    
        System.out.println("\nHa obtenido " + puntos + " puntos.");
    }//Fin del metodo main ()
}//Fin de la clase