//Utilizar un buffer para escribir en un archivo de caracteres una cadena de caractes (por ejemplo esta es la línea número 1...).
//Utilizar el método newLine() que dará por finalizada la línea según SO (no siempre es \n)

package ejemplo8;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

    static void main() {

        String archivo = "archivo.txt";

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))){

            for (int i = 0; i < 10; i++) {
                bw.write("Esta es la linea numero: " + (i+1));
                bw.newLine();
            }
            bw.flush();
            
        }catch (IOException e){
            System.out.println("No se ha podido leer el archivo");
        }

    }
}
