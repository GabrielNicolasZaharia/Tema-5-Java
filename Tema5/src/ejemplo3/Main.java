//Realiza un programa que compare si dos archivos pasados como argumento al correr el programa,
// son o no idénticos en contenido.

package ejemplo3;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

//        System.out.println("Primer fichero: " + args[0]);
//        System.out.println("Segundo fichero: " + args[1]);
    try {


        if (sonIgualesLosFicheros(args[0], args[1])) {
            System.out.println("Los ficheros son iguales");
        } else {
            System.out.println("Los ficheros son diferentes");
        }
    }catch(Exception e){
            System.out.println(e.getMessage());
        }

    }

    public static boolean sonIgualesLosFicheros(String fichero1, String fichero2){

        boolean sonIguales = false;


        try (FileInputStream fis1 = new FileInputStream(fichero1); FileInputStream fis2 = new FileInputStream(fichero2)){
            int leido1, leido2;
            do {

//archivos mientras sean iguales y se lean y/o acabe el fichero

                leido1 = fis1.read();
                leido2 = fis2.read();

//                if (fis1.read() != fis2.read()){
//                    return false;
//                }
            }while (leido1 == leido2 && leido1 != -1 );

            sonIguales = (leido1 == leido2);

        }catch (FileNotFoundException e){
            System.out.println("NO pude leer el mensaje");
        }
        catch (IOException e) {
            System.out.println("No se ha podido abrir el fichero");
        }

       return sonIguales;


    }

}
