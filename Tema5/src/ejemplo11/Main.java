//Desarrolla un programa que pida al usuario:
//El nombre de un archivo existente
//Un nuevo nombre El programa debe renombrar el archivo y mostrar un mensaje de éxito o error.

package ejemplo11;

import java.io.File;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Dime el nombre del archivo");
        String nombreOG = sc.nextLine();

        System.out.println("Dime el nombre nuevo");
        String nombreND = sc.nextLine();

        File ficheroOG = new File(nombreOG);

        if (ficheroOG.renameTo(new File(nombreND))){
            System.out.println("Se ha cambiado el nombre del archivo");
        }else{
            System.out.println("No se ha cambiado el nombre del archivo");
        }

    }
}
