package ex3;

import java.util.function.IntBinaryOperator;

enum Operator {
	ADD('+', (a, b) -> a + b),
	SUBTRACT('-', (a, b) -> a - b),
	MULTIPLY('*', (a, b) -> a * b),
	DIVIDE('/', (a, b) -> a / b);

	private final char symbol;

	private final IntBinaryOperator function;

	Operator(char symbol, IntBinaryOperator function) {
		this.symbol = symbol;
		this.function = function;
	}

	int apply(int left, int right) {
		return function.applyAsInt(left, right);
	}

	static Operator fromSymbol(char symbol) {
		for (Operator operator : values())
			if (operator.symbol == symbol)
				return operator;
		throw new IllegalArgumentException("Unknown operator: " + symbol);
	}
}
