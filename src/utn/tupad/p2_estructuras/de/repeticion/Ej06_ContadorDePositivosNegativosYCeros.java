// Ejercicio 6 - Contador de positivos, negativos y ceros (for)
package utn.tupad.p2_estructuras.de.repeticion;

import java.util.Scanner;

/**
 *
 * @author matia
 */
public class Ej06_ContadorDePositivosNegativosYCeros {
    public static void main(String[] args) {
        
                
// Declaracion de input y variables
        Scanner input = new Scanner(System.in);
        int numeroIngresado, positivos = 0, negativos = 0, ceros = 0;
        System.out.println("=== Contador de positivos, negativos y ceros  ===");
// Inicio del ciclo for con contador hasta 10 inclusive
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el numero " + i + ": ");
            numeroIngresado = input.nextInt();
            if (numeroIngresado > 0) {
                positivos++;
            }
            else if (numeroIngresado == 0) {
                ceros++;
            }
            else  {
                negativos++;    
            }
        }
// Impresion de resultados
        System.out.println("Resultados");
        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("Ceros: " + ceros);
        
    }
}
