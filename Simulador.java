import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

/**
 * Clase principal del Simulador de Cola de Atención al Cliente.
 * Integra la Cola (espera) y la Pila (historial) con un menú interactivo en consola.
 *
 * Universidad da Vinci de Guatemala — Estructuras de Datos
 * Ing. Brandon Chitay
 */
public class Simulador {

    // Ruta por defecto del archivo de clientes
    private static final String RUTA_ARCHIVO = "data/clientes.txt";

    // Estructuras principales
    private static Cola colaEspera  = new Cola();
    private static Pila pilaHistorial = new Pila();
    private static Scanner scanner   = new Scanner(System.in);

    // ─────────────────────────────────────────────────────────────────────────
    //  PUNTO DE ENTRADA
    // ─────────────────────────────────────────────────────────────────────────

    public static void main(String[] args) {
        imprimirBienvenida();

        // Carga automática del archivo al iniciar
        cargarDesdeArchivo(RUTA_ARCHIVO, false);

        boolean ejecutando = true;
        while (ejecutando) {
            imprimirMenu();
            int opcion = leerOpcion();

            switch (opcion) {
                case 1: cargarDesdeArchivoInteractivo();    break;
                case 2: agregarClienteManual();             break;
                case 3: atenderSiguienteCliente();          break;
                case 4: verColaEspera();                    break;
                case 5: verHistorial();                     break;
                case 6: consultarUltimoAtendido();          break;
                case 7: ejecutando = false; despedida();    break;
                default:
                    System.out.println("\n  ⚠  Opción no válida. Ingrese un número del 1 al 7.\n");
            }
        }

        scanner.close();
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  OPCIONES DEL MENÚ
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Opción 1 (interactiva): pide la ruta del archivo y carga los clientes.
     */
    private static void cargarDesdeArchivoInteractivo() {
        System.out.print("\n  Ingrese la ruta del archivo (Enter para usar '" + RUTA_ARCHIVO + "'): ");
        String ruta = scanner.nextLine().trim();
        if (ruta.isEmpty()) {
            ruta = RUTA_ARCHIVO;
        }
        cargarDesdeArchivo(ruta, true);
    }

    /**
     * Lee el archivo clientes.txt y encola cada cliente encontrado.
     * Formato esperado por línea: ID,Nombre,Servicio
     *
     * @param ruta      Ruta del archivo de texto
     * @param verbose   Si true, imprime mensajes detallados al usuario
     */
    private static void cargarDesdeArchivo(String ruta, boolean verbose) {
        System.out.println("\n  Cargando clientes desde: " + ruta);
        int cargados = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;
            int numeroLinea = 0;

            while ((linea = br.readLine()) != null) {
                numeroLinea++;
                linea = linea.trim();

                // Omitir líneas vacías y la cabecera (ID,Nombre,Servicio)
                if (linea.isEmpty() || linea.equalsIgnoreCase("ID,Nombre,Servicio")) {
                    continue;
                }

                String[] partes = linea.split(",", 3);
                if (partes.length < 3) {
                    System.out.println("  ⚠  Línea " + numeroLinea + " malformada, se omite: " + linea);
                    continue;
                }

                String id      = partes[0].trim();
                String nombre  = partes[1].trim();
                String servicio = partes[2].trim();

                Cliente cliente = new Cliente(id, nombre, servicio);
                colaEspera.encolar(cliente);
                cargados++;

                if (verbose) {
                    System.out.println("  ✔ Encolado: " + cliente);
                }
            }

            System.out.println("  ─────────────────────────────────────────");
            System.out.println("  Clientes cargados exitosamente: " + cargados);
            System.out.println("  Clientes en cola ahora: " + colaEspera.getTamanio());
            System.out.println();

        } catch (IOException e) {
            System.out.println("  ✘ Error al leer el archivo: " + e.getMessage());
            System.out.println("  Verifique que el archivo existe en la ruta indicada.\n");
        }
    }

