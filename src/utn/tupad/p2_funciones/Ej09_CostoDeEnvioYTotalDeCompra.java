// Ejercicio 9 Composición de funciones para calcular costo de envío y total de compra.
package utn.tupad.p2_funciones;

import java.util.Scanner;

public class Ej09_CostoDeEnvioYTotalDeCompra {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double precioProducto, pesoPaquete, resultadoCostoEnvio, totalAPagar;
        String zonaEnvio;
        
        System.out.println("*** Calculadora de Costo Total (producto + envio) ***");
        
// Ingreso de precio del producto, peso y zona de envio.
        System.out.print("Ingrese el precio del producto: ");
        precioProducto = input.nextDouble();
        
        System.out.print("Ingrese el peso del paquete en kg: ");
        pesoPaquete = input.nextDouble();
        input.nextLine();
        
        // Validacion para el ingreso de la zona
        do {
            System.out.print("Ingrese la zona de envío (Nacional/Internacional): ");
            zonaEnvio = input.nextLine();
            
            if (!zonaEnvio.equalsIgnoreCase("Nacional") && !zonaEnvio.equalsIgnoreCase("Internacional")) {
                System.out.println("Debe ingresar /'Nacional o Internacional/' Intente nuevamente: ");
            }
        } while (!zonaEnvio.equalsIgnoreCase("Nacional") && !zonaEnvio.equalsIgnoreCase("Internacional"));

// Calculo del costo de envio
        resultadoCostoEnvio = calcularCostoEnvio(pesoPaquete, zonaEnvio);
        System.out.println("El costo de envío es: " + resultadoCostoEnvio);
// Calculo del costo total
        totalAPagar = calcularTotalCompra(precioProducto, resultadoCostoEnvio);
        System.out.println("El total a pagar es: " + totalAPagar);
        input.close();
        
        
    }
    
// Declaracion de metodos
    // Metodo para calcular costo de envio
    static double calcularCostoEnvio(double peso, String zona) {
        double costoEnvio = 0;
        if (zona.equalsIgnoreCase("nacional")) {
            costoEnvio = 5 * peso;
        }
        else if (zona.equalsIgnoreCase("internacional")) {
            costoEnvio = 10 * peso;
        }        
        return costoEnvio;
    }
    // Metodo para calcular el total de la compra
    static double calcularTotalCompra(double precioProducto, double costoEnvio) {
        double precioTotal = precioProducto + costoEnvio;
        return precioTotal;
    }
}
