# Simulador de Cola de Atención al Cliente

**Universidad da Vinci de Guatemala — Estructuras de Datos**  
**Catedrático:** Ing. Brandon Chitay  
**Modalidad:** Individual | **Valor:** 10 puntos

---

## Descripción

Sistema de simulación de cola bancaria que implementa **Pilas** y **Colas** desde cero con nodos y punteros en Java, sin utilizar ninguna colección del API estándar (`java.util.*`).

- **Cola (FIFO):** gestiona la fila de clientes en espera por orden de llegada.
- **Pila (LIFO):** registra el historial de clientes atendidos, permitiendo consultar el último atendido.

---

## Estructura del Repositorio

```
simulador-cola-java/
├── src/
│   ├── Cliente.java       # Clase de datos del cliente (id, nombre, servicio)
│   ├── Nodo.java          # Nodo genérico con referencia al siguiente
│   ├── Cola.java          # Implementación de Cola con nodos y punteros
│   ├── Pila.java          # Implementación de Pila con nodos y punteros
│   └── Simulador.java     # Clase principal (main + menú interactivo)
├── data/
│   └── clientes.txt       # Archivo de entrada con clientes de ejemplo
└── README.md
```

---

## Requisitos

- **Java JDK 11 o superior**
- Terminal o línea de comandos

---

## Compilación y Ejecución

### 1. Clonar el repositorio

```bash
git clone https://github.com/[tu-usuario]/simulador-cola-java.git
cd simulador-cola-java
```

### 2. Compilar los archivos Java

Desde la raíz del proyecto:

```bash
javac -d out src/*.java
```

Esto compila todos los archivos `.java` y coloca los `.class` en la carpeta `out/`.

### 3. Ejecutar el programa

```bash
java -cp out Simulador
```

> **Nota:** el programa busca el archivo `data/clientes.txt` relativo al directorio desde donde se ejecuta. Asegúrate de ejecutar el comando desde la raíz del proyecto.

---

## Formato del archivo clientes.txt

Cada línea debe seguir el formato:

```
ID,Nombre,Servicio
```

Ejemplo:

```
001,María López,Ventas
002,Juan Pérez,Soporte
```

La primera línea (`ID,Nombre,Servicio`) es reconocida como encabezado y se omite automáticamente.

---

## Opciones del Menú

| Opción | Descripción |
|--------|-------------|
| 1 | Cargar clientes desde archivo `.txt` |
| 2 | Agregar cliente manualmente a la cola |
| 3 | Atender al siguiente cliente (desencolar + push al historial) |
| 4 | Ver la cola de espera (orden de llegada) |
| 5 | Ver el historial de atenciones (más reciente primero) |
| 6 | Consultar al último cliente atendido (peek) |
| 7 | Salir del sistema |

---

## Restricción Fundamental

> ⚠️ El proyecto **no utiliza** `java.util.Stack`, `java.util.Queue`, `java.util.LinkedList` ni ninguna otra colección del API de Java. Las estructuras de datos están implementadas con **nodos y referencias propias**.

---

*"El que aprende y aprende y no practica lo que sabe, es como el que ara y ara y no siembra." — Platón*
