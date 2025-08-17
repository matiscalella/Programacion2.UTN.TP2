// Ejercicio 3 - Clasificacion de Edad
package utn.tupad.p2_condicionales;

import java.util.Scanner;

public class Ej03_ClasificacionDeEdad {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        int edad;
// Validacion del dato ingresado por el usuario.
        do {
            System.out.print("Ingrese su edad (1 a 100): ");
            edad = input.nextInt();
            if (edad < 1 || edad > 100)
                System.out.println("Ingreso un valor invalido, intente nuevamente.");
        } while (edad < 1 || edad > 100);
        
// Clasificacion de la edad
        if (edad > 0 && edad < 12) {
            System.out.println("Eres un Niño.");
        }
        else if (12 <= edad && edad <= 17) {
            System.out.println("Eres un Adolescente.");
        }
        else if (edad >= 18 && edad <= 59) {
            System.out.println("Eres un Adulto.");
        }
        else if (edad >= 60) {
            System.out.println("Eres un Adulto Mayor.");
        } else {
            System.out.println("Edad inválida.");
        }
        
        input.close();
    }
  
}
