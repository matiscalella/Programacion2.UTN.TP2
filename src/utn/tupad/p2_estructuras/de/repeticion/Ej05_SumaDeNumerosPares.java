// Ejercicio 5 - Suma de Numeros Pares (while)
package utn.tupad.p2_estructuras.de.repeticion;

import java.util.Scanner;

public class Ej05_SumaDeNumerosPares {
    public static void main(String[] args) {
        int numeroIngresado, suma = 0;
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== Suma de Numeros Pares ===");
        System.out.print("Ingrese un número (0 para terminar): ");
        numeroIngresado = input.nextInt();
        
        while (numeroIngresado != 0) {
            if (numeroIngresado % 2 == 0) {
                suma += numeroIngresado;
                
            } 
            System.out.print("Ingrese un número (0 para terminar): ");
            numeroIngresado = input.nextInt();
                       
        }
        
        System.out.println("La suma de los números pares es: " + suma);
        input.close();
        
    }
}
