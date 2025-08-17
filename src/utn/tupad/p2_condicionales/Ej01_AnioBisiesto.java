// Ejercicio 1 - Verificación de Año Bisiesto.
package utn.tupad.p2_condicionales;

import java.util.Scanner;

public class Ej01_AnioBisiesto {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        System.out.println("=== CALCULADORA DE AÑOS BISIESTOS ===");
        
        System.out.print("Ingrese un año: ");
        int anio = input.nextInt();
        
        if ((anio % 4 == 0 && anio % 100 != 0) || anio % 400 == 0) {
            System.out.println( anio + " es bisiesto.");
        } else {
            System.out.println(anio + " no es bisiesto.");
        }
        
        input.close();
    }
}