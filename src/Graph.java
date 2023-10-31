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

	public void floydWarshall () {
		double inf = Integer.MAX_VALUE;
		double[][] dist = new double[_nodes.length][_nodes.length];

		for (int i = 0; i < _nodes.length; i++){
			for (int j = 0; j < _nodes.length; j++){
				
				for (int k = 0; k < _edges.length; k++){
					if (_edges[k].i() -1 == i && _edges[k].j() -1 == j ){
						dist[i][j] = _edges[k].weight();
						dist[j][i] = _edges[k].weight();
					}
				}
				if (dist[i][j] == 0){
					dist[i][j] = inf;
				}
				else if (i==j) {
					dist[i][j] = 0;
				}
				
			}
			
		}

		for (int l = 0; l < dist.length; l++) {
            for (int m = 0; m < dist.length; m++) {
                for (int n = 0; n < dist.length; n++) {
                    if ((int) dist[m][l] != (int) inf && (int) dist[l][n] != (int)inf && dist[m][l] + dist[l][n] < dist[m][n]) {
                       dist[m][n] = dist[m][l] + dist[l][n];
                    }
                }
            }
        }
	}

}
