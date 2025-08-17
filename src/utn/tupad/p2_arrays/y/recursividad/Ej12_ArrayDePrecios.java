// Ejercicio 12 Modificación de un array de precios y visualización de resultados.
package utn.tupad.p2_arrays.y.recursividad;

public class Ej12_ArrayDePrecios {
    public static void main(String[] args) {
// Declaracion del array
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};
        
        System.out.println("Precios originales");
        imprimirPrecios(precios);
// Modificacion del elemento 3 del array
        precios[2] = 129.99;
        System.out.println("Precios modificados");
        imprimirPrecios(precios);
    }
// Metodo para imprimir precios
    static void imprimirPrecios(double[] precios) {
        for (int i = 0; i < precios.length; i++) {
            double precio = precios[i];
            System.out.println("Precio: $" + precio);
        }
    }
}
