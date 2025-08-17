// Ejercicio 10 Actualización de stock a partir de venta y recepción de productos.
package utn.tupad.p2_funciones;

import java.util.Scanner;

public class Ej10_ActualizacionDeStock {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int stock, vendidos, recibidos, nuevoStock;
// Ingreso de datos del usuario
        System.out.print("Ingrese el stock actual del producto: ");
        stock = input.nextInt();
        System.out.print("Ingrese la cantidad vendida: ");
        vendidos = input.nextInt();
        System.out.print("Ingrese la cantidad recibida: ");
        recibidos = input.nextInt();
// Actualizacion del stock
        nuevoStock = actualizarStock(stock, vendidos, recibidos);
        System.out.println("El nuevo stock del producto es: " + nuevoStock);
        input.close();
    }
    
    static int actualizarStock(int stockActual, int cantidadVendida,
int cantidadRecibida){
        int nuevoStock = stockActual - cantidadVendida + cantidadRecibida;
        return nuevoStock;
    }
}
