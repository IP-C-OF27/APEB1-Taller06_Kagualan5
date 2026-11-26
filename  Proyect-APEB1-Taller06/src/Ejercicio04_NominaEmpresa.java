import java.util.Scanner;
/**
 * Ejercicio 04:Nómina empresa: Realizar un programa Java que permita pedir por
 * teclado el nombre de 5 empleados. Por cada empleado se debe solicitar el 
 * nombre, número de días trabajados y costo del día de trabajo. Calcular el 
 * valor a cancelar por la empresa para cada empleado. Presentar un informe 
 * como el siguiente:
 * NOMBRE	NUMERO DE DÍAS TRABAJADOS  COSTO DEL DÍA    CANTIDAD A CANCELAR
  Nombre 1	10	                      2,5 $	             25 $
  Nombre 2	11	                      2 dólares	         22 dólares
  Nombre 3	9	                      $3	         27 dólares
  Nombre 4	5	                      4 dólares	            20 $
  Nombre 5	12	                      2 dólares	         24 dólares
  * @author Kenny Gualan
 * @version 1.0
 */

public class Ejercicio04_NominaEmpresa{
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre;
        int dias;
        double costoDia, CantCancelar;
        
        System.out.println("--Nomina Empresa--");
        for (int i = 1; i <= 5; i++) {

    System.out.println("\nEmpleado " + i);

    System.out.print("Ingrese el nombre: ");
    nombre = tcl.nextLine();

    System.out.print("Ingrese los dias trabajados: ");
    dias = tcl.nextInt();

    System.out.print("Ingrese el costo por dia: ");
    costoDia = tcl.nextDouble();

    CantCancelar = dias * costoDia;

    System.out.println("Nombre: " + nombre);
    System.out.println("Dias trabajados: " + dias);
    System.out.println("Costo por dia: " + costoDia);
    System.out.println("Cantidad a cancelar: " + CantCancelar);

    tcl.nextLine();
    }
}

/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */
