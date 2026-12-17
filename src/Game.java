import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public class Game {
	private int size;
	private boolean[][] front, back;
	protected boolean[][] initial;
	boolean saved;

	public Game(int size) {
		saved = true;
		this.size = size;
		front = new boolean[size][size];
		back = new boolean[size][size];
		initial = new boolean[size][size];
	}

	public void reset() {
		for (int row = 0; row < size; row++) {
			for (int col = 0; col < size; col++) {
				front[row][col] = initial[row][col];
			}
		}
		saved = true;
	}

	public boolean isSaved() {
		return saved;
	}

	public int getSize() {
		return size;
	}

	public boolean getCell(int row, int col) {
		return front[row][col];
	}

	public void setCell(int row, int col, boolean value) {
		saved = false;
		front[row][col] = value;
	}

	public void saveToFile(String fileName) throws FileNotFoundException {
		try (PrintWriter out = new PrintWriter(
				new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileName), StandardCharsets.UTF_8)))) {
			out.println(size);
			for (int row = 0; row < size; row++) {
				for (int col = 0; col < size; col++) {
					out.print(front[row][col]);
					out.print(" ");
				}
				out.println();
			}
		}
		saved = true;
	}

	public static Game loadFromFile(String fileName) throws FileNotFoundException {
		File file = new File(fileName);
		try (Scanner scanner = new Scanner(file, StandardCharsets.UTF_8.name())) {
			int size = scanner.nextInt();
			Game game = new Game(size);
			for (int row = 0; row < size; row++) {
				for (int col = 0; col < size; col++) {
					game.initial[row][col] = scanner.nextBoolean();
				}
			}
			game.reset();
			return game;
		}
	}

	private int counter(int row, int col) {
		int c = 0;
		for (int i = -1; i <= 1; i++) {
			for (int j = -1; j <= 1; j++) {
				if (front[(row + i + size) % size][(col + j + size) % size]) {
					c++;
				}
			}
		}
		if (front[row][col]) {
			c--;
		}
		return c;
	}

	public void next() {
		for (int row = 0; row < size; row++) {
			for (int col = 0; col < size; col++) {
				int count = counter(row, col);
				boolean cell = false;
				if (!front[row][col] && count == 3) {
					cell = true;
				} else if (front[row][col] && (count >= 2 && count <= 3)) {
					cell = true;
				}
				back[row][col] = cell;
			}
		}
		swap();
	}

	private void swap() {
		boolean[][] t = front;
		front = back;
		back = t;
	}
}
