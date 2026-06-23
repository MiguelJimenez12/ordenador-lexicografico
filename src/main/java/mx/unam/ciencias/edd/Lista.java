package mx.unam.ciencias.edd;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * <p>Clase para listas genéricas doblemente ligadas.</p>
 *
 * <p>Las listas nos permiten agregar elementos al inicio o final de la lista,
 * eliminar elementos de la lista, comprobar si un elemento está o no en la
 * lista, y otras operaciones básicas.</p>
 *
 * <p>Las listas implementan la interfaz {@link Iterable}, y por lo tanto se
 * pueden recorrer usando la estructura de control <em>for-each</em>. Las listas
 * no aceptan a <code>null</code> como elemento.</p>
 *
 * @param <T> El tipo de los elementos de la lista.
 */
public class Lista<T> implements Iterable<T> {

    /* Clase interna privada para nodos. */
    private class Nodo {
        /* El elemento del nodo. */
        private T elemento;
        /* El nodo anterior. */
        private Nodo anterior;
        /* El nodo siguiente. */
        private Nodo siguiente;

        /* Construye un nodo con un elemento. */
        private Nodo(T elemento) {
	    this.elemento = elemento;
        }
    }

    /* Clase interna privada para iteradores. */
    private class Iterador implements IteradorLista<T> {
        /* El nodo anterior. */
        private Nodo anterior;
        /* El nodo siguiente. */
        private Nodo siguiente;

	/* Construye un nuevo iterador. */
        private Iterador() {
            siguiente = cabeza;
        }

        /* Nos dice si hay un elemento siguiente. */
        @Override public boolean hasNext() {
	    return siguiente != null;
        }

        /* Nos da el elemento siguiente. */
        @Override public T next() {
	    if (siguiente == null)
		throw new NoSuchElementException();
	    anterior = siguiente;
	    siguiente = siguiente.siguiente;
	    return anterior.elemento;
        }

        /* Nos dice si hay un elemento anterior. */
        @Override public boolean hasPrevious() {
            return anterior != null;
        }

        /* Nos da el elemento anterior. */
        @Override public T previous() {
            if (anterior == null)
		throw new NoSuchElementException();
	    siguiente = anterior;
	    anterior = anterior.anterior;
	    return siguiente.elemento;
        }

        /* Mueve el iterador al inicio de la lista. */
        @Override public void start() {
            anterior = null;
	    siguiente = cabeza;
        }

        /* Mueve el iterador al final de la lista. */
        @Override public void end() {
	    siguiente = null;
	    anterior = rabo;
        }
    }

    /* Primer elemento de la lista. */
    private Nodo cabeza;
    /* Último elemento de la lista. */
    private Nodo rabo;
    /* Número de elementos en la lista. */
    private int longitud;

    /**
     * Regresa la longitud de la lista.
     * @return la longitud de la lista, el número de elementos que contiene.
     */
    public int getLongitud() {
        return longitud;
    }

    /**
     * Nos dice si la lista es vacía.
     * @return <code>true</code> si la lista es vacía, <code>false</code> en
     *         otro caso.
     */
    public boolean esVacia() {
        int longi = this.getLongitud();
	if (longi <= 0){
	    return true;
	} else {
	    return false;
	}
    }

    /**
     * Agrega un elemento al final de la lista. Si la lista no tiene elementos,
     * el elemento a agregar será el primero y último.
     * @param elemento el elemento a agregar.
     * @throws IllegalArgumentException si <code>elemento</code> es
     *         <code>null</code>.
     */
    public void agregaFinal(T elemento) {
	Nodo e1 = new Nodo(elemento);
	Nodo penultimo = null;
	if (elemento == null){
	    throw new IllegalArgumentException();
	}
	
	if (cabeza == null){
	    
	    cabeza = e1;
	    rabo = e1;
	} else {
	    
	    penultimo = rabo;
	    rabo = e1;
	    rabo.anterior = penultimo;
	    penultimo.siguiente = rabo;
        }
	longitud++;
    }

    /**
     * Agrega un elemento al inicio de la lista. Si la lista no tiene elementos,
     * el elemento a agregar será el primero y último.
     * @param elemento el elemento a agregar.
     * @throws IllegalArgumentException si <code>elemento</code> es
     *         <code>null</code>.
     */
    public void agregaInicio(T elemento) {
	if (elemento == null){
	    throw new IllegalArgumentException();
	}
	Nodo e1 = new Nodo(elemento);
	Nodo segundo = null;
	if (cabeza == null){
	    cabeza = e1;
	    rabo   = e1;
	} else {
	    segundo = cabeza;
	    cabeza = e1;
	    segundo.anterior = e1;
	    cabeza.siguiente = segundo;
	}
	longitud++;
    }

