import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Comparator;

public class Graph {
	private Node[] _nodes;
	private Route[] _edges;

	private double[][] _dist;

	public Graph(Node[] nodes, Route[] edges) {
		_nodes = nodes;
		_edges = edges;
	}

	public void floydWarshall() {
		double inf = Integer.MAX_VALUE;
		_dist = new double[_nodes.length][_nodes.length];

		for (int i = 0; i < _nodes.length; i++) {
			for (int j = 0; j < _nodes.length; j++) {

				for (int k = 0; k < _edges.length; k++) {
					if (_edges[k].i() - 1 == i && _edges[k].j() - 1 == j) {
						_dist[i][j] = _edges[k].weight();
						_dist[j][i] = _edges[k].weight();
					}
				}
				if (_dist[i][j] == 0) {
					_dist[i][j] = inf;
				} else if (i == j) {
					_dist[i][j] = 0;
				}

			}

		}

		for (int l = 0; l < _dist.length; l++) {
			for (int m = 0; m < _dist.length; m++) {
				for (int n = 0; n < _dist.length; n++) {
					if ((int) _dist[m][l] != (int) inf && (int) _dist[l][n] != (int) inf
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
            public double compare(Integer a, Integer b) {
                return (int)(dist[a] - dist[b]);
            }
        });

        queue.offer(indexOne);

        while (!queue.isEmpty()) {
            int u = queue.poll();
			if (u==indexTwo){
				return dist[indexTwo];
			}

            for (int n = 0; n < _edges.lenght; n++) {
				int v = 0;
				double weight = Integer.MAX_VALUE;
			    if (_edges[n].i() == u){
					v = _edges[n].j();
					weight = _edges[n].weight();
				}
				if (_edges[n].j() == u){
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
			str_dist += Arrays.toString(_dist[i]) + "\n";
		return String.format("%s\n%s\n%s", Arrays.toString(_nodes), Arrays.toString(_edges), str_dist);
	}
}
