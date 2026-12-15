package ex4;

import java.util.Objects;

public class Person {
	private final String last;

	private final String first;

	private final String middle;

	public Person(String last, String first, String middle) {
		this.last = Objects.requireNonNull(last);
		this.first = Objects.requireNonNull(first);
		this.middle = middle;
	}

	public String getLast() {
		return last;
	}

	public String getFirst() {
		return first;
	}

	public String getMiddle() {
		return middle;
	}

	public boolean hasMiddle() {
		return middle != null;
	}

	public String getFullName() {
		return first + middleWithLeadingSpace() + " " + last;
	}

	public String getFormalName() {
		return last + ", " + first + middleWithLeadingSpace();
	}

	private String middleWithLeadingSpace() {
		return hasMiddle() ? " " + middle : "";
	}
}
