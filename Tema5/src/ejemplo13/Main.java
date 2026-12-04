//Desarrolla una aplicación simple para una tienda en línea. Actualmente,
// tienes una clase llamada "Producto" que maneja toda la lógica relacionada con los productos.
//
//Esta clase tiene métodos para:
//
//Obtener información del producto
//Calcular el precio con impuestos
//Guardar el producto en un fichero
//Hacer informes del stock de productos
//
//Tu tarea es refactorizar esta clase aplicando el Principio de Responsabilidad Única (SRP) del SOLID.
// Debes dividir la clase "Producto" en clases más pequeñas y especializadas, cada una con una única responsabilidad.
//
//Crea las siguientes clases:
//
//Producto: Solo contiene la información básica del producto.
//CalculadoraPrecio: Maneja los cálculos relacionados con el precio.
//AlmacenProducto: Se encarga de guardar y recuperar productos de los ficheros.
//RevisarStock: Maneja las notificaciones relacionadas con el inventario.

package ejemplo13;

public class Main {
    static void main() {
        System.out.println("Main");
    }
}
