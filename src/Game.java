public class Game {
	private int size;
	private boolean[][] front, back;

	public Game(int size) {
		front = new boolean[size][size];
		back = new boolean[size][size];
	}

	public boolean getCell(int row, int col) {
		return front[row][col];
	}

	public void setCell(int row, int col, boolean value) {
		front[row][col] = value;
	}

	public void saveToFile(String fileName) {

	}

	public static Game loadFromFile(String fileName) {
		return null;
	}
	
	public void next() {
		
	}
	
	private void swap() {
		boolean[][] t = front;
		front = back;
		back = t;
	}
}
