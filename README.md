# Análisis de Automorfismo e Isomorfismo de Grafos

Proyecto desarrollado para la materia **Teoría de Grafos** — Universidad Mayor de San Simón (UMSS).

El programa permite verificar si un grafo es **automorfo** y, en caso de no serlo, compararlo con un segundo grafo para determinar si ambos son **isomorfos**. En ambos casos se muestra la **función de mapeo** encontrada.

---

## ¿Qué es un automorfismo?

Un grafo es **automorfo** si existe una forma de renombrar sus vértices (distinta de dejar todo igual) que produzca exactamente el mismo grafo. Es decir, el grafo tiene algún tipo de simetría interna.

**Ejemplo:** el triángulo K3 es automorfo porque intercambiar los vértices 1 y 2 deja el grafo idéntico.

## ¿Qué es el isomorfismo?

Dos grafos son **isomorfos** si existe una biyección entre sus vértices que preserve todas las conexiones. Son el "mismo grafo con los vértices renombrados".

**Ejemplo:** una estrella con centro en el vértice 0 y otra con centro en el vértice 3 son isomorfas.

---

## Estructura del proyecto

```
ProyectoAutoeIso/
├── Main.java             # Punto de entrada, controla el flujo del programa
├── Grafo.java            # Representa el grafo y contiene los algoritmos principales
├── LectorGrafo.java      # Lee y valida los datos ingresados por consola
└── AnalizadorGrafo.java  # Coordina el análisis y muestra los resultados
```

---

## Algoritmos implementados

### Automorfismo — Backtracking
El programa genera todas las permutaciones posibles de los vértices. Para cada una verifica:
1. Que no sea la permutación identidad (trivial)
2. Que preserve la estructura de adyacencia del grafo

Si encuentra una que cumpla ambas condiciones, el grafo es automorfo y guarda esa permutación como función de mapeo.

### Isomorfismo — Condiciones necesarias + Backtracking
Antes de hacer backtracking, verifica condiciones baratas:
- Mismo número de vértices
- Mismo número de aristas
- Misma secuencia de grados ordenada

Si alguna falla, termina inmediatamente. Si todas pasan, lanza el backtracking buscando una biyección que preserve todas las aristas.

---

## Cómo compilar y ejecutar

### Requisitos
- Java JDK 8 o superior
- Terminal o consola

### Compilar
```bash
javac Grafo.java LectorGrafo.java AnalizadorGrafo.java Main.java
```

### Ejecutar
```bash
java Main
```

---

## Ejemplo de uso

### Caso 1 — Grafo automorfo (triángulo K3)
```
=== Ingreso de Grafo G1 ===
Ingrese el número de vértices: 3
Ingrese el número de aristas: 3
Arista 1: 0 -> 1
Arista 2: 1 -> 2
Arista 3: 0 -> 2

--- Análisis de automorfismo ---
[OK] El grafo "Grafo G1" ES AUTOMORFO.
     Función de mapeo encontrada:
     f: 0->0,  1->2,  2->1
     Interpretación: el vértice 1 ocupa el lugar del 2 | el vértice 2 ocupa el lugar del 1
```

### Caso 2 — No automorfo + isomorfos
```
[NO] El grafo "Grafo G1" NO ES AUTOMORFO.

=== Ingreso de Grafo G2 ===
...

[OK] Los grafos "Grafo G1" y "Grafo G2" SON ISOMORFOS.
     Función de mapeo encontrada (vértices de G1 -> vértices de G2):
     f: 0(G1)->3(G2),  1(G1)->0(G2),  2(G1)->1(G2),  3(G1)->2(G2)
```

---

## Conceptos clave

| Concepto | Descripción |
|---|---|
| Grafo no dirigido | Las aristas no tienen dirección, son bidireccionales |
| Matriz de adyacencia | Representación del grafo usada internamente |
| Permutación | Reordenamiento de los vértices |
| Biyección | Función que mapea cada vértice de G1 con exactamente uno de G2 |
| Backtracking | Técnica de búsqueda exhaustiva con retroceso |

---

## Nota importante sobre grafos asimétricos

Según la literatura matemática (Erdős y Rényi, 1963), **no existe ningún grafo con 5 o menos vértices que sea asimétrico** (no automorfo). El grafo asimétrico más pequeño tiene exactamente **6 vértices**.

---

## Autor

Desarrollado como trabajo práctico para Teoría de Grafos — UMSS  
Cochabamba, Bolivia — 2025