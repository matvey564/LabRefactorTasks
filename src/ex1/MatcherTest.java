package ex1;

import org.junit.Test;
import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;


public class MatcherTest {

	@Test
	public void testMatch() {
		Matcher matcher = new Matcher();

		int[] expected = new int[] { 10, 50, 30, 98 };
		int clipLimit = 100;
		int delta = 5;

		int[] actual = new int[] { 12, 55, 25, 110 };

		assertTrue(matcher.match(expected, actual, clipLimit, delta));

		actual = new int[] { 10, 60, 30, 98 };
		assertFalse(matcher.match(expected, actual, clipLimit, delta));

		actual = new int[] { 10, 50, 30 };
		assertFalse(matcher.match(expected, actual, clipLimit, delta));
	}

	@Test
	public void testMatchDoesNotModifyInput() {
		int[] actual = new int[] { 12, 55, 25, 110 };

		new Matcher().match(new int[] { 10, 50, 30, 98 }, actual, 100, 5);

		assertArrayEquals(new int[] { 12, 55, 25, 110 }, actual);
	}
}
