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
        String tabla = "";
        int dias;
        double costoDia, CantCancelar;
        
        System.out.println("---Nomina Empresa ---");
      for (int i = 1; i <= 5; i++) {

    System.out.println("\nEmpleado " + i);

    System.out.print("Ingrese el nombre: ");
    nombre = tcl.nextLine();

    System.out.print("Ingrese los dias trabajados: ");
    dias = tcl.nextInt();

    System.out.print("Ingrese el costo por dia: ");
    costoDia = tcl.nextDouble();
       tcl.nextLine();
    CantCancelar = dias * costoDia;

  tabla = tabla + String.format("%-15s %-10d %-15.2f %-15.2f%n",
        nombre, dias, costoDia, CantCancelar);
}
System.out.println("\n--------- NOMINA EMPRESA ---------");
System.out.printf("%-15s %-10s %-15s %-15s%n","NOMBRE", "DIAS", "COSTO/DIA",
        "TOTAL");
System.out.println(tabla);
}
}


/***
 run:
---Nomina Empresa ---

Empleado 1
Ingrese el nombre: Kenny
Ingrese los dias trabajados: 5
Ingrese el costo por dia: 8

Empleado 2
Ingrese el nombre: Matias
Ingrese los dias trabajados: 5
Ingrese el costo por dia: 4

Empleado 3
Ingrese el nombre: Luis
Ingrese los dias trabajados: 6
Ingrese el costo por dia: 4

Empleado 4
Ingrese el nombre: Grace
Ingrese los dias trabajados: 7
Ingrese el costo por dia: 6

Empleado 5
Ingrese el nombre: Ana
Ingrese los dias trabajados: 11
Ingrese el costo por dia: 8

--------- NOMINA EMPRESA ---------
NOMBRE          DIAS       COSTO/DIA       TOTAL          
Kenny           5          8,00            40,00          
Matias          5          4,00            20,00          
Luis            6          4,00            24,00          
Grace           7          6,00            42,00          
Ana             11         8,00            88,00          

BUILD SUCCESSFUL (total time: 41 seconds)
 */