    /**
     * Inserta un elemento en un índice explícito.
     *
     * Si el índice es menor o igual que cero, el elemento se agrega al inicio
     * de la lista. Si el índice es mayor o igual que el número de elementos en
     * la lista, el elemento se agrega al fina de la misma. En otro caso,
     * después de mandar llamar el método, el elemento tendrá el índice que se
     * especifica en la lista.
     * @param i el índice dónde insertar el elemento. Si es menor que 0 el
     *          elemento se agrega al inicio de la lista, y si es mayor o igual
     *          que el número de elementos en la lista se agrega al final.
     * @param elemento el elemento a insertar.
     * @throws IllegalArgumentException si <code>elemento</code> es
     *         <code>null</code>.
     */
    public void inserta(int i, T elemento) {
         if (elemento == null){
	     throw new IllegalArgumentException();
	 }    
	 if (i <= 0){
	    this.agregaInicio(elemento);
	    return;
	 }
	 if (longitud <= i){
	     this.agregaFinal(elemento);
	 } else {
	     
	    Nodo actual = buscaNodo(get(i));
	    Nodo nuevo = new Nodo(elemento);
	    
	    actual.anterior.siguiente = nuevo;
	    nuevo.anterior = actual.anterior;
	    actual.anterior = nuevo;
	    nuevo.siguiente = actual;
	    longitud++;
	 }
    }

    /**
     * Elimina un elemento de la lista. Si el elemento no está contenido en la
     * lista, el método no la modifica.
     * @param elemento el elemento a eliminar.
     */
    public void elimina(T elemento) {
	if (elemento == null) {
	    return;
	}
	
	Nodo actual = cabeza;
	while (actual != null) {
	    if (actual.elemento.equals(elemento)) {
		if (actual == cabeza) {
		    eliminaPrimero();
		} else {
		    actual.anterior.siguiente = actual.siguiente;
		    if (actual.siguiente != null) {
			actual.siguiente.anterior = actual.anterior;
		    } else {
			rabo = actual.anterior;
		    }
		    longitud--;
		}
		return;
	    }
	    actual = actual.siguiente;
	}
    }

    /**
     * Elimina el primer elemento de la lista y lo regresa.
     * @return el primer elemento de la lista antes de eliminarlo.
     * @throws NoSuchElementException si la lista es vacía.
     */
    public T eliminaPrimero() {
	if(esVacia()){
	    throw new NoSuchElementException();
	}
	Nodo eliminado = cabeza;
	if(longitud == 1) limpia();
	else{
	    cabeza = cabeza.siguiente;
	    cabeza.anterior = null;
	    longitud--;
	}
	return eliminado.elemento;
    }

    /**
     * Elimina el último elemento de la lista y lo regresa.
     * @return el último elemento de la lista antes de eliminarlo.
     * @throws NoSuchElementException si la lista es vacía.
     */
    public T eliminaUltimo() {
        if(esVacia()){
	    throw new NoSuchElementException();
	}
	Nodo eliminado = rabo;
	if(longitud == 1) limpia();
	else{
	    rabo = rabo.anterior;
	    rabo.siguiente = null;
	    longitud--;
	}
	return eliminado.elemento;
    }

    /**
     * Nos dice si un elemento está en la lista.
     * @param elemento el elemento que queremos saber si está en la lista.
     * @return <code>true</code> si <code>elemento</code> está en la lista,
     *         <code>false</code> en otro caso.
     */
    public boolean contiene(T elemento) {
	return buscaNodo(elemento) != null;
    }

    private Nodo buscaNodo(T elemento){
	Nodo n = cabeza;
	while (n != null){
	    if (n.elemento.equals(elemento)){
		return n;
	    } else {
		n = n.siguiente;
	    }
	}    
	return n;
    }

