//Escribe un programa que muestre los nombres de los archivos y los directorios que se encuentren en un directorio que se pase como argumento (args[0]).

package ejemplo7;

import java.io.File;

public class Main {
    static void main(String[] args) {

        //linux ./subdirectorio/fichero.txt
        //windows .\subdirectorio\fichero.txt

        //general ".+ File.separator + "subdirectorio" + File.separator + "fichero.txt"

        System.out.println(args[0]);

        File miDirectorio = new File(args[0]);


        System.out.println("Es un directorio? " + miDirectorio.isDirectory());
        System.out.println("Es un fichero? " + miDirectorio.isFile());

        //existe el fichero nombreFichero en el directorio?=
        String nombreFichero = "error.txt";
        String rutaCompletaFichero = args[0] + File.separator + nombreFichero;

        File miFichero = new File(rutaCompletaFichero);

        System.out.println("El fichero " + nombreFichero + " existe en el directorio? " + miFichero.exists());
        System.out.println("El directorio contiene: \n" );

        String[] contenido = miDirectorio.list();

        for (int i = 0; i < contenido.length ; i++) {
            System.out.println(contenido[i]);
        }



    }
}
