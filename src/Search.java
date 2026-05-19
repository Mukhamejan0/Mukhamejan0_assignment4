import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;

public abstract class Search<T> {
    protected Set<Vertex<T>> visited;
    protected Map<Vertex<T>, Vertex<T>> cameFrom;
    protected final Vertex<T> source;

    public Search(Vertex<T> source) {
        this.source   = source;
        this.visited  = new HashSet<>();
        this.cameFrom = new HashMap<>();
    }

    public boolean hasPathTo(Vertex<T> v) {
        return visited.contains(v);
    }

    public Iterable<Vertex<T>> pathTo(Vertex<T> target) {
        if (!hasPathTo(target)) return null;

        LinkedList<Vertex<T>> path = new LinkedList<>();
        for (Vertex<T> node = target; !node.equals(source); node = cameFrom.get(node)) {
            path.push(node);
        }
        path.push(source);

        return path;
    }
}
