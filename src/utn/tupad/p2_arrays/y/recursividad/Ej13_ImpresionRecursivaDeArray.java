// Ejercicio 13 Impresión recursiva de arrays antes y después de modificar un elemento.
package utn.tupad.p2_arrays.y.recursividad;

public class Ej13_ImpresionRecursivaDeArray {
    public static void main(String[] args) {
        
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};
        System.out.println("Precios originales");
        imprimirPreciosRecursivo(precios, 0);
        
// Modificacion del elemento 3 del array
        precios[2] = 129.99;
        System.out.println("Precios modificados: ");
        imprimirPreciosRecursivo(precios, 0);
        
    }
    
// Declaracion del metodo para imprimir precios de forma recursiva
    static void imprimirPreciosRecursivo(double[] arrayDeElementos, int indiceDelArray){
// Caso base
        if (indiceDelArray == arrayDeElementos.length) return; // caso base
// Paso recursivo
        System.out.println("Precio: $" + arrayDeElementos[indiceDelArray]);
        imprimirPreciosRecursivo(arrayDeElementos, indiceDelArray + 1);
    }
}
