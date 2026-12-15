package ex5;

public class CsvFormatter {
	private static final char SEPARATOR = ',';

	private static final char QUOTE = '"';

	public String formatLine(String[] fields) {
		StringBuilder line = new StringBuilder();
		for (int i = 0; i < fields.length; i++) {
			if (i > 0)
				line.append(SEPARATOR);
			line.append(formatField(fields[i]));
		}
		return line.toString();
	}

	String formatField(String field) {
		return needsQuoting(field) ? quote(field) : field;
	}

	private boolean needsQuoting(String field) {
		return field.indexOf(SEPARATOR) != -1
				|| field.indexOf(QUOTE) != -1
				|| field.indexOf('\n') != -1
				|| field.indexOf('\r') != -1;
	}

	private String quote(String field) {
		String escaped = field.replace(String.valueOf(QUOTE), "" + QUOTE + QUOTE);
		return QUOTE + escaped + QUOTE;
	}
}
