import java.io.IOException;
import java.util.Arrays;
import java.util.PriorityQueue;

public class Graph {
	public final double INF = Double.POSITIVE_INFINITY;
	public final String FILE_PATH = "cache/fw.out";

	private Node[] _nodes;
	private Route[] _edges;

	private double[][] _dist = new double[0][0];

	private CachedMatrix _matrix;

	public Graph(Node[] nodes, Route[] edges) {
		_nodes = nodes;
		_edges = edges;
	}

	/*
	 * TODO: incorporate RandomAccessFile
	 * TODO: store symmetric matrix n(n-1)/2
	 * --> `#define A(i,j, dim) ((i <= j)?matA[i*dim + j]:matA[j*dim + i])`
	 */

	public Node getNode(int i) {
		return _nodes[i - 1];
	}

	public Route getRoute(int i) {
		return _edges[i - 1];
	}

	public boolean floydwarshall_cached() {
		return floydwarshall_cached(false);
	}

	public boolean floydwarshall_cached(boolean regenerate) {
		if (!regenerate && _matrix != null) {
			System.err.println("[WARN] fw algorithm was already run: returning false");
			return false;
		}

		if (regenerate && _matrix != null)
			System.err.println("[WARN] regenerating fw output...");

		try {
			_matrix = new CachedMatrix(FILE_PATH, _nodes.length, _nodes.length);
		} catch (IOException e) {
			System.out.println("[ERR] fw failed: " + e.getMessage());
			return false;
		}

		for (int i = 0; i < _nodes.length; i++) {
			for (int j = 0; j < _nodes.length; j++) {
				for (Route r : _edges) {
					if (r.i() - 1 == i && r.j() - 1 == j) {
						_matrix.set(r.i() - 1, r.j() - 1, r.weight());
						_matrix.set(r.j() - 1, r.i() - 1, r.weight());
					}
				}

				if (i == j)
					_matrix.set(i, j, 0);
				else if (_matrix.get(i, j) == 0)
					_matrix.set(i, j, INF);
			}
		}

		for (int l = 0; l < _matrix.width(); l++) {
			for (int m = 0; m < _matrix.width(); m++) {
				for (int n = 0; n < _matrix.width(); n++) {
					if ((int) _matrix.get(m, l) != (int) INF && (int) _matrix.get(l, n) != (int) INF
							&& _matrix.get(m, l) + _matrix.get(l, n) < _matrix.get(m, n)) {
						_matrix.set(m, n, _matrix.get(m, l) + _matrix.get(l, n));
					}
				}
			}
		}

		return true;
	}

	public void floydwarshall() {
		_dist = new double[_nodes.length][_nodes.length];

		for (int i = 0; i < _nodes.length; i++) {
			for (int j = 0; j < _nodes.length; j++) {
				for (Route r : _edges) {
					if (r.i() - 1 == i && r.j() - 1 == j) {
						_dist[i][j] = r.weight();
						_dist[j][i] = r.weight();
					}
				}

				if (i == j)
					_dist[i][j] = 0;
				else if (_dist[i][j] == 0)
					_dist[i][j] = INF;
			}
		}

		for (int l = 0; l < _dist.length; l++) {
			for (int m = 0; m < _dist.length; m++) {
				for (int n = 0; n < _dist.length; n++) {
					if ((int) _dist[m][l] != (int) INF && (int) _dist[l][n] != (int) INF
							&& _dist[m][l] + _dist[l][n] < _dist[m][n]) {
						_dist[m][n] = _dist[m][l] + _dist[l][n];
					}
				}
			}
		}
	}

	public double[] dijkstra(int i, int j) {			//
		double[] dist = new double[_nodes.length];
		double[] before = new double [_nodes.length+1];	//
		Arrays.fill(dist, INF);
		dist[i - 1] = 0;
		before[i-1] = -1;								//

		PriorityQueue<Integer> queue = new PriorityQueue<>(_nodes.length,
				(a, b) -> (int) (dist[a - 1] - dist[b - 1]));

		queue.offer(i);

		while (!queue.isEmpty()) {
			int u = queue.poll();
			if (u == j) {
				before[_nodes.length] = dist[u - 1];  //
				return before;							//
				//return dist[u - 1];
			}

			for (Route edge : _edges) {
				int v = 0;
				double weight = INF;

				if (edge.i() == u) {
					v = edge.j();
					weight = edge.weight();
				}

				if (edge.j() == u) {
					v = edge.i();
					weight = edge.weight();
				}

				if (dist[u - 1] != INF && dist[u - 1] + weight < (v - 1 < 0 ? INF : dist[v - 1])) {
					dist[v - 1] = dist[u - 1] + weight;
					before[v-1] = u;					//
					queue.offer(v);
				}
			}
		}
		Arrays.fill(before, INF); ;						//
		return before;									//
		//return INF;
	}

	@Override
	public String toString() {
		String str_dist = "";
		for (int i = 0; i < _dist.length; i++)
			str_dist += Arrays.toString(_dist[i]) + ((i == _dist.length - 1) ? "" : "\n");
		return String.format("%s\n%s\n%s", Arrays.toString(_nodes), Arrays.toString(_edges), str_dist);
	}
}
