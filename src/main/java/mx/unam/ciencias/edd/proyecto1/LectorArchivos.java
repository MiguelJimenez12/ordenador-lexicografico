package mx.unam.ciencias.edd.proyecto1;
import mx.unam.ciencias.edd.Lista;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LectorArchivos {

    public static Lista<String> leeLineas(String[] archivos) throws IOException {
        Lista<String> lineas = new Lista<>();
        for (String archivo : archivos) {
            try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    lineas.agregaFinal(linea);
                }
            }
        }
        return lineas;
    }

    public static Lista<String> leeDesdeEntradaEstandar() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	Lista<String> lineas = new Lista<>();
        String linea;
        while ((linea = br.readLine()) != null) {
            lineas.agregaFinal(linea);
        }
        return lineas;
    }
}
