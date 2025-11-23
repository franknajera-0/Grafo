import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

class GrafoLista {
private List<List<Integer>> ady;
private boolean dirigido;

public GrafoLista(int n, boolean dirigido) {
    this.dirigido = dirigido;
    ady = new ArrayList<>();
    for (int i = 0; i < n; i++) {
        ady.add(new ArrayList<>()); // Lista vacía por cada vértice
    }
}

public void agregarArco(int v1, int v2) {
    ady.get(v1).add(v2);
    if (!dirigido) {
        ady.get(v2).add(v1);
    }
}

public boolean estaElArco(int v1, int v2) {
    return ady.get(v1).contains(v2);
}

public int numVertices() {
    return ady.size();
}

public int numArcos() {
    int total = 0;
    for (List<Integer> lista : ady) total += lista.size();
    return dirigido ? total : total / 2;
}

public boolean esVacio() {
    return ady.isEmpty();
}

public void mostrarLista() {
    System.out.println("Lista de Adyacencia:");
    for (int i = 0; i < ady.size(); i++) {
        System.out.print(i + " -> ");
        for (int j : ady.get(i)) {
            System.out.print(j + " ");
        }
        System.out.println();
    }
}
    //  RECORRIDO EN PROFUNDIDAD (DFS o BPP)

    public void recorridoProfundidad(int inicio) {
        boolean[] visitado = new boolean[numVertices()];
        System.out.println("Lista ady========\nRecorrido en profundidad (DFS) desde " + inicio + ":");
        dfs(inicio, visitado);
        System.out.println();
    }

    private void dfs(int v, boolean[] visitado) {
        visitado[v] = true;
        System.out.print(v + " ");
        for (int vecino : ady.get(v)) {
            if (!visitado[vecino]) {
                dfs(vecino, visitado);
            }
        }
    }


    //  RECORRIDO EN ANCHURA (BFS)

    public void recorridoAnchura(int inicio) {
        boolean[] visitado = new boolean[numVertices()];
        Queue<Integer> cola = new LinkedList<>();

        visitado[inicio] = true;
        cola.add(inicio);

        System.out.println("Lista ady========\nRecorrido en anchura (BFS) desde " + inicio + ":");

        while (!cola.isEmpty()) {
            int actual = cola.poll();
            System.out.print(actual + " ");

            for (int vecino : ady.get(actual)) {
                if (!visitado[vecino]) {
                    visitado[vecino] = true;
                    cola.add(vecino);
                }
            }
        }
        System.out.println();
    }
}
