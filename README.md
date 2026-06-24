# Ordenador Lexicográfico

El objetivo de este proyecto es implementar una versión simplificada del comando `sort` de Unix utilizando las estructuras de datos desarrolladas durante el curso y respetando las especificaciones establecidas por la asignatura.

## Descripción

El programa recibe líneas de texto desde uno o varios archivos, o bien desde la entrada estándar, y las ordena lexicográficamente.

Para realizar las comparaciones, las cadenas son normalizadas de manera que:

* No se distingue entre mayúsculas y minúsculas.
* Se ignoran acentos y signos diacríticos.
* Se ignoran caracteres que no pertenecen al alfabeto.

La normalización se utiliza únicamente para comparar cadenas; la salida conserva exactamente el texto original proporcionado por el usuario.

## Funcionalidades

* Lectura de uno o varios archivos de texto.
* Lectura desde la entrada estándar.
* Ordenamiento lexicográfico de líneas.
* Comparación insensible a mayúsculas y acentos.
* Ordenamiento inverso mediante la bandera `-r`.
* Escritura de resultados en un archivo mediante la bandera `-o`.

## Estructura del Proyecto

| Clase                          | Descripción                                         |
| ------------------------------ | --------------------------------------------------- |
| `Proyecto1.java`               | Punto de entrada principal del programa.            |
| `LectorArchivos.java`          | Lectura de archivos y entrada estándar.             |
| `Normalizador.java`            | Normalización de cadenas para comparación.          |
| `Ordenamiento.java`            | Implementación del algoritmo de ordenamiento.       |
| `Salida.java`                  | Manejo de la salida estándar y archivos.            |
| `Lista.java`                   | Implementación de listas utilizada por el proyecto. |
| `IteradorLista.java`           | Iterador para recorrer listas.                      |
| `ExcepcionIndiceInvalido.java` | Excepción utilizada por la estructura de datos.     |

## Uso

### Ordenar un archivo

```bash
java mx.unam.ciencias.edd.proyecto1.Proyecto1 archivo.txt
```

### Ordenar varios archivos

```bash
java mx.unam.ciencias.edd.proyecto1.Proyecto1 archivo1.txt archivo2.txt
```

### Ordenamiento inverso

```bash
java mx.unam.ciencias.edd.proyecto1.Proyecto1 -r archivo.txt
```

### Guardar la salida en un archivo

```bash
java mx.unam.ciencias.edd.proyecto1.Proyecto1 -o salida.txt archivo.txt
```

## Ejemplo

### Entrada

```text
árbol
Casa
avión
perro
```

### Salida

```text
árbol
avión
Casa
perro
```

En este ejemplo, las comparaciones ignoran diferencias de mayúsculas y acentos, pero la salida conserva el formato original de cada línea.

## Créditos

La especificación de este proyecto fue proporcionada por el profesor **Canek Peláez Valdés** dentro de la materia **Estructuras de Datos** de la Facultad de Ciencias de la UNAM.

La implementación del código fue realizada por **Miguel Ángel Jiménez Ramírez**.
