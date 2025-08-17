// Ejercicio 11 Cálculo de descuento especial usando variable global.
package utn.tupad.p2_funciones;

import java.util.Scanner;

public class Ej11_DescuentoEspecial {
    static double descuento = 0.10;
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double precioProducto;
// Ingreso de datos
        System.out.println("=== Calculadora de Descuento ===");
        System.out.print("Ingrese el precio del producto: ");
        precioProducto = input.nextDouble();
// Calculos e impresion
        calcularDescuentoEspecial(precioProducto);
        input.close();
    }
    static void calcularDescuentoEspecial(double precio){
        double descuentoAplicado = precio * descuento;
        double precioFinal = precio - descuentoAplicado;
        System.out.println("El descuento especial aplicado es: " + descuentoAplicado);
        System.out.println("El precio final con descuento es: " + precioFinal);
    }
}
