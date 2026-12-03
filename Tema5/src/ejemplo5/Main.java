//Realiza un programa que vuelque un array de nombre y un array de edades correspondientes en un archivo en formato nombre edad y
// otro que los lea (DataInputStream, DataOutputStream, writeUTF(nombre), writeInt(edad)).

package ejemplo5;

import java.io.*;

public class Main {

    static void main() {




    }

    public static void muestraContenidoFichero(){

    }

    public static void escribeContenidoFicher(){
        String nombre = "Pepito" ;
        int edad = 22;


        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream("datos.dat", true))){
            dos.writeUTF(nombre);
            dos.writeInt(edad);

        }catch (FileNotFoundException e){
            System.out.println("No se ha encontrado el fichero");
        }catch (IOException e){
            System.out.println("No se ha podido escribir el fichero");
        }

    }

}
