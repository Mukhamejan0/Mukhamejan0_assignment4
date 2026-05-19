import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Vertex<T> {
    private T label;
    private Map<Vertex<T>, Double> neighbors;

    public Vertex(T label) {
        this.label = label;
        this.neighbors = new HashMap<>();
    }

    public void addNeighbor(Vertex<T> vertex, double weight) {
        neighbors.put(vertex, weight);
    }

    public T getData() {
        return label;
    }

    public void setData(T label) {
        this.label = label;
    }

    public Map<Vertex<T>, Double> getAdjacentVertices() {
        return neighbors;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vertex<?> other = (Vertex<?>) obj;
        return Objects.equals(label, other.label);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(label);
    }

    @Override
    public String toString() {
        return String.valueOf(label);
    }
}
