import java.util.*;

/**
 * Clase que representa un Grafo no dirigido mediante una matriz de adyacencia.
 */
public class Grafo {

    private int numVertices;
    private int[][] matrizAdyacencia;
    private String nombre;

    /**
     * Almacena la última función de mapeo encontrada (automorfismo o isomorfismo).
     * Es null si no se encontró ninguno o si aún no se realizó el análisis.
     */
    private int[] ultimoMapeo;

    /**
     * Constructor que inicializa el grafo con un número de vértices dado.
     * @param numVertices número de vértices del grafo
     * @param nombre nombre identificador del grafo
     */
    public Grafo(int numVertices, String nombre) {
        this.numVertices = numVertices;
        this.nombre = nombre;
        this.matrizAdyacencia = new int[numVertices][numVertices];
        this.ultimoMapeo = null;
    }

    /**
     * Agrega una arista entre dos vértices (grafo no dirigido).
     * @param u vértice origen
     * @param v vértice destino
     */
    public void agregarArista(int u, int v) {
        matrizAdyacencia[u][v] = 1;
        matrizAdyacencia[v][u] = 1;
    }

    /**
     * Devuelve el grado de un vértice.
     * @param v índice del vértice
     * @return grado del vértice
     */
    public int obtenerGrado(int v) {
        int grado = 0;
        for (int i = 0; i < numVertices; i++) {
            grado += matrizAdyacencia[v][i];
        }
        return grado;
    }

    /**
     * Devuelve la secuencia de grados ordenada del grafo.
     * @return arreglo con los grados ordenados de menor a mayor
     */
    public int[] obtenerSecuenciaGrados() {
        int[] grados = new int[numVertices];
        for (int i = 0; i < numVertices; i++) {
            grados[i] = obtenerGrado(i);
        }
        Arrays.sort(grados);
        return grados;
    }

    /**
     * Verifica si el grafo es automorfo. Si lo es, guarda la función de mapeo
     * encontrada en ultimoMapeo para que pueda ser consultada después.
     * @return true si existe un automorfismo no trivial, false en caso contrario
     */
    public boolean esAutomorfo() {
        int[] permutacion = new int[numVertices];
        for (int i = 0; i < numVertices; i++) {
            permutacion[i] = i;
        }
        ultimoMapeo = null;
        boolean encontrado = buscarAutomorfismoNoTrivial(permutacion, 0);
        return encontrado;
    }

    /**
     * Busca recursivamente un automorfismo no trivial usando backtracking.
     * Cuando lo encuentra, guarda una copia en ultimoMapeo antes de retornar.
     * @param permutacion arreglo que representa la permutación actual
     * @param posicion índice actual en la construcción de la permutación
     * @return true si se encontró un automorfismo no trivial
     */
    private boolean buscarAutomorfismoNoTrivial(int[] permutacion, int posicion) {
        boolean resultado = false;
        if (posicion == numVertices) {
            boolean esIdentidad = esPermutacionIdentidad(permutacion);
            boolean preservaEstructura = preservaEstructuraGrafo(permutacion, this);
            resultado = !esIdentidad && preservaEstructura;
            if (resultado) {
                ultimoMapeo = Arrays.copyOf(permutacion, numVertices);
            }
        } else {
            for (int i = posicion; i < numVertices && !resultado; i++) {
                intercambiar(permutacion, posicion, i);
                resultado = buscarAutomorfismoNoTrivial(permutacion, posicion + 1);
                intercambiar(permutacion, posicion, i);
            }
        }
        return resultado;
    }

    /**
     * Verifica si una permutación es la identidad.
     * @param permutacion arreglo de la permutación
     * @return true si es la permutación identidad
     */
    private boolean esPermutacionIdentidad(int[] permutacion) {
        boolean esIdentidad = true;
        for (int i = 0; i < permutacion.length && esIdentidad; i++) {
            if (permutacion[i] != i) {
                esIdentidad = false;
            }
        }
        return esIdentidad;
    }

    /**
     * Verifica si una permutación dada preserva la estructura de adyacencia entre dos grafos.
     * @param permutacion la permutación a verificar
     * @param otro el segundo grafo (puede ser el mismo para automorfismos)
     * @return true si la permutación es un isomorfismo válido
     */
    public boolean preservaEstructuraGrafo(int[] permutacion, Grafo otro) {
        boolean preserva = true;
        for (int i = 0; i < numVertices && preserva; i++) {
            for (int j = 0; j < numVertices && preserva; j++) {
                if (matrizAdyacencia[i][j] != otro.matrizAdyacencia[permutacion[i]][permutacion[j]]) {
                    preserva = false;
                }
            }
        }
        return preserva;
    }

    /**
     * Intercambia dos elementos en un arreglo.
     * @param arreglo el arreglo a modificar
     * @param i índice del primer elemento
     * @param j índice del segundo elemento
     */
    private void intercambiar(int[] arreglo, int i, int j) {
        int temp = arreglo[i];
        arreglo[i] = arreglo[j];
        arreglo[j] = temp;
    }

