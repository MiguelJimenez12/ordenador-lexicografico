package mx.unam.ciencias.edd.proyecto1;
import java.text.Normalizer;

public class Normalizador {

    /**
     * Normaliza una línea para su comparación, siguiendo reglas similares a las de `sort` en Unix.
     * - Las líneas vacías se consideran primero.
     * - Convierte texto a minúsculas.
     * - Remueve acentos y caracteres diacríticos.
     * - Ignora caracteres no alfabéticos para la comparación (pero los preserva para la impresión).
     * 
     * @param linea La línea de texto a normalizar.
     * @return La línea normalizada.
     */
    public static String normalizaLinea(String linea) {
        if (linea == null || linea.isEmpty()) {
            return ""; // Línea vacía
        }
        
        // Normalizar a NFD para separar caracteres base de diacríticos
        String normalizada = Normalizer.normalize(linea, Normalizer.Form.NFD);
        
        // Convertir a minúsculas y eliminar diacríticos (acentos, diéresis, etc.)
        normalizada = normalizada.toLowerCase()
                                 .replaceAll("\\p{M}", ""); // Elimina diacríticos
        
        // Eliminar cualquier carácter que no sea una letra (alfabético)
        normalizada = normalizada.replaceAll("[^\\p{L}]", "");
        
        return normalizada;
    }
}

