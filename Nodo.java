/**
 * Clase genérica de nodo utilizada tanto por la Cola como por la Pila.
 * Contiene un dato de tipo T y una referencia al siguiente nodo.
 *
 * @param <T> Tipo de dato que almacena el nodo
 */
public class Nodo<T> {
    T dato;
    Nodo<T> siguiente;

    /**
     * Constructor del nodo.
     * @param dato Dato a almacenar en este nodo
     */
    public Nodo(T dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}
