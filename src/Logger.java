import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Logger {
	private static final Date time = new Date();
	private static final List<String> _buffer = new ArrayList<String>();

	private static String _filepath = "latest.log";

	public static enum Type {
		INFO,
		WARNING,
		ERROR,
		FATAL,
	};

	public static void log(Type type, String format, Object... args) {
		_buffer.add(("[" + time.toString() + "][" + type + "] " + String.format(format, args)));
		write_buffer();
	}

	private static void write_buffer() {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(_filepath, StandardCharsets.UTF_8, true))) {
			for (int i = 0; i < _buffer.size(); i++) {
				bw.append(_buffer.get(i) + "\n");
				_buffer.remove(i);
			}
		} catch (IOException e) {
			System.err.println(String.format("[%s] Logger failed to write into output file \"%s\"",
					Type.ERROR, _filepath));
		}
	}

	public static String get_filepath() {
		return _filepath;
	}

	public static void set_filepath(String filepath) {
		Logger._filepath = filepath;
	}
}
