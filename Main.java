import java.util.Scanner;

/**
 * Dado un grafo verificar si es automorfo, sino dado un segundo grafo verificar si son isomorfos.
 * -> Indicar funcion de mapeo
 */
public class Main {
    
    /**
     * Punto de entrada del programa.
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LectorGrafo lector = new LectorGrafo(scanner);
        AnalizadorGrafo analizador = new AnalizadorGrafo();

        mostrarBienvenida();

        // --- Paso 1: Leer y analizar el primer grafo ---
        Grafo grafo1 = lector.leerGrafo("Grafo G1");
        boolean esAutomorfo = analizador.analizarAutomorfismo(grafo1);

        // --- Paso 2: Si no es automorfo, leer el segundo grafo y verificar isomorfismo ---
        if (!esAutomorfo) {
            System.out.println("\nComo el Grafo G1 no es automorfo, se procederá a ingresar un segundo grafo.");
            System.out.println("Se verificará si G1 y G2 son isomorfos entre sí.");
            Grafo grafo2 = lector.leerGrafo("Grafo G2");
            analizador.analizarIsomorfismo(grafo1, grafo2);
        }

        System.out.println("\n=== Programa finalizado ===");
        scanner.close();
    }

    /**
     * Muestra el mensaje de bienvenida y las instrucciones generales del programa.
     */
    private static void mostrarBienvenida() {
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║     ANÁLISIS DE AUTOMORFISMO E ISOMORFISMO DE GRAFOS ║");
        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.println("║  1. Se ingresa un grafo G1.                          ║");
        System.out.println("║  2. Se verifica si G1 es automorfo.                  ║");
        System.out.println("║  3. Si NO lo es, se ingresa G2 y se verifica         ║");
        System.out.println("║     si G1 y G2 son isomorfos.                        ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("NOTA: Los vértices se numeran desde 0.");
        System.out.println("      El grafo es NO DIRIGIDO (las aristas son bidireccionales).");
    }
}
