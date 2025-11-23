import java.util.ArrayList;
import java.util.List;

class Nodo {
    int id;                         // Identificador del nodo
    List<Nodo> conexiones;          // Lista de nodos conectados

    public Nodo(int id) {
        this.id = id;
        this.conexiones = new ArrayList<>();
    }

    // Conecta este nodo con otro
    public void conectar(Nodo otro) {
        if (!conexiones.contains(otro)) {
            conexiones.add(otro);
        }
    }

    // Muestra las conexiones del nodo
    public void mostrarConexiones() {
        System.out.print("Nodo " + id + " está conectado con: ");
        for (Nodo n : conexiones) {
            System.out.print(n.id + " ");
        }
        System.out.println();
    }
}
