import java.util.Arrays;

public class Graph {
	private Node[] _nodes;
	private Route[] _edges;

	public Graph(Node[] nodes, Route[] edges) {
		_nodes = nodes;
		_edges = edges;
	}

	@Override
	public String toString() {
		return Arrays.toString(_nodes) + "\n" + Arrays.toString(_edges);
	}
}
