package ex6;

public class TicTacToe {
	public static final char EMPTY = '-';

	public static final int NO_MOVE = -1;

	private static final int CELLS = 9;

	private static final int[][] WINNING_LINES = {
			{ 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 },
			{ 0, 3, 6 }, { 1, 4, 7 }, { 2, 5, 8 },
			{ 0, 4, 8 }, { 2, 4, 6 }
	};

	private final String board;

	public TicTacToe(String board) {
		if (board.length() != CELLS)
			throw new IllegalArgumentException("Board must have " + CELLS + " cells: " + board);
		this.board = board;
	}

	public String getBoard() {
		return board;
	}

	public int suggestMove(char player) {
		int winningMove = findWinningMove(player);
		return winningMove != NO_MOVE ? winningMove : findFirstEmptyCell();
	}

	public TicTacToe makeMove(int position, char player) {
		if (!isEmpty(position))
			throw new IllegalArgumentException("Cell " + position + " is already taken");
		StringBuilder next = new StringBuilder(board);
		next.setCharAt(position, player);
		return new TicTacToe(next.toString());
	}

	public char winner() {
		for (int[] line : WINNING_LINES)
			if (isCompleteLine(line))
				return board.charAt(line[0]);
		return EMPTY;
	}

	private int findWinningMove(char player) {
		for (int i = 0; i < CELLS; i++)
			if (isEmpty(i) && makeMove(i, player).winner() == player)
				return i;
		return NO_MOVE;
	}

	private int findFirstEmptyCell() {
		for (int i = 0; i < CELLS; i++)
			if (isEmpty(i))
				return i;
		return NO_MOVE;
	}

	private boolean isEmpty(int position) {
		return board.charAt(position) == EMPTY;
	}

	private boolean isCompleteLine(int[] line) {
		char first = board.charAt(line[0]);
		return first != EMPTY
				&& board.charAt(line[1]) == first
				&& board.charAt(line[2]) == first;
	}
}
