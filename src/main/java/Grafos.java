import java.util.LinkedList;
import java.util.Queue;

public class Grafos {

    private int[][] matrizAdyacencia;
    private int numVertices;
    private boolean dirigido;

    public Grafos(int numVertices, boolean dirigido) {
        this.numVertices = numVertices;
        this.dirigido = dirigido;
        this.matrizAdyacencia = new int[numVertices][numVertices];
    }

    public boolean esVacio() {
        return numVertices == 0;
    }

    public int numeroDeVertices() {
        return numVertices;
    }

    public boolean estaElArco(int vertice1, int vertice2) {
        return matrizAdyacencia[vertice1][vertice2] == 1;
    }

    public int numArcos() {
        int total = 0;
        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                total += matrizAdyacencia[i][j];
            }
        }
        return dirigido ? total : total / 2;
    }

    public void agregarArco(int vertice1, int vertice2) {
        matrizAdyacencia[vertice1][vertice2] = 1;
        if (!dirigido) {
            matrizAdyacencia[vertice2][vertice1] = 1;
        }
    }

    public void mostrarMatriz() {
        System.out.println("Matriz de Adyacencia:");
        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                System.out.print(matrizAdyacencia[i][j] + " ");
            }
            System.out.println();
        }
    }

    // DFS - Recorrido en profundidad

    public void recorridoProfundidad(int inicio) {
        boolean[] visitado = new boolean[numVertices];
        System.out.println("Matriz ady========\nDFS desde " + inicio + ":");
        dfs(inicio, visitado);
        System.out.println();
    }

    private void dfs(int v, boolean[] visitado) {
        visitado[v] = true;
        System.out.print(v + " ");
        for (int i = 0; i < numVertices; i++) {
            if (matrizAdyacencia[v][i] == 1 && !visitado[i]) {
                dfs(i, visitado);
            }
        }
    }


    // BFS - Recorrido en anchura

    public void recorridoAnchura(int inicio) {
        boolean[] visitado = new boolean[numVertices];
        Queue<Integer> cola = new LinkedList<>();
        visitado[inicio] = true;
        cola.add(inicio);

        System.out.println("Matriz ady========\nBFS desde " + inicio + ":");
        while (!cola.isEmpty()) {
            int actual = cola.poll();
            System.out.print(actual + " ");
            for (int i = 0; i < numVertices; i++) {
                if (matrizAdyacencia[actual][i] == 1 && !visitado[i]) {
                    visitado[i] = true;
                    cola.add(i);
                }
            }
        }
        System.out.println();
    }
}
