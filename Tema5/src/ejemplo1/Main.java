package ejemplo1;
//REaliza la lectura del contenido de un archivo de texto y muestralo por pantalla


import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Main {

    static void main() {

        FileReader fr = null;

        try {

            fr = new FileReader("/home/estudiante/comandos26_oct_2026.txt");

           int leido = fr.read();

           while (leido != -1){

               System.out.print((char)leido);
               leido = fr.read();

           }

        } catch (FileNotFoundException e) {
            System.out.println("No se ha podido abrir el fichero");
        } catch (IOException e) {
            System.out.println("No se ha podido leer el caracter");
        }finally {
            try {
                if (fr != null) {
                    fr.close();
                }
            } catch (IOException e) {
                System.out.println("No se ha podido cerrar el flujo");
            }
        }
//        try {
//
//            int leido;
//
//            do {
//
//                 leido = fr.read();
//
//                System.out.println((char)leido);
//
//            }while(leido != -1 );
//
//        } catch (IOException e) {
//
//            System.out.println("No se ha podido leer el caracter");
//
//        }

    }
}
