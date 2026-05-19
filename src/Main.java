public class Main {

    public static void main(String[] args) {
        WeightedGraph<String> graph = new WeightedGraph<>(true);
        buildGraph(graph);

        Vertex<String> start = graph.getVertex("Almaty");
        Vertex<String> end   = graph.getVertex("Kyzylorda");

        System.out.println("Dijkstra (Almaty -> Kyzylorda):");
        printPath(new DijkstraSearch<>(graph, start), end);

        System.out.println("--------------------------------");

        System.out.println("BFS (Almaty -> Kyzylorda):");
        printPath(new BreadthFirstSearch<>(graph, start), end);
    }

    private static void buildGraph(WeightedGraph<String> graph) {
        graph.addEdge("Almaty",   "Astana",    2.1);
        graph.addEdge("Shymkent", "Atyrau",    7.8);
        graph.addEdge("Atyrau",   "Astana",    7.1);
        graph.addEdge("Almaty",   "Shymkent",  7.2);
        graph.addEdge("Shymkent", "Astana",    3.9);
        graph.addEdge("Astana",   "Kostanay",  3.5);
        graph.addEdge("Shymkent", "Kyzylorda", 5.4);
    }

    private static void printPath(Search<String> search, Vertex<String> destination) {
        Iterable<Vertex<String>> path = search.pathTo(destination);
        if (path == null) {
            System.out.println("No path found to " + destination);
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Vertex<String> v : path) {
            if (sb.length() > 0) sb.append(" -> ");
            sb.append(v.getData());
        }
        System.out.println(sb);
    }
}
