package ex3;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static ex3.Expression.binary;
import static ex3.Expression.constant;

public class ExpressionTest {

	@Test
	public void testConstant() {
		Expression e = constant(-43);

		assertEquals(-43, e.evaluate());
	}
	@Test
	public void testAddition() {
		Expression e = binary('+', constant(100), constant(-100));
		assertEquals(0, e.evaluate());
	}
	@Test
	public void testSubtraction() {
		Expression e = binary('-', constant(100), constant(-100));
		assertEquals(200, e.evaluate());
	}
	@Test
	public void testMultiplication() {
		Expression e = binary('*', constant(100), constant(-100));
		assertEquals(-10000, e.evaluate());
	}
	@Test
	public void testDivision() {
		Expression e = binary('/', constant(100), constant(-100));
		assertEquals(-1, e.evaluate());
	}
	@Test
	public void testComplexExpression() {
		// 1+2-3*4/5
		Expression e = binary('-',
				binary('+', constant(1), constant(2)),
				binary('/', binary('*', constant(3), constant(4)), constant(5)));
		assertEquals(1, e.evaluate());
	}
	@Test(expected = IllegalArgumentException.class)
	public void testUnknownOperatorIsRejected() {
		binary('%', constant(1), constant(2));
	}

}
