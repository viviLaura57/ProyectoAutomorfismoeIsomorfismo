import java.util.Scanner;

/**
 * Clase responsable de la lectura e ingreso de grafos desde la consola.
 */
public class LectorGrafo {

    private Scanner scanner;

    /**
     * Constructor que inicializa el lector con un Scanner dado.
     * @param scanner el objeto Scanner para leer entrada del usuario
     */
    public LectorGrafo(Scanner scanner) {
        this.scanner = scanner;
    }

    /**
     * Lee un grafo completo desde la entrada del usuario.
     * Solicita el número de vértices y luego las aristas.
     * @param nombre el nombre que se asignará al grafo
     * @return el Grafo construido con los datos ingresados
     */
    public Grafo leerGrafo(String nombre) {
        System.out.println("\n=== Ingreso de " + nombre + " ===");
        int numVertices = leerEnteroPositivo("Ingrese el número de vértices: ");
        Grafo grafo = new Grafo(numVertices, nombre);
        int numAristas = leerEnteroPositivo("Ingrese el número de aristas: ");
        System.out.println("Ingrese cada arista como par de vértices (índices del 0 al " + (numVertices - 1) + "):");
        int aristasIngresadas = 0;
        while (aristasIngresadas < numAristas) {
            System.out.print("  Arista " + (aristasIngresadas + 1) + " - vértice origen: ");
            int u = leerVerticeValido(numVertices);
            System.out.print("  Arista " + (aristasIngresadas + 1) + " - vértice destino: ");
            int v = leerVerticeValido(numVertices);
            if (u != v) {
                grafo.agregarArista(u, v);
                aristasIngresadas++;
            } else {
                System.out.println("  [!] No se permiten lazos (u == v). Intente nuevamente.");
            }
        }
        return grafo;
    }

    /**
     * Lee un entero positivo desde la entrada, repitiendo la solicitud si el valor es inválido.
     * @param mensaje mensaje a mostrar al usuario
     * @return el entero positivo ingresado
     */
    private int leerEnteroPositivo(String mensaje) {
        int valor = -1;
        while (valor <= 0) {
            System.out.print(mensaje);
            if (scanner.hasNextInt()) {
                valor = scanner.nextInt();
                if (valor <= 0) {
                    System.out.println("  [!] El valor debe ser mayor que 0.");
                }
            } else {
                System.out.println("  [!] Entrada inválida. Ingrese un número entero.");
                scanner.next();
            }
        }
        return valor;
    }

    /**
     * Lee un índice de vértice válido (entre 0 y numVertices-1).
     * @param numVertices límite superior exclusivo para el índice
     * @return el índice de vértice válido ingresado
     */
    private int leerVerticeValido(int numVertices) {
        int vertice = -1;
        while (vertice < 0 || vertice >= numVertices) {
            if (scanner.hasNextInt()) {
                vertice = scanner.nextInt();
                if (vertice < 0 || vertice >= numVertices) {
                    System.out.print("  [!] Vértice fuera de rango. Ingrese un valor entre 0 y " + (numVertices - 1) + ": ");
                }
            } else {
                System.out.print("  [!] Entrada inválida. Ingrese un número entero: ");
                scanner.next();
            }
        }
        return vertice;
    }
}
