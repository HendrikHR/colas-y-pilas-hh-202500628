/**
 * Clase que representa a un cliente del sistema de atención.
 * Contiene los datos básicos: ID, nombre y servicio solicitado.
 */
public class Cliente {
    private String id;
    private String nombre;
    private String servicio;

    /**
     * Constructor principal del cliente.
     * @param id       Identificador único del cliente
     * @param nombre   Nombre completo del cliente
     * @param servicio Servicio que requiere el cliente
     */
    public Cliente(String id, String nombre, String servicio) {
        this.id = id;
        this.nombre = nombre;
        this.servicio = servicio;
    }

    // Getters
    public String getId()       { return id; }
    public String getNombre()   { return nombre; }
    public String getServicio() { return servicio; }

    /**
     * Representación textual del cliente para mostrar en consola.
     */
    @Override
    public String toString() {
        return "[" + id + "] " + nombre + " — Servicio: " + servicio;
    }
}
