package mx.unam.ciencias.edd.proyecto1;
import mx.unam.ciencias.edd.Lista;
import java.util.Comparator;


public class Ordenamiento {
    public static Lista<String> ordenaLineas(Lista<String> lineas, boolean reversa) {
	Comparator<String> comparador = (linea1, linea2) -> {
	    String n1 = Normalizador.normalizaLinea(linea1);
	    String n2 = Normalizador.normalizaLinea(linea2);
	    return n1.compareTo(n2);
	};
	Lista<String> ordenadas = lineas.mergeSort(comparador); // Si se pasa la bandera 'reversa', invertimos la lista
	if (reversa) {
	    ordenadas = ordenadas.reversa();
	}
	return ordenadas;
    } 
}
