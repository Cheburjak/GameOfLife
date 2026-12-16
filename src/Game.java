import java.util.concurrent.ThreadLocalRandom;

public class Game {
	private int size;
	private boolean[][] front, back;
	
	public Game(int size) {
		this.size = size;
		front = new boolean[size][size];
		back = new boolean[size][size];
		front[0][0] = true;
		front[0][size-1] = true;
		front[size-1][0] = true;
		front[size-1][size-1] = true;
		
	}

	public	int getSize() {
		return size;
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
		int row = ThreadLocalRandom.current().nextInt(size);
		int col = ThreadLocalRandom.current().nextInt(size);
		
		front[row][col] = ThreadLocalRandom.current().nextBoolean();
	}
	
	private void swap() {
		boolean[][] t = front;
		front = back;
		back = t;
	}
}
