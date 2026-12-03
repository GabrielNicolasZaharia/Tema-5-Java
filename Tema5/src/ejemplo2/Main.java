//Realiza un programa que muestra los cien números premiados en una rifa y los guarde en un archivo (números de 5 cifras).mai

package ejemplo2;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

    static void main() {

        //100 veces pedimos numero premiado y lo escribimos en el fichero premiado.txt
        //amplia el programa para que cargue los datos premiados y los muestre

        escribePremiados();

        muestraPremiadosFichero();

    }

    public static void muestraPremiadosFichero(){

        try (FileReader fr = new FileReader("premiados.txt")){

            int leido = fr.read();

            while(leido != -1) {
                System.out.print((char)leido);
                leido = fr.read();
            }

        } catch (IOException e) {
            System.out.println("No se ha podido abrir el fichero");
        }

    }

    public static void escribePremiados(){

        for (int i = 0; i < 100; i++) {

            try (FileWriter fw = new FileWriter("premiados.txt", true)) {

                fw.write(dameNumPremiado());
                fw.write("\n");

            } catch (IOException e) {

                System.out.println("No se ha podido acceder al fichero");

            }

        }
    }



    public static String dameNumPremiado(){

        String premiado = String.format("%5d", (int)(Math.random() * 100000));


        return premiado;
    }

}