    /**
     * Verifica si este grafo es isomorfo con otro grafo dado. Si lo son, guarda
     * la función de mapeo encontrada en ultimoMapeo para que pueda ser consultada.
     * @param otro el otro grafo con el que se compara
     * @return true si ambos grafos son isomorfos
     */
    public boolean esIsomorfoA(Grafo otro) {
        ultimoMapeo = null;
        boolean isomorfo = false;
        if (cumpleCondicionesNecesarias(otro)) {
            isomorfo = buscarIsomorfismo(otro);
        }
        return isomorfo;
    }

    /**
     * Verifica las condiciones necesarias (pero no suficientes) para el isomorfismo:
     * mismo número de vértices, misma cantidad de aristas y misma secuencia de grados.
     * @param otro el otro grafo
     * @return true si se cumplen todas las condiciones necesarias
     */
    public boolean cumpleCondicionesNecesarias(Grafo otro) {
        boolean mismosVertices = this.numVertices == otro.numVertices;
        boolean mismosGrados = Arrays.equals(this.obtenerSecuenciaGrados(), otro.obtenerSecuenciaGrados());
        return mismosVertices && mismosGrados;
    }

    /**
     * Busca una permutación que sea un isomorfismo entre este grafo y otro.
     * @param otro el grafo con el que se busca el isomorfismo
     * @return true si se encontró una permutación isomórfica
     */
    private boolean buscarIsomorfismo(Grafo otro) {
        int[] permutacion = new int[numVertices];
        for (int i = 0; i < numVertices; i++) {
            permutacion[i] = i;
        }
        boolean encontrado = probarPermutaciones(permutacion, 0, otro);
        return encontrado;
    }

    /**
     * Prueba recursivamente todas las permutaciones posibles buscando un isomorfismo.
     * Cuando lo encuentra, guarda una copia en ultimoMapeo antes de retornar.
     * @param permutacion arreglo que representa la permutación actual
     * @param posicion posición actual a fijar
     * @param otro el grafo destino del isomorfismo
     * @return true si la permutación actual o alguna derivada es un isomorfismo
     */
    private boolean probarPermutaciones(int[] permutacion, int posicion, Grafo otro) {
        boolean resultado = false;
        if (posicion == numVertices) {
            resultado = preservaEstructuraGrafo(permutacion, otro);
            if (resultado) {
                ultimoMapeo = Arrays.copyOf(permutacion, numVertices);
            }
        } else {
            for (int i = posicion; i < numVertices && !resultado; i++) {
                intercambiar(permutacion, posicion, i);
                resultado = probarPermutaciones(permutacion, posicion + 1, otro);
                intercambiar(permutacion, posicion, i);
            }
        }
        return resultado;
    }

    /**
     * Devuelve la última función de mapeo encontrada por esAutomorfo() o esIsomorfoA().
     * Retorna null si no se encontró ningún mapeo o si el método aún no fue llamado.
     * @return copia del arreglo con la permutación ganadora, o null
     */
    public int[] obtenerUltimoMapeo() {
        int[] copia = null;
        if (ultimoMapeo != null) {
            copia = Arrays.copyOf(ultimoMapeo, ultimoMapeo.length);
        }
        return copia;
    }

    /**
     * Calcula el número total de aristas del grafo.
     * @return número de aristas
     */
    public int contarAristas() {
        int suma = 0;
        for (int i = 0; i < numVertices; i++) {
            for (int j = i + 1; j < numVertices; j++) {
                suma += matrizAdyacencia[i][j];
            }
        }
        return suma;
    }

    /**
     * Devuelve el número de vértices del grafo.
     * @return número de vértices
     */
    public int getNumVertices() {
        return numVertices;
    }

    /**
     * Devuelve el nombre del grafo.
     * @return nombre del grafo
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Genera una representación en texto de la matriz de adyacencia.
     * @return cadena con la matriz de adyacencia formateada
     */
    public String mostrarMatriz() {
        StringBuilder sb = new StringBuilder();
        sb.append("   ");
        for (int i = 0; i < numVertices; i++) {
            sb.append(" ").append(i);
        }
        sb.append("\n");
        for (int i = 0; i < numVertices; i++) {
            sb.append(" ").append(i).append(" ");
            for (int j = 0; j < numVertices; j++) {
                sb.append(" ").append(matrizAdyacencia[i][j]);
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    /**
     * Devuelve una representación en texto del grafo con su información básica.
     * @return descripción del grafo
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Grafo: ").append(nombre).append("\n");
        sb.append("Vértices: ").append(numVertices).append("\n");
        sb.append("Aristas: ").append(contarAristas()).append("\n");
        sb.append("Secuencia de grados: ").append(Arrays.toString(obtenerSecuenciaGrados())).append("\n");
        sb.append("Matriz de adyacencia:\n").append(mostrarMatriz());
        return sb.toString();
    }
}