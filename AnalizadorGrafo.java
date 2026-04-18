/**
 * Clase encargada de analizar grafos para determinar automorfismo e isomorfismo.
 * Actúa como coordinador entre los grafos y la lógica de análisis.
 */
public class AnalizadorGrafo {

    /**
     * Analiza un único grafo y determina si es automorfo.
     * Si lo es, muestra también la función de mapeo (automorfismo encontrado).
     * @param grafo el grafo a analizar
     * @return true si el grafo es automorfo
     */
    public boolean analizarAutomorfismo(Grafo grafo) {
        System.out.println("\n--- Análisis de automorfismo ---");
        System.out.println(grafo);
        boolean esAutomorfo = grafo.esAutomorfo();
        if (esAutomorfo) {
            System.out.println("[SI] El grafo \"" + grafo.getNombre() + "\" ES AUTOMORFO.");
            System.out.println("  Existe al menos un automorfismo no trivial que preserva su estructura.");
            System.out.println("  Función de mapeo encontrada:");
            System.out.println("  " + formatearMapeoAutomorfismo(grafo.obtenerUltimoMapeo()));
        } else {
            System.out.println("[NO] El grafo \"" + grafo.getNombre() + "\" NO ES AUTOMORFO.");
            System.out.println("  No existe ningún automorfismo no trivial.");
        }
        return esAutomorfo;
    }

    /**
     * Analiza dos grafos y determina si son isomorfos entre sí.
     * Si lo son, muestra también la función de mapeo (biyección encontrada).
     * @param g1 el primer grafo
     * @param g2 el segundo grafo
     * @return true si los grafos son isomorfos
     */
    public boolean analizarIsomorfismo(Grafo g1, Grafo g2) {
        System.out.println("\n--- Análisis de isomorfismo ---");
        System.out.println(g2);
        boolean condicionesOk = g1.cumpleCondicionesNecesarias(g2);
        boolean sonIsomorfos = false;
        if (!condicionesOk) {
            System.out.println("[NO] Los grafos NO cumplen las condiciones necesarias para ser isomorfos:");
            mostrarDiferenciaCondiciones(g1, g2);
        } else {
            System.out.println("  Los grafos cumplen las condiciones necesarias. Verificando isomorfismo...");
            sonIsomorfos = g1.esIsomorfoA(g2);
            if (sonIsomorfos) {
                System.out.println("[SI] Los grafos \"" + g1.getNombre() + "\" y \"" + g2.getNombre() + "\" SON ISOMORFOS.");
                System.out.println("  Existe una biyección que preserva la estructura de adyacencia.");
                System.out.println("  Función de mapeo encontrada (vértices de G1 -> vértices de G2):");
                System.out.println("  " + formatearMapeoIsomorfismo(g1.obtenerUltimoMapeo()));
            } else {
                System.out.println("[NO] Los grafos \"" + g1.getNombre() + "\" y \"" + g2.getNombre() + "\" NO SON ISOMORFOS.");
                System.out.println("  No existe ninguna biyección que preserve la estructura.");
            }
        }
        return sonIsomorfos;
    }

    /**
     * Formatea la función de mapeo de un automorfismo.
     * Muestra cada vértice y a qué vértice se mapea: f(0)=2, f(1)=1, f(2)=0
     * Solo incluye los vértices que cambian de posición para mayor claridad.
     * @param mapeo el arreglo con la permutación ganadora
     * @return cadena formateada con la función de mapeo
     */
    private String formatearMapeoAutomorfismo(int[] mapeo) {
        StringBuilder sb = new StringBuilder();
        sb.append("f: ");
        for (int i = 0; i < mapeo.length; i++) {
            sb.append(i).append("->").append(mapeo[i]);
            if (i < mapeo.length - 1) {
                sb.append(",  ");
            }
        }
        sb.append("\n  Interpretación: ");
        boolean primero = true;
        for (int i = 0; i < mapeo.length; i++) {
            if (mapeo[i] != i) {
                if (!primero) {
                    sb.append(" | ");
                }
                sb.append("el vértice ").append(i).append(" ocupa el lugar del ").append(mapeo[i]);
                primero = false;
            }
        }
        return sb.toString();
    }

    /**
     * Formatea la función de mapeo de un isomorfismo entre dos grafos.
     * Muestra la biyección completa: cada vértice de G1 con su par en G2.
     * @param mapeo el arreglo con la permutación ganadora
     * @return cadena formateada con la biyección
     */
    private String formatearMapeoIsomorfismo(int[] mapeo) {
        StringBuilder sb = new StringBuilder();
        sb.append("f: ");
        for (int i = 0; i < mapeo.length; i++) {
            sb.append(i).append("(G1)->").append(mapeo[i]).append("(G2)");
            if (i < mapeo.length - 1) {
                sb.append(",  ");
            }
        }
        return sb.toString();
    }

    /**
     * Muestra las diferencias en las condiciones necesarias entre dos grafos.
     * @param g1 el primer grafo
     * @param g2 el segundo grafo
     */
    private void mostrarDiferenciaCondiciones(Grafo g1, Grafo g2) {
        if (g1.getNumVertices() != g2.getNumVertices()) {
            System.out.println("  - Número de vértices diferente: "
                    + g1.getNumVertices() + " vs " + g2.getNumVertices());
        }
        if (g1.contarAristas() != g2.contarAristas()) {
            System.out.println("  - Número de aristas diferente: "
                    + g1.contarAristas() + " vs " + g2.contarAristas());
        }
        int[] seq1 = g1.obtenerSecuenciaGrados();
        int[] seq2 = g2.obtenerSecuenciaGrados();
        if (!java.util.Arrays.equals(seq1, seq2)) {
            System.out.println("  - Secuencia de grados diferente: "
                    + java.util.Arrays.toString(seq1) + " vs " + java.util.Arrays.toString(seq2));
        }
    }
}