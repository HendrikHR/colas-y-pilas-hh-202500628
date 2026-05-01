/**
 * Implementación de una Cola (FIFO) con nodos y punteros.
 * NO utiliza ninguna colección del API de Java (java.util.*).
 *
 * Principio FIFO: el primer cliente en llegar es el primero en ser atendido.
 */
public class Cola {
    private Nodo<Cliente> frente;  // Apunta al primer elemento (próximo a salir)
    private Nodo<Cliente> final_;  // Apunta al último elemento (último en llegar)
    private int tamanio;

    /**
     * Constructor: cola vacía al iniciar.
     */
    public Cola() {
        frente = null;
        final_ = null;
        tamanio = 0;
    }

    /**
     * Encola un cliente al final de la cola.
     * @param cliente Cliente a agregar
     */
    public void encolar(Cliente cliente) {
        Nodo<Cliente> nuevo = new Nodo<>(cliente);
        if (estaVacia()) {
            frente = nuevo;
            final_ = nuevo;
        } else {
            final_.siguiente = nuevo;
            final_ = nuevo;
        }
        tamanio++;
    }

    /**
     * Desencola y retorna al cliente del frente de la cola.
     * @return Cliente atendido, o null si la cola está vacía
     */
    public Cliente desencolar() {
        if (estaVacia()) {
            return null;
        }
        Cliente atendido = frente.dato;
        frente = frente.siguiente;
        if (frente == null) {
            final_ = null; // La cola quedó vacía
        }
        tamanio--;
        return atendido;
    }

    /**
     * Muestra todos los clientes en espera, en orden de llegada (frente → final).
     */
    public void mostrar() {
        if (estaVacia()) {
            System.out.println("  [La cola de espera está vacía]");
            return;
        }
        Nodo<Cliente> actual = frente;
        int posicion = 1;
        while (actual != null) {
            System.out.println("  " + posicion + ". " + actual.dato);
            actual = actual.siguiente;
            posicion++;
        }
    }

    /**
     * Verifica si la cola no contiene elementos.
     * @return true si la cola está vacía, false en caso contrario
     */
    public boolean estaVacia() {
        return frente == null;
    }

    /**
     * Retorna la cantidad de clientes en la cola.
     * @return Número de clientes en espera
     */
    public int getTamanio() {
        return tamanio;
    }
}
