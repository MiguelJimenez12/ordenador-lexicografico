package mx.unam.ciencias.edd.proyecto1;
import mx.unam.ciencias.edd.Lista;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Salida {
    public static void imprime(Lista<String> lineas, String archivo) throws IOException {
        try (PrintWriter out = archivo == null ? new PrintWriter(System.out) : new PrintWriter(new FileWriter(archivo))) {
            for (String linea : lineas) {
                out.println(linea);
            }
        }
    }
}
