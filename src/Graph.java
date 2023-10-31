import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

public class Graph {
	private int[][] _matrix;
	private int _size;

	private String _filepath = "cache/graph";

	public Graph(int size) {
		_size = size;
		_matrix = new int[_size][];
		for (int i = 0; i < _size; i++) {
			_matrix[i] = new int[_size - i];
			for (int j = 0; j < _size - i; j++)
				_matrix[i][j] = 0;
		}
	}

	/** not used, testing file caching, too slow */
	private Graph(int size, boolean b) {
		_size = size;
		String row = "";
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(_filepath))) {
			bw.write(String.format("%d\n", _size));
			for (int i = 0; i < _size; i++) {
				System.out.print(String.format("writing row [%d/%d]\r", i + 1, _size));
				row = "";
				for (int j = 0; j <= i; j++)
					row += String.format("%d%s", 0, j < i ? ";" : "\n");
				bw.append(row);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public void add(int i, int j) {
		_matrix[i - 1][j - i] = 1;
	}

	public boolean isConnected(int i, int j) {
		int _i = i < j ? i : j;
		int _j = i > j ? i : j;
		return _matrix[_i][_j - _i] != 0;
	}

	public int size() {
		return _size;
	}

	@Override
	public String toString() {
		String result = "";
		for (int i = 0; i < _size; i++)
			result += String.format("%s%s",
					Arrays.toString(_matrix[i]),
					i < _size - 1 ? "\n" : "");
		return result;
	}
}
