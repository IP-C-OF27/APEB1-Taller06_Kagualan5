import java.util.Scanner;
/**
 * Ejercicio 06: Informe de notas: Generar un programa Java que permita ingresar
 * 4 estudiantes; por cada uno de ellos ingresa el nombre del estudiante, el 
 * promedio de ciclo. Presentar el siguiente informe

NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO
Estudiante 1	           10	        Aprobado
Estudiante 2	           6.9	        Reprobado
Estudiante 3	            7	        Aprobado
Estudiante 4	            5	        Reprobado
Atención : con base al valor del promedio, usted debe asignar en cada registro 
ESTADO de: Aprobado o Reprobado . (Nota: se reprueba cuando la nota es menor a 
7 pts.)
 * @author Kenny Gualan
 * @version 1.0
 */
public class Ejercicio06_InformeNotas{
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre, estado;
        double promedioCiclo;
        String reporte = "NOMBRE DEL ESTUDIANTE\tPROMEDIO\tESTADO\n";
        for (int cont = 1; cont <= 4; cont++) {
    System.out.print("Ingrese el nombre del estudiante " + cont + ": ");
    nombre = tcl.nextLine();
    System.out.print("Ingrese el promedio de ciclo del estudiante: ");
    promedioCiclo = tcl.nextDouble();
    tcl.nextLine();

    if (promedioCiclo >= 7) {
        estado = "Aprobado";
    } else {
        estado = "Reprobado";
    }
    reporte = reporte + String.format("%-25s %-12.2f %-15s\n", nombre, 
            promedioCiclo, estado);
} 
System.out.println("\n" + reporte);
    }
}
/***
run:
Ingrese el nombre del estudiante 1: Juan
Ingrese el promedio de ciclo del estudiante: 6,6
Ingrese el nombre del estudiante 2: Ana
Ingrese el promedio de ciclo del estudiante: 8
Ingrese el nombre del estudiante 3: Maria
Ingrese el promedio de ciclo del estudiante: 7
Ingrese el nombre del estudiante 4: Martin
Ingrese el promedio de ciclo del estudiante: 9

NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO
Juan                      6,60         Reprobado      
Ana                       8,00         Aprobado       
Maria                     7,00         Aprobado       
Martin                    9,00         Aprobado       

BUILD SUCCESSFUL (total time: 39 seconds)
 */
