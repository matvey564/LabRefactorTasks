package ex5;

import java.io.PrintWriter;
import java.io.Writer;

public class CsvWriter {
	private final PrintWriter out;

	private final CsvFormatter formatter = new CsvFormatter();

	public CsvWriter() {
		this(new PrintWriter(System.out, true));
	}

	public CsvWriter(Writer out) {
		this.out = out instanceof PrintWriter ? (PrintWriter) out : new PrintWriter(out);
	}

	public void write(String[][] lines) {
		for (String[] fields : lines)
			out.println(formatter.formatLine(fields));
		out.flush();
	}
}