    /**
     * Regresa la reversa de la lista.
     * @return una nueva lista que es la reversa la que manda llamar el método.
     */
    public Lista<T> reversa() {
	Lista<T> listaInvertida = new Lista<>();  // Nueva lista para los elementos en orden invertido
	Nodo nodo = cabeza;  // Empezamos desde la cabeza de la lista original
	
    while (nodo != null) {
        listaInvertida.agregaInicio(nodo.elemento);  // Agregamos cada elemento al inicio de la nueva lista
        nodo = nodo.siguiente;  // Avanzamos al siguiente nodo en la lista original
    }

    return listaInvertida;  // Retornamos la lista invertida
    }
	/*        Nodo n = cabeza;
		  Lista<T> lista = new Lista<T>();
	while (n != null){
	    lista.agregaInicio(n.elemento);
	    n = n.siguiente;
	}
	return lista;
	}*/
    public T[] aArray(T[] array) {
	 int n = getLongitud();
	 Nodo nodo = cabeza;
	 for (int i = 0; i < n; i++) {
	     array[i] = nodo.elemento;
	     nodo = nodo.siguiente;
	 }
	 return array;
    }
    
    /**
     * Regresa una copia de la lista. La copia tiene los mismos elementos que la
     * lista que manda llamar el método, en el mismo orden.
     * @return una copiad de la lista.
     */
    
    public Lista<T> copia() {
        Nodo n = cabeza;
	Lista<T> lista = new Lista<T>();
	while (n != null){
	    lista.agregaFinal(n.elemento); 
	    n = n.siguiente;
	    
	}
	return lista;
    }

    /**
     * Limpia la lista de elementos, dejándola vacía.
     */
    public void limpia() {
        cabeza = null;
	rabo = null;
	longitud = 0;
    }

    /**
     * Regresa el primer elemento de la lista.
     * @return el primer elemento de la lista.
     * @throws NoSuchElementException si la lista es vacía.
     */
    public T getPrimero() {
        if (esVacia()){
	    throw new NoSuchElementException();
	}
	return this.cabeza.elemento;
    }

    /**
     * Regresa el último elemento de la lista.
     * @return el primer elemento de la lista.
     * @throws NoSuchElementException si la lista es vacía.
     */
    public T getUltimo() {
        if (esVacia()){
	    throw new NoSuchElementException();
	}
	return this.rabo.elemento;
    }

    /**
     * Regresa el <em>i</em>-ésimo elemento de la lista.
     * @param i el índice del elemento que queremos.
     * @return el <em>i</em>-ésimo elemento de la lista.
     * @throws ExcepcionIndiceInvalido si <em>i</em> es menor que cero o mayor o
     *         igual que el número de elementos en la lista.
     */
    public T get(int i) {
        if (i < 0 || i >= longitud) {
	    throw new ExcepcionIndiceInvalido();
	}
	
	Nodo actual = cabeza;
	int indice = 0;
	
	while (indice < i) {
	    actual = actual.siguiente;
	    indice++;
	}
	
	return actual.elemento;
    }

    /**
     * Regresa el índice del elemento recibido en la lista.
     * @param elemento el elemento del que se busca el índice.
     * @return el índice del elemento recibido en la lista, o -1 si el elemento
     *         no está contenido en la lista.
     */
    public int indiceDe(T elemento) {
	Nodo n = cabeza;
	int indice = 0;
	
	while (n != null) {
	    if (n.elemento.equals(elemento)) {
		return indice;
	    }
	    n = n.siguiente;
	    indice++;
	}
	return -1;
    }

    /**
     * Regresa una representación en cadena de la lista.
     * @return una representación en cadena de la lista.
     */
    @Override public String toString() {
	if (esVacia()) {
	    return "[]";
	}
	
	String resultado = "[";
	Nodo actual = cabeza;
	while (actual != null) {
	    resultado += actual.elemento;
	    if (actual.siguiente != null) {
		resultado += ", ";
	    }
	    actual = actual.siguiente;
	}
	resultado += "]";
	return resultado;
    }

    /**
     * Nos dice si la lista es igual al objeto recibido.
     * @param objeto el objeto con el que hay que comparar.
     * @return <code>true</code> si la lista es igual al objeto recibido;
     *         <code>false</code> en otro caso.
     */
    @Override public boolean equals(Object objeto) {
        if (objeto == null || getClass() != objeto.getClass())
            return false;
        @SuppressWarnings("unchecked") Lista<T> lista = (Lista<T>)objeto;
        if (lista == null){
	    return false;
	}
        if (lista.getLongitud() != longitud){
	    return false;
	}
	
	Nodo n1 = cabeza;
	Nodo n2 = lista.cabeza;
	
	while (n1 != null && n2 != null) {
	    if (!n1.elemento.equals(n2.elemento)){
		return false;
	    }
	    n1 = n1.siguiente;
	    n2 = n2.siguiente;
	    
	}
	
	return true;
    }

