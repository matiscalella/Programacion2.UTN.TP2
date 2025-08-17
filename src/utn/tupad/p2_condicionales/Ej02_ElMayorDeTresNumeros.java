// Ejercicio 2 - Calculadora del mayor de tres numeros.
package utn.tupad.p2_condicionales;

import java.util.Scanner;

public class Ej02_ElMayorDeTresNumeros {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num1, num2, num3, elMayor;
        System.out.println("=== Calculadora del Mayor de Tres Numeros ===");
        
// Ingreso de los numeros por el usuario.
        System.out.print("Ingrese el primer numero: ");
        num1 = input.nextInt();
        System.out.print("Ingrese el segundo numero: ");
        num2 = input.nextInt();
        System.out.print("Ingrese el tercer numero: ");
        num3 = input.nextInt();
        
// Calculos para determinar el mayor
        elMayor = num1;
        if (elMayor < num2) elMayor = num2;            
        if (elMayor < num3) elMayor = num3;
    
        System.out.println(elMayor + " es el numero mas grande de los ingresados."); 
        input.close();
    }
}
