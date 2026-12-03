//Haz un programa que haga uso del filtrado para leer caracteres apoyándose en un buffer de manera que se puedan leer líneas enteras de caracteres.
// (readLine(), fin será null).

package ejemplo6;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Main {

    static void main()  {

        try (BufferedReader br = new BufferedReader(new FileReader("/home/estudiante/el_quijote.txt"))){
            String frase;
            while ((frase = br.readLine()) != null){
                System.out.println(frase);
            }
        }catch (FileNotFoundException e){
            System.out.println("No se ha podido leer el fichero");
        }catch (IOException e ){
            System.out.println("No se ha podido abrir el fichero");
        }

    }


}
