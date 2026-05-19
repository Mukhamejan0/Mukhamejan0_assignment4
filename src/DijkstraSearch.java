import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class DijkstraSearch<T> extends Search<T> {
    private final Map<Vertex<T>, Double> dist;
    private final PriorityQueue<Vertex<T>> frontier;

    public DijkstraSearch(WeightedGraph<T> graph, Vertex<T> source) {
        super(source);
        dist     = new HashMap<>();
        frontier = new PriorityQueue<>(Comparator.comparingDouble(this::distanceTo));
        dijkstra();
    }

    private void dijkstra() {
        dist.put(source, 0.0);
        frontier.add(source);

        while (!frontier.isEmpty()) {
            Vertex<T> current = frontier.poll();

            if (visited.contains(current)) continue;
            visited.add(current);

            for (Map.Entry<Vertex<T>, Double> entry : current.getAdjacentVertices().entrySet()) {
                Vertex<T> neighbor  = entry.getKey();
                double    newDist   = distanceTo(current) + entry.getValue();

                if (newDist < distanceTo(neighbor)) {
                    dist.put(neighbor, newDist);
                    cameFrom.put(neighbor, current);
                    frontier.add(neighbor);
                }
            }
        }
    }

    private double distanceTo(Vertex<T> node) {
        return dist.getOrDefault(node, Double.MAX_VALUE);
    }
}
