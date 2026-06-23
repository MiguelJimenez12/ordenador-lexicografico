package mx.unam.ciencias.edd.proyecto1;
import mx.unam.ciencias.edd.Lista;
import java.io.IOException;

public class Proyecto1 {
    public static void main(String[] args) {
        boolean reversa = false;
        String archivoSalida = null;
        Lista<String> archivosEntrada = new Lista<>();

        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "-r":
                    reversa = true;
                    break;
                case "-o":
                    if (i + 1 < args.length) {
                        archivoSalida = args[++i];
                    }
                    break;
                default:
                    archivosEntrada.agregaFinal(args[i]);
                    break;
            }
        }

        try {
            String[] archivos = archivosEntrada.aArray(new String[archivosEntrada.getLongitud()]);
	    Lista<String> lineas;
	    if (archivos.length == 0){
		lineas = LectorArchivos.leeDesdeEntradaEstandar();
	    } else {
		lineas = LectorArchivos.leeLineas(archivos);
	    }

            Lista<String> listaLineas = new Lista<>();
            for (String linea : lineas) {
                listaLineas.agregaFinal(linea);
            }

            Lista<String> lineasOrdenadas = Ordenamiento.ordenaLineas(listaLineas, reversa);
            Lista<String> salida = new Lista<>();
            for (String linea : lineasOrdenadas) {
                salida.agregaFinal(linea);
            }

            Salida.imprime(salida, archivoSalida);
        } catch (IOException e) {
            System.err.println("Error leyendo archivos: " + e.getMessage());
        }
    }
}
