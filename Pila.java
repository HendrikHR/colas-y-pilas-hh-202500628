/**
 * Implementación de una Pila (LIFO) con nodos y punteros.
 * NO utiliza ninguna colección del API de Java (java.util.*).
 *
 * Principio LIFO: el último cliente atendido es el primero en consultarse (historial).
 */
public class Pila {
    private Nodo<Cliente> tope;  // Apunta al elemento más reciente
    private int tamanio;

    /**
     * Constructor: pila vacía al iniciar.
     */
    public Pila() {
        tope = null;
        tamanio = 0;
    }

    /**
     * Agrega un cliente al tope de la pila (push).
     * @param cliente Cliente a registrar en el historial
     */
    public void push(Cliente cliente) {
        Nodo<Cliente> nuevo = new Nodo<>(cliente);
        nuevo.siguiente = tope;
        tope = nuevo;
        tamanio++;
    }

    /**
     * Elimina y retorna al cliente del tope (pop).
     * @return Cliente más recientemente atendido, o null si la pila está vacía
     */
    public Cliente pop() {
        if (estaVacia()) {
            return null;
        }
        Cliente reciente = tope.dato;
        tope = tope.siguiente;
        tamanio--;
        return reciente;
    }

    /**
     * Consulta al cliente del tope SIN eliminarlo (peek).
     * @return Cliente más recientemente atendido, o null si la pila está vacía
     */
    public Cliente peek() {
        if (estaVacia()) {
            return null;
        }
        return tope.dato;
    }

    /**
     * Muestra todo el historial de atenciones, del más reciente al más antiguo.
     */
    public void mostrar() {
        if (estaVacia()) {
            System.out.println("  [El historial de atenciones está vacío]");
            return;
        }
        Nodo<Cliente> actual = tope;
        int posicion = 1;
        while (actual != null) {
            System.out.println("  " + posicion + ". " + actual.dato);
            actual = actual.siguiente;
            posicion++;
        }
    }

    /**
     * Verifica si la pila no contiene elementos.
     * @return true si la pila está vacía, false en caso contrario
     */
    public boolean estaVacia() {
        return tope == null;
    }

    /**
     * Retorna la cantidad de clientes en el historial.
     * @return Número de clientes atendidos registrados
     */
    public int getTamanio() {
        return tamanio;
    }
}
