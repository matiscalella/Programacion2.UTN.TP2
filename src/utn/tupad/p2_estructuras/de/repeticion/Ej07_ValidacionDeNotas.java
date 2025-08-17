// Ejercicio 7 - Validacion de notas entre 0 y 10 con do-while
package utn.tupad.p2_estructuras.de.repeticion;

import java.util.Scanner;

public class Ej07_ValidacionDeNotas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int nota; 
        
        do {
            System.out.print("Ingrese una nota (0-10): ");
            nota = input.nextInt();
            if (nota < 0 || nota > 10) {
                System.out.println("Error: Nota inválida. Ingrese una nota entre 0 y 10.");
            }
        } while (nota < 0 || nota > 10 );
        
        System.out.println("Nota guardada correctamente.");
        input.close();
    }
 
}
