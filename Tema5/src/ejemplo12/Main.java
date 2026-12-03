//Realiza un programa para cifrar y descifrar ficheros por el método César, pudiendo indicar la cantidad "desplazada" de caracteres.
// Haz que se pueda pasar por parámetro el fichero de entrada y el de salida sea el mismo con _cifrado añadido al nombre.
// Que se puedan introducir por parámetro tanto el fichero a cifrar como el desplazamiento.
// Si no se da desplazamiento se tomará 3. Si no se da fichero, se indicarán las instrucciones de uso.

package ejemplo12;

import java.io.*;
//import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

//        Scanner sc = new Scanner(System.in);
//
//
//        System.out.println("Dime el numero de lo que quieras hacer");
//
//        int num = sc.nextInt();

        if (args.length < 2) {
            mostrarInstrucciones();
            return;
        }

        String modo = args[0].toLowerCase();
        String rutaEntrada = args[1];
        int desplazamiento = 3;


        if (args.length >= 3) {
            try {
                desplazamiento = Integer.parseInt(args[2]);
            } catch (NumberFormatException e) {
                System.out.println("Error: El desplazamiento debe ser un número entero.");
                mostrarInstrucciones();
                return;
            }
        }


        String sufijo;
        if (modo.equals("-c") || modo.equals("cifrar")) {
            sufijo = "_cifrado";
        } else if (modo.equals("-d") || modo.equals("descifrar")) {
            sufijo = "_descifrado";
            desplazamiento = -desplazamiento;
        } else {
            mostrarInstrucciones();
            return;
        }

        String rutaSalida = generarNombreSalida(rutaEntrada, sufijo);


        try (BufferedReader br = new BufferedReader(new FileReader(rutaEntrada));
             BufferedWriter bw = new BufferedWriter(new FileWriter(rutaSalida))) {

            int c;
            while ((c = br.read()) != -1) {
                bw.write(aplicarCesar((char) c, desplazamiento));
            }
            System.out.println("Proceso completado. Fichero generado: " + rutaSalida);

        } catch (IOException e) {
            System.out.println("Error al procesar el fichero: " + e.getMessage());
        }
    }

    public static char aplicarCesar(char c, int desp) {

        if (c >= 'A' && c <= 'Z') {
            int pos = (c - 'A' + desp) % 26;
            if (pos < 0) pos += 26;
            return (char) ('A' + pos);

        } else if (c >= 'a' && c <= 'z') {
            int pos = (c - 'a' + desp) % 26;
            if (pos < 0) pos += 26;
            return (char) ('a' + pos);
        }
        return c;
    }

    public static String generarNombreSalida(String ruta, String salida) {
        int punto = ruta.lastIndexOf('.');
        if (punto != -1) {
            return ruta.substring(0, punto) + salida + ruta.substring(punto);
        }
        return ruta + salida;
    }

    public static void mostrarInstrucciones() {
        System.out.println("Uso: java ejemplo12.Main [desplazamiento]");
        System.out.println(" -c (cifrar) o -d (descifrar)");
        System.out.println("Ruta del archivo de texto a procesar");
        System.out.println("Opcional. Número de posiciones (por defecto 3)");
        System.out.println("Ejemplo: java ejemplo12.Main -c archivo.txt 5");
    }



}
