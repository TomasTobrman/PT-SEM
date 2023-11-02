import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.ref.Cleaner;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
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
					_matrix.set(r.i() - 1, r.j() - 1, r.weight());
					_matrix.set(r.j() - 1, r.i() - 1, r.weight());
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

	public void floydWarshall() {
		_dist = new double[_nodes.length][_nodes.length];

		for (int i = 0; i < _nodes.length; i++) {
			for (int j = 0; j < _nodes.length; j++) {
				for (int k = 0; k < _edges.length; k++) {
					if (_edges[k].i() - 1 == i && _edges[k].j() - 1 == j) {
						_dist[i][j] = _edges[k].weight();
						_dist[j][i] = _edges[k].weight();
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

	public double dijkstra(int indexOne, int indexTwo) {
		double[] dist = new double[_nodes.length];
		Arrays.fill(dist, Integer.MAX_VALUE);
		dist[indexOne] = 0;

		PriorityQueue<Integer> queue = new PriorityQueue<>(_nodes.length, new Comparator<Integer>() {
			public int compare(Integer a, Integer b) {
				return (int) (dist[a] - dist[b]);
			}
		});

		queue.offer(indexOne);

		while (!queue.isEmpty()) {
			int u = queue.poll();
			if (u == indexTwo) {
				return dist[indexTwo];
			}

			for (int n = 0; n < _edges.lenght; n++) {
				int v = 0;
				double weight = Integer.MAX_VALUE;
				if (_edges[n].i() == u) {
					v = _edges[n].j();
					weight = _edges[n].weight();
				}
				if (_edges[n].j() == u) {
					v = _edges[n].i();
					weight = _edges[n].weight();
				}

				if (dist[u] != Integer.MAX_VALUE && dist[u] + weight < dist[v]) {
					dist[v] = dist[u] + weight;
					queue.offer(v);
				}
			}
		}
		return Integer.MAX_VALUE;
	}

	@Override
	public String toString() {
		String str_dist = "";
		for (int i = 0; i < _dist.length; i++)
			str_dist += Arrays.toString(_dist[i]) + ((i == _dist.length - 1) ? "" : "\n");
		return String.format("%s\n%s\n%s", Arrays.toString(_nodes), Arrays.toString(_edges), str_dist);
	}
}
