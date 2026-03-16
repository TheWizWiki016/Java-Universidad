# Java Universidad

Repositorio académico con ejercicios y ejemplos prácticos en Java. El proyecto reúne programas de consola y aplicaciones gráficas con Swing para reforzar fundamentos del lenguaje, estructuras de control, métodos, arreglos, eventos y principios básicos de orientación a objetos.

## Qué contiene el proyecto

- Ejercicios básicos de entrada, salida, tipos de datos, operaciones y conversiones.
- Problemas de selección con `if`, `else`, `switch` y menús simples.
- Ejemplos de repetición con `for`, `while` y `do while`.
- Programas con métodos, utilidades numéricas y pequeños juegos.
- Interfaces gráficas con Swing, manejo de eventos y componentes visuales.
- Ejemplos introductorios de polimorfismo y modelado orientado a objetos.

## Estructura principal

| Carpeta | Contenido |
| --- | --- |
| `basico` | Programas introductorios: saludos, áreas, perímetros, conversiones, captura de datos y operaciones simples. |
| `seleccion` | Ejercicios con decisiones condicionales, validaciones y menús basados en `if/else` y `switch`. |
| `repeticion` | Ciclos, tablas, sumatorias, promedios, múltiplos y secuencias numéricas. |
| `Metodos` | Ejemplos con métodos reutilizables, operaciones, utilidades y lógica encapsulada. |
| `Guia` | Serie de ejercicios de práctica general en Java. |
| `GuiaMetodosyArreglos` | Ejercicios orientados a métodos y manejo de arreglos. |
| `Evaluacion` | Problemas de evaluación de temas básicos. |
| `EvaluacionRepeticion` | Ejercicios de evaluación centrados en ciclos y lógica repetitiva. |
| `EjercicioRepeticion` | Colección amplia de ejercicios de repetición y práctica incremental. |
| `polimorfismo` | Modelos orientados a objetos con ejemplos de `persona` y `Vehiculo`. |
| `Ventanita` | Ventanas Swing simples con botones y configuración básica. |
| `VariosOyentes` | Ejemplos de múltiples oyentes y ventanas emergentes. |
| `PruebaAcciones` | Uso de `Action`, botones y atajos de teclado en Swing. |
| `EventoRaton` | Manejo de eventos del mouse. |
| `EventoTeclado` | Manejo de eventos del teclado. |
| `FocoEvento` | Eventos relacionados con foco en componentes Swing. |
| `UsoJList` | Ejemplo de uso del componente `JList` con modelo de datos. |
| `CambiaColorDeLetra` | Ejemplo visual de modificación de estilo en interfaz. |
| `imagenenjava` | Carga o despliegue de imágenes en Java. |
| `Estadistica` | Clases de apoyo para cálculos estadísticos sencillos. |
| `EjemploMenus` | Menús y ejemplos de integración de clases auxiliares. |

## Documentación agregada

Cada archivo `*.java` del proyecto incluye ahora una documentación breve a nivel de clase en formato JavaDoc. Esta descripción resume el objetivo principal de cada programa o componente para facilitar su lectura desde el IDE.

## Cómo compilar y ejecutar

Este repositorio no usa `Maven` ni `Gradle`; los ejercicios están organizados como código Java plano. Puedes compilar y ejecutar archivos individuales con el JDK.

### Requisitos

- JDK 8 o superior
- Consola con acceso a `javac` y `java`

### Compilar un archivo individual

```powershell
javac basico/AreaTriangulo.java
```

### Ejecutar una clase con paquete

```powershell
java basico.AreaTriangulo
```

### Compilar varios paquetes

```powershell
javac basico/*.java seleccion/*.java repeticion/*.java Metodos/*.java
```

Nota: en Windows PowerShell, según tu configuración, puede ser más estable compilar por carpeta o usar `Get-ChildItem` para expandir archivos.

## Tipos de programas incluidos

### Consola

La mayoría de los ejercicios leen datos desde teclado usando `Scanner` o imprimen resultados directamente con `System.out`.

### Interfaz gráfica

Varios ejemplos usan Swing (`JFrame`, `JPanel`, `JButton`, `JList`, eventos y acciones). Estos archivos son útiles para practicar programación visual y eventos.

## Observaciones técnicas

- El proyecto tiene un enfoque didáctico, por lo que prioriza claridad sobre arquitectura avanzada.
- Hay nombres de archivos y clases con pequeñas inconsistencias ortográficas heredadas del material original.
- Algunos ejemplos gráficos usan rutas absolutas o supuestos locales del entorno, por lo que podrían requerir ajuste para ejecutarse en otra máquina.
- No todos los paquetes tienen una clase `main` única; varios contienen múltiples programas independientes.

## Recomendación de uso

La forma más práctica de trabajar este repositorio es abrirlo en el IDE, ejecutar cada clase de manera individual y revisar la documentación breve agregada en la cabecera de cada archivo para identificar rápidamente qué hace cada programa.
