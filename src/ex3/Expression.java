package ex3;

public abstract class Expression {

	public static Expression constant(int value) {
		return new Constant(value);
	}

	public static Expression binary(char symbol, Expression left, Expression right) {
		return new BinaryExpression(Operator.fromSymbol(symbol), left, right);
	}

	public abstract int evaluate();
}