    /**
     * Regresa un iterador para recorrer la lista en una dirección.
     * @return un iterador para recorrer la lista en una dirección.
     */
    @Override public Iterator<T> iterator() {
        return new Iterador();
    }

    /**
     * Regresa un iterador para recorrer la lista en ambas direcciones.
     * @return un iterador para recorrer la lista en ambas direcciones.
     */
    public IteradorLista<T> iteradorLista() {
        return new Iterador();
    }

    /**
     * Regresa una copia de la lista, pero ordenada. Para poder hacer el
     * ordenamiento, el método necesita una instancia de {@link Comparator} para
     * poder comparar los elementos de la lista.
     * @param comparador el comparador que la lista usará para hacer el
     *                   ordenamiento.
     * @return una copia de la lista, pero ordenada.
     */

    public Lista<T> mergeSort(Comparator<T> comparador) {
        return mergeSort(this, comparador);
    }

    private Lista<T> mergeSort(Lista<T> lista, Comparator<T> comparador) {
	if (lista.longitud < 2)
	    return lista.copia();
	int mitad = lista.longitud / 2;
	Lista <T> subl1 = new Lista <>();
	Lista <T> subl2 = new Lista <>();
	Nodo aux = lista.cabeza;
	for (int i = 0; i < lista.longitud; i++) {
	    if (i < mitad)
		subl1.agregaFinal(aux.elemento);
	    else
		subl2.agregaFinal(aux.elemento);
	    aux = aux.siguiente;
	}
	subl1 = mergeSort(subl1, comparador);
	subl2 = mergeSort(subl2, comparador);
	return mezcla(subl1, subl2, comparador);
    }

    private Lista<T>
	mezcla(Lista<T> lista1, Lista<T> lista2, Comparator<T> comparador) {
	Lista<T> ordenada = new Lista<>();
	Nodo nodo1 = lista1.cabeza;
	Nodo nodo2 = lista2.cabeza;
	while(nodo1 != null && nodo2 != null){
	    if (comparador.compare(nodo1.elemento, nodo2.elemento) <= 0){
		ordenada.agregaFinal(nodo1.elemento);
		nodo1 = nodo1.siguiente;
	    }else{
		ordenada.agregaFinal(nodo2.elemento);
		nodo2 = nodo2.siguiente;
	    }
	}
	while (nodo1 != null){
	    ordenada.agregaFinal(nodo1.elemento);
	    nodo1 = nodo1.siguiente;
	}
	while (nodo2 != null){
	    ordenada.agregaFinal(nodo2.elemento);
	    nodo2 = nodo2.siguiente;
	}
	return ordenada;
    }
    
    public static <T extends Comparable<T>>
    Lista<T> mergeSort(Lista<T> lista) {
        return lista.mergeSort((a, b) -> a.compareTo(b));
    }
    
    /**
     * Busca un elemento en la lista ordenada, usando el comparador recibido. El
     * método supone que la lista está ordenada usando el mismo comparador.
     * @param elemento el elemento a buscar.
     * @param comparador el comparador con el que la lista está ordenada.
     * @return <code>true</code> si el elemento está contenido en la lista,
     *         <code>false</code> en otro caso.
     */
    public boolean busquedaLineal(T elemento, Comparator<T> comparador) {
	Nodo aux = cabeza;
	while (aux != null) {
	    if (comparador.compare(aux.elemento, elemento) == 0)
		return true;
	    aux = aux.siguiente;
	}
	return false;
    }

    /**
     * Busca un elemento en una lista ordenada. La lista recibida tiene que
     * contener nada más elementos que implementan la interfaz {@link
     * Comparable}, y se da por hecho que está ordenada.
     * @param <T> tipo del que puede ser la lista.
     * @param lista la lista donde se buscará.
     * @param elemento el elemento a buscar.
     * @return <code>true</code> si el elemento está contenido en la lista,
     *         <code>false</code> en otro caso.
     */
    public static <T extends Comparable<T>>
    boolean busquedaLineal(Lista<T> lista, T elemento) {
        return lista.busquedaLineal(elemento, (a, b) -> a.compareTo(b));
    }
}

