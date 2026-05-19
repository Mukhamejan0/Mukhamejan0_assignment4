import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WeightedGraph<T> {
    private final boolean undirected;
    private final Map<T, Vertex<T>> vertices = new HashMap<>();

    public WeightedGraph() {
        this(true);
    }

    public WeightedGraph(boolean undirected) {
        this.undirected = undirected;
    }

    public void addVertex(T label) {
        if (hasVertex(label)) return;
        vertices.put(label, new Vertex<>(label));
    }

    public void addEdge(T from, T to, double weight) {
        if (!hasVertex(from)) addVertex(from);
        if (!hasVertex(to))   addVertex(to);

        Vertex<T> src  = vertices.get(from);
        Vertex<T> dest = vertices.get(to);

        if (src.equals(dest))        return;
        if (hasEdge(from, to))       return;

        src.addNeighbor(dest, weight);

        if (undirected)
            dest.addNeighbor(src, weight);
    }

    public boolean hasVertex(T label) {
        return vertices.containsKey(label);
    }

    public boolean hasEdge(T from, T to) {
        if (!hasVertex(from)) return false;
        return vertices.get(from).getAdjacentVertices().containsKey(vertices.get(to));
    }

    public Vertex<T> getVertex(T label) {
        return vertices.get(label);
    }

    public List<Vertex<T>> adjacencyList(T label) {
        if (!hasVertex(label)) return null;
        return new ArrayList<>(vertices.get(label).getAdjacentVertices().keySet());
    }

    public int getVerticesCount() {
        return vertices.size();
    }

    public int getEdgesCount() {
        int total = 0;
        for (Vertex<T> v : vertices.values())
            total += v.getAdjacentVertices().size();
        return undirected ? total / 2 : total;
    }
}
