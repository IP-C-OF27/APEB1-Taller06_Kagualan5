import java.util.Scanner;
/**
 * Ejercicio 05:Generar una solución que permita ingresar jugadores de fútbol; 
por cada jugador se debe solicitar:
Nombre el jugador
Posición en el campo de juego
Edad
Estatura
El ciclo de ingreso de información deberá terminar cuando el usuario lo decida. 
* Se debe imprimir el siguiente informe (usar una cadena de acumulación) :
Listado de Jugadores
1. Alexander Dominguez -Arquero-, edad 32, estatura 1.95
2. Xavier Arreaga -Defensa-, edad 24, estatura 1.85
3. Moisés Caicedo -Mediocentro-, edad 19, estatura 1.88
4. Ángel Mena -Delantero-, edad 32, estatura 1.75
5. Michael Estrada -Delantero-, edad 27, estatura 1.93
Promedio de edades:  26.8
Promedio de estaturas: 1.87
 * @author Kenny Gualan
 * @version 1.0
 */
public class Ejercicio05_Equipodefútbol{
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String Nombre,PosicionCampo;
        String listado="";
        int respuesta;
        int edad,SumaEdad=0,contador=0;
        double estatura,SumaEstatura=0;
        System.out.println("Listado de Jugadores");
        System.out.println("Desea ingresar un jugador(S/N)?");
        respuesta= tcl.next().charAt(0);
        tcl.nextLine();
        while(respuesta == 'S'||respuesta =='s'){
            System.out.println("Ingrese el nombre");
            Nombre= tcl.nextLine();
            System.out.println("Ingrese la posición de Campo");
            PosicionCampo = tcl.nextLine();
            System.out.println("Ingrese la edad");
            edad= tcl.nextInt();
            System.out.println("Ingrese la estatura");
            estatura= tcl.nextDouble();
            tcl.nextLine();
            contador++;
            SumaEdad += edad;
            SumaEstatura += estatura;
            listado = listado + contador + ". " + Nombre + " -" + PosicionCampo 
                    + "-, edad " + edad + ", estatura " + estatura + "\n";
            System.out.println("Desea ingresar otro jugador(S/N)");
            respuesta=tcl.next().charAt(0);
            tcl.nextLine();
        }
        System.out.println("\nListado de Jugadores");
        System.out.println(listado);

        if (contador > 0) {
            double PromEdad,PromEstatura;
            PromEdad=SumaEdad/(double)contador;
            PromEstatura=SumaEstatura/contador;
            System.out.printf("Promedio de edades: %.1f%n", PromEdad);
            System.out.printf("Promedio de estaturas: %.2f%n", PromEstatura);
        }else{
                    System.out.println("No se ingresaron Jugadores");
                    }
        tcl.close();
        }   
    }
/***
 * EVIDENCIA DEL RUN:
run:
Listado de Jugadores
Desea ingresar un jugador(S/N)?
S
Ingrese el nombre
Luis
Ingrese la posici�n de Campo
Delantero
Ingrese la edad
19
Ingrese la estatura
1,75
Desea ingresar otro jugador(S/N)
S
Ingrese el nombre
Carlos
Ingrese la posici�n de Campo
Mediocentro
Ingrese la edad
18
Ingrese la estatura
1,66
Desea ingresar otro jugador(S/N)
S
Ingrese el nombre
Mateo
Ingrese la posici�n de Campo
Arquero
Ingrese la edad
17
Ingrese la estatura
1,85
Desea ingresar otro jugador(S/N)
S
Ingrese el nombre
Andres
Ingrese la posici�n de Campo
Delantero
Ingrese la edad
20
Ingrese la estatura
1,85
Desea ingresar otro jugador(S/N)
N

Listado de Jugadores
1. Luis -Delantero-, edad 19, estatura 1.75
2. Carlos -Mediocentro-, edad 18, estatura 1.66
3. Mateo -Arquero-, edad 17, estatura 1.85
4. Andres -Delantero-, edad 20, estatura 1.85

Promedio de edades: 18,5
Promedio de estaturas: 1,78
BUILD SUCCESSFUL (total time: 1 minute 22 seconds)
 */
