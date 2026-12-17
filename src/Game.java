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

	public Game(int size) {
		this.size = size;
		front = new boolean[size][size];
		back = new boolean[size][size];
//		front[0][0] = true;
//		front[0][size - 1] = true;
//		front[size - 1][0] = true;
//		front[size - 1][size - 1] = true;

	}

	public int getSize() {
		return size;
	}

	public boolean getCell(int row, int col) {
		return front[row][col];
	}

	public void setCell(int row, int col, boolean value) {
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
	}

	public static Game loadFromFile(String fileName) throws FileNotFoundException {
		File file = new File(fileName);
		try (Scanner scanner = new Scanner(file, StandardCharsets.UTF_8.name())) {
			int size = scanner.nextInt();
			Game game = new Game(size);
			for (int row = 0; row < size; row++) {
				for (int col = 0; col < size; col++) {
					game.setCell(row, col, scanner.nextBoolean());
				}
			}
			return game;
		} 
	}

	public void next() {
	}

	private void swap() {
		boolean[][] t = front;
		front = back;
		back = t;
	}
}
