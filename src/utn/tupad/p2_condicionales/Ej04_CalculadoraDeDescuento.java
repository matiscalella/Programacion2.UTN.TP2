// Ejercicio 4 - Calculadora de Descuento
package utn.tupad.p2_condicionales;

import java.util.Scanner;

public class Ej04_CalculadoraDeDescuento {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double precioProducto, porcentajeDescuento = 0, precioFinal;
        char categoria;
        
        System.out.println("=== Calculadora de Descuentos ===");
        do {
            System.out.print("Ingrese el precio del producto: ");
            precioProducto = input.nextDouble();
            if (precioProducto <= 0) {
                System.out.println("El precio debe ser mayor que 0. Intente nuevamente.");
            }
        } while (precioProducto <= 0);
        
        System.out.print("Ingrese la categoría del producto (A, B o C): ");
        categoria = input.next().charAt(0);
        
        switch (categoria) {
            case 'A':
            case 'a':
                porcentajeDescuento = 10;
                
                break;
            case 'B':
            case 'b':
                porcentajeDescuento = 15;
                
                break;
            case 'C':
            case 'c':
                porcentajeDescuento = 20;
                
                break;
            default:
                System.out.println("Operacion Invalida");
                return;
        }
        
        precioFinal = precioProducto - (precioProducto * (porcentajeDescuento / 100));
        System.out.println("Descuento aplicado: " + porcentajeDescuento + "%");
        System.out.println("Precio final: " + precioFinal);
        input.close();
       
    }
}