    /**
     * Opción 2: solicita datos al usuario y agrega un cliente nuevo al final de la cola.
     */
    private static void agregarClienteManual() {
        System.out.println("\n  ── Agregar Cliente Manualmente ──");

        System.out.print("  ID del cliente   : ");
        String id = scanner.nextLine().trim();

        System.out.print("  Nombre completo  : ");
        String nombre = scanner.nextLine().trim();

        System.out.print("  Servicio requerido: ");
        String servicio = scanner.nextLine().trim();

        if (id.isEmpty() || nombre.isEmpty() || servicio.isEmpty()) {
            System.out.println("  ⚠  Todos los campos son obligatorios. Cliente no agregado.\n");
            return;
        }

        Cliente cliente = new Cliente(id, nombre, servicio);
        colaEspera.encolar(cliente);
        System.out.println("  ✔ Cliente encolado exitosamente: " + cliente);
        System.out.println("  Posición en la cola: " + colaEspera.getTamanio() + "\n");
    }

    /**
     * Opción 3: desencola al primer cliente en espera y lo registra en el historial.
     */
    private static void atenderSiguienteCliente() {
        System.out.println("\n  ── Atender Siguiente Cliente ──");

        if (colaEspera.estaVacia()) {
            System.out.println("  ⚠  No hay clientes en espera. La cola está vacía.\n");
            return;
        }

        Cliente atendido = colaEspera.desencolar();
        pilaHistorial.push(atendido);

        System.out.println("  ✔ Cliente atendido: " + atendido);
        System.out.println("  Registrado en el historial.");
        System.out.println("  Clientes restantes en cola: " + colaEspera.getTamanio() + "\n");
    }

    /**
     * Opción 4: muestra todos los clientes actualmente en espera.
     */
    private static void verColaEspera() {
        System.out.println("\n  ── Cola de Espera (" + colaEspera.getTamanio() + " cliente(s)) ──");
        colaEspera.mostrar();
        System.out.println();
    }

    /**
     * Opción 5: muestra el historial completo de atenciones (más reciente primero).
     */
    private static void verHistorial() {
        System.out.println("\n  ── Historial de Atenciones (" + pilaHistorial.getTamanio() + " registro(s)) ──");
        pilaHistorial.mostrar();
        System.out.println();
    }

    /**
     * Opción 6: consulta al último cliente atendido (peek) sin eliminarlo del historial.
     */
    private static void consultarUltimoAtendido() {
        System.out.println("\n  ── Último Cliente Atendido ──");

        if (pilaHistorial.estaVacia()) {
            System.out.println("  ⚠  El historial está vacío. Aún no se ha atendido a ningún cliente.\n");
            return;
        }

        Cliente ultimo = pilaHistorial.peek();
        System.out.println("  " + ultimo);
        System.out.println("  (El cliente permanece en el historial)\n");
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  UTILIDADES DE CONSOLA
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * Imprime el menú principal del sistema.
     */
    private static void imprimirMenu() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║      SIMULADOR DE COLA - ATENCIÓN AL CLIENTE ║");
        System.out.println("╠══════════════════════════════════════════════╣");
        System.out.println("║  1. Cargar clientes desde archivo            ║");
        System.out.println("║  2. Agregar cliente manualmente              ║");
        System.out.println("║  3. Atender siguiente cliente                ║");
        System.out.println("║  4. Ver cola de espera                       ║");
        System.out.println("║  5. Ver historial de atenciones              ║");
        System.out.println("║  6. Consultar último atendido                ║");
        System.out.println("║  7. Salir                                    ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.print("  Seleccione una opción: ");
    }

    /**
     * Lee y valida la opción ingresada por el usuario.
     * @return Número de opción, o -1 si no es válido
     */
    private static int leerOpcion() {
        try {
            String entrada = scanner.nextLine().trim();
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Imprime el mensaje de bienvenida al iniciar el sistema.
     */
    private static void imprimirBienvenida() {
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║   Universidad da Vinci de Guatemala          ║");
        System.out.println("║   Estructuras de Datos — Ing. Brandon Chitay ║");
        System.out.println("║   Simulador de Cola de Atención al Cliente   ║");
        System.out.println("╚══════════════════════════════════════════════╝");
        System.out.println();
    }

    /**
     * Imprime el mensaje de despedida al cerrar el sistema.
     */
    private static void despedida() {
        System.out.println("\n  Cerrando el sistema...");
        System.out.println("  Clientes atendidos en esta sesión: " + pilaHistorial.getTamanio());
        System.out.println("  Clientes que quedaron en espera  : " + colaEspera.getTamanio());
        System.out.println("\n  ¡Hasta luego!\n");
    }
}
