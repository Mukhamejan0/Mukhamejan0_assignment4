public class DepthFirstSearch<T> extends Search<T> {

    public DepthFirstSearch(WeightedGraph<T> graph, Vertex<T> source) {
        super(source);
        dfs(source);
    }

    private void dfs(Vertex<T> current) {
        visited.add(current);

        for (Vertex<T> neighbor : current.getAdjacentVertices().keySet()) {
            if (!visited.contains(neighbor)) {
                cameFrom.put(neighbor, current);
                dfs(neighbor);
            }
        }
    }
}
