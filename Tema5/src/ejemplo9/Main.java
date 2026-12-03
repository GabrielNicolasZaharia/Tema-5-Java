//Utilizar un printWriter para escribir cadenas con formato sobre un archivo.

package ejemplo9;

import java.io.IOException;
import java.io.PrintWriter;

public class Main {

    static void main() {

        try (PrintWriter pw = new PrintWriter("/home/estudiante/ejemplo9.txt")){

            for (int i = 0; i < 10; i++) {
                pw.format("Un numero con dos decimales es: %.2f" ,Math.random());
                pw.println();

            }

        }catch (IOException e){
            System.out.println("No se ha encontrado el archivo");
        }

    }
}
