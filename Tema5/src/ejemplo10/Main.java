//Escribe un programa que solicite al usuario el nombre de un archivo y verifique si existe en el directorio actual.
// El programa debe mostrar "El archivo existe" o "El archivo no existe" según corresponda.

package ejemplo10;

import jdk.swing.interop.SwingInterOpUtils;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime el nombre del archivo");
        String nombreArchivo = sc.nextLine();

        File archivo = new File(nombreArchivo);
        if ( archivo.exists())
            System.out.println("El archivo existe");
        else
            System.out.println("El archivo no existe");

        System.out.println("El ficher " + ((new File((sc.nextLine())).exists())?"": "no ") + "existe");

    }
}
