import java.util.Scanner;
import java.util.Random;
/**
 * Ejercicio 01: "Adivina un número: Dada la dinámica de juego computacional, 
 * programar una solución que genere un número entero aleatorio entre 1-N , y 
 * solicita al usuario lo adivine; dé pistas si es que el usuario falla, 
 * advirtiendo la cantidad de intentos restantes. Si es que no logra adivinar, 
 * muestre el mensaje "GAME OVER" . 
 * @author Kenny Gualan
 * @version 1.0
 */

public class Ejercicio01_AdivinaNumero {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        Random ale = new Random();
        int numAle = ale.nextInt(21);
        int numAdivina = 0, limInt, numInt= 1,intRestantes;
        System.out.print("Adivina el numero,cuantos intentos quieres: ");
        limInt = tcl.nextInt();
        System.out.println("Que empieze el juego");
        System.out.println("Piensa un numero");
        while(numInt <= limInt){
            intRestantes = limInt - numInt;
            numAdivina = tcl.nextInt();
            if (numAdivina == numAle)
            {
                System.out.println("Bien,Adivinaste");
                break;
            }
            else
                if (numAle > numAdivina)
                System.out.println("MAL,es mayor.Intentos restantes: "
                        +intRestantes);
                else 
                    System.out.println("MAL,es menor.Intentos restantes: " 
                            +intRestantes);
            numInt++;
        }
        if (numAdivina != numAle)
            System.out.println("GAME OVER");    
        }
    }


/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */

