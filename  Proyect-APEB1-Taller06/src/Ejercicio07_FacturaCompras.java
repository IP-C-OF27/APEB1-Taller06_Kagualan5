import java.util.Scanner;
/**
 * Ejercicio 07:Factura de compras: Una empresa de comercialización de 
 computadoras realiza el proceso de venta haciendo un descuento por tipo de 
 cliente:
Si es cliente tipo 1 hay un descuento del 10%
Si es cliente tipo 2 hay un descuento del 20%
En caso de que sea otro tipo de cliente, no hay descuento.
Generar un proceso que permita ingresar 7 ventas: por cada venta preguntar los 
siguientes datos:
Nombre del cliente
Costo de la computadora (solo se vende una computadora por transacción)
Tipo de cliente
Presentar el siguiente informe:
Cliente tipo 1, compra computadora con precio $100
 * @author Kenny Gualan
 * @version 1.0
 */

public class Ejercicio07_FacturaCompras{
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre;
        String reporte = "";
        double costoCompu, descuento, totalPago;
        int tipocliente;
        for (int cont = 1; cont <= 7; cont++) 
        {
            System.out.print("Ingrese el nombre del cliente " + cont + ": ");
            nombre = tcl.nextLine();
            System.out.print("Ingrese el costo de la computadora: ");
            costoCompu = tcl.nextDouble();
            System.out.print("Ingrese el tipo de cliente: ");
            tipocliente = tcl.nextInt();
            tcl.nextLine();
            switch (tipocliente) 
            {
                case 1:
                    descuento = costoCompu * 0.10;
                    break;
                case 2:
                    descuento = costoCompu * 0.20;
                    break;
                default:
                    descuento = 0;
                    break;
            }
            totalPago = costoCompu - descuento;
            reporte += nombre + " Cliente tipo " + tipocliente + ", compra "
                    + "computadora con precio " + costoCompu + ", su total a "
                    + "pagar es: " + totalPago + "\n";
        }
        System.out.println("\n" + reporte);
    }
}
/***
 * EVIDENCIA DEL RUN:
run:
Ingrese el nombre del cliente 1: Grace
Ingrese el costo de la computadora: 1150
Ingrese el tipo de cliente: 1
Ingrese el nombre del cliente 2: Jeremi
Ingrese el costo de la computadora: 900
Ingrese el tipo de cliente: 2
Ingrese el nombre del cliente 3: Andrea
Ingrese el costo de la computadora: 800
Ingrese el tipo de cliente: 3
Ingrese el nombre del cliente 4: Ana
Ingrese el costo de la computadora: 1170
Ingrese el tipo de cliente: 5
Ingrese el nombre del cliente 5: Carlos
Ingrese el costo de la computadora: 650
Ingrese el tipo de cliente: 1
Ingrese el nombre del cliente 6: Camila
Ingrese el costo de la computadora: 2000
Ingrese el tipo de cliente: 2
Ingrese el nombre del cliente 7: Patricio
Ingrese el costo de la computadora: 950
Ingrese el tipo de cliente: 2

Grace Cliente tipo 1, compra computadora con precio 1150.0, su total a pagar es:
1035.0
Jeremi Cliente tipo 2, compra computadora con precio 900.0, su total a pagar es: 
720.0
Andrea Cliente tipo 3, compra computadora con precio 800.0, su total a pagar es: 
800.0
Ana Cliente tipo 5, compra computadora con precio 1170.0, su total a pagar es: 
1170.0
Carlos Cliente tipo 1, compra computadora con precio 650.0, su total a pagar es:
585.0
Camila Cliente tipo 2, compra computadora con precio 2000.0, su total a pagar 
es: 1600.0
Patricio Cliente tipo 2, compra computadora con precio 950.0, su total a pagar 
es: 760.0
BUILD SUCCESSFUL (total time: 2 minutes 34 seconds)
 */
