// Ejercicio 8 Cálculo del Precio Final con impuesto y descuento.
package utn.tupad.p2_funciones;

import java.util.Scanner;

public class Ej08_CalculoDePrecioFinal {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double precioBase, descuento, impuesto, valorFinal;

        System.out.println("=== Calculadora de Precio Final (con impuesto y descuento) ===");
        
// Ingreso del precio base, porcentaje de impuesto y porcentaje de descuento
        System.out.print("Ingrese el precio base del producto: ");
        precioBase = input.nextDouble();
        System.out.print("Ingrese el impuesto en porcentaje (Ejemplo: 10 para 10%): ");
        impuesto = input.nextDouble();
        impuesto = impuesto / 100; // conversion del impuesto a valor decimal
        System.out.print("Ingrese el descuento en porcentaje (Ejemplo: 5 para 5%): ");
        descuento = input.nextDouble();
        descuento = descuento / 100; // conversion del descuento a valor decimal
        valorFinal = calcularPrecioFinal(precioBase, impuesto, descuento);
        
        System.out.println("El precio final del producto es: " + valorFinal);
        input.close();
        
    }
// Declaracion del metodo calcularPrecioFinal        
    public static double calcularPrecioFinal(double precioBase, double impuesto, double descuento){
            double precioFinal = precioBase + (precioBase * impuesto) - (precioBase * descuento);
            return precioFinal;
        }
}
