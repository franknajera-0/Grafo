public class main {
    public static void main(String[] args) {
        System.out.println("=== Prueba con Matriz de Adyacencia ===");
        Grafos grafoMatriz = new Grafos(4, false); // 4 vértices, no dirigido
        grafoMatriz.agregarArco(0, 1);
        grafoMatriz.agregarArco(0, 2);
        grafoMatriz.agregarArco(1, 3);
        grafoMatriz.mostrarMatriz();
        System.out.println("Número de arcos: " + grafoMatriz.numArcos());
        System.out.println();

        System.out.println("=== Prueba con Lista de Adyacencia ===");
        GrafoLista grafoLista = new GrafoLista(4, false);
        grafoLista.agregarArco(0, 1);
        grafoLista.agregarArco(0, 2);
        grafoLista.agregarArco(1, 3);
        grafoLista.mostrarLista();
        System.out.println("Número de arcos: " + grafoLista.numArcos());
        System.out.println();

        System.out.println("=== Prueba de Nodos ===");
        Nodo a = new Nodo(1);
        Nodo b = new Nodo(2);
        Nodo c = new Nodo(3);

        a.conectar(b);
        a.conectar(c);
        b.conectar(c);

        a.mostrarConexiones();
        b.mostrarConexiones();
        c.mostrarConexiones();

        //Recorridos de grafo lista de adyacencia
        grafoLista.recorridoProfundidad(0);
        grafoLista.recorridoAnchura(0);

        //Recorridos de grafo matriz de adyacencia
        grafoMatriz.recorridoProfundidad(0);  // Empezando desde el vértice 0
        grafoMatriz.recorridoAnchura(0);
    }
}
