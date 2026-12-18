import java.util.Random;
import java.io.File;
import java.io.FileNotFoundException;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.Timer;
import javax.swing.JOptionPane;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.JColorChooser;

import java.awt.EventQueue;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.ButtonGroup;

public class MainFrame extends JFrame {

	private final static int DELAY_X1 = 150;
	private final static int DELAY_X2 = 100;
	private final static int DELAY_X3 = 75;
	
	private final MainFrame frame;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JMenuBar menuBar;
	private JMenu mnFile, mnGame, mnConfig, mnNewGame;
	private JMenuItem mntmGame8x8, mntmGame16x16, mntmGame24x24, mntmPlay, mntmStop;
	private JMenuItem mntmLoad, mntmSave, mntmExit, mntmBackground, mntmForeground;
	private JMenuItem mntmReset;
	private JCheckBoxMenuItem chckbxmntmGrid;
	private JPanel pBoard;
	private Timer timer;

	private Game game;
	private Color background = Color.WHITE;
	private Color foreground = Color.RED;
	private Color grid = Color.BLACK;
	private double cellW, cellH;
	private State state;
	private int delay = 150;
	private boolean hasGrid = true;
	private JMenu mnSpeed;
	private JRadioButtonMenuItem rdbtnmntmSpeedX1;
	private JRadioButtonMenuItem rdbtnmntmSpeedX2;
	private JRadioButtonMenuItem rdbtnmntmSpeedX3;
	private final ButtonGroup buttonGroup = new ButtonGroup();

	private enum State {
		PLAY, STOP
	}

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainFrame frame = new MainFrame();
					frame.setLocationRelativeTo(null);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	private void configNewGameMenu() {
		mntmGame8x8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				saveThisGame();
				game = new Game(8);
				state = State.STOP;
			}
		});
		mntmGame16x16.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				saveThisGame();
				game = new Game(16);
				state = State.STOP;
			}
		});
		mntmGame24x24.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				saveThisGame();
				game = new Game(24);
				state = State.STOP;
			}
		});
	}

	private void configGameMenu() {
		mntmPlay.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				state = State.PLAY;
			}
		});
		mntmStop.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				state = State.STOP;
			}
		});
	}

	private void configColorMenu() {
		mntmForeground.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color initialColor = foreground;
				Color chosen = JColorChooser.showDialog(null, "Change foreground color", initialColor);
				if (chosen != null) {
					foreground = chosen;
					pBoard.repaint();
				}
			}
		});

		mntmBackground.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color initialColor = background;
				Color chosen = JColorChooser.showDialog(null, "Change background color", initialColor);
				if (chosen != null) {
					background = chosen;
					pBoard.repaint();
				}
			}
		});
	}

	private void saveThisGame() {
		if (game.isSaved()) {
			return;
		}
		if (JOptionPane.showConfirmDialog(null, "Save this game?", "Confirm",
				JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
			fileSelectAndSave();
		}
	}

	private void fileSelectAndSave() {
		JFileChooser chooser = new JFileChooser();
		chooser.setDialogTitle("Save game");
		chooser.setFileFilter(new FileNameExtensionFilter("Game file (*.game)", "game"));

		int result = chooser.showSaveDialog(null);

		if (result == JFileChooser.APPROVE_OPTION) {
			File file = chooser.getSelectedFile();
			if (!file.getName().toLowerCase().endsWith(".game")) {
				file = new File(file.getAbsolutePath() + ".game");
			}

			try {
				game.saveToFile(file.getAbsolutePath());
			} catch (FileNotFoundException e) {
				JOptionPane.showMessageDialog(null, "File write error!", "Error", JOptionPane.ERROR_MESSAGE);
			}

		}
	}

	private void fileSelectAndLoad() {
		saveThisGame();

		JFileChooser chooser = new JFileChooser();
		chooser.setDialogTitle("Load game");
		chooser.setFileFilter(new FileNameExtensionFilter("Game file (*.game)", "game"));

		int result = chooser.showOpenDialog(null);
		if (result == JFileChooser.APPROVE_OPTION) {
			File file = chooser.getSelectedFile();
			if (file != null && file.exists() && file.isFile()) {
				try {
					game = Game.loadFromFile(file.getAbsolutePath());
					state = State.PLAY;
				} catch (FileNotFoundException e) {
					JOptionPane.showMessageDialog(null, "File read error!", "Error", JOptionPane.ERROR_MESSAGE);
				}
			}
		}
	}

	private void configBoard() {
		pBoard = new JPanel() {
			@Override
			protected void paintComponent(Graphics g) {
				super.paintComponent(g);
				g.setColor(background);
				g.fillRect(0, 0, getWidth(), getHeight());

				Graphics2D g2 = (Graphics2D) g;
				int size = game.getSize();

				int width = getWidth();
				int height = getHeight();

				cellW = width / (float) size;
				cellH = height / (float) size;

				g2.setColor(foreground);
				for (int row = 0; row < size; row++) {
					for (int col = 0; col < size; col++) {
						if (game.getCell(row, col)) {
							g2.fillRect((int) (col * cellW), (int) (row * cellH), (int) (cellW), (int) (cellH));
						}
					}
				}

				if (hasGrid) {
					g2.setColor(grid);
					g2.setStroke(new BasicStroke(1f));
					for (int i = 1; i < size; i++) {
						g2.drawLine(0, (int) (i * cellH), width, (int) (i * cellH));
						g2.drawLine((int) (i * cellW), 0, (int) (i * cellW), height);
					}

				}
			}
		};

		pBoard.addMouseListener(new MouseAdapter() {

			@Override
			public void mouseClicked(MouseEvent e) {
				int row = (int) (e.getY() / cellH);
				int col = (int) (e.getX() / cellW);
				game.setCell(row, col, !game.getCell(row, col));
				pBoard.repaint();
			}

		});

		contentPane.add(pBoard, BorderLayout.CENTER);
	}

	private void configMenuBar() {
		menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		mnFile = new JMenu("File");
		mnGame = new JMenu("Game");
		mnConfig = new JMenu("Config");
		mnNewGame = new JMenu("New");

		menuBar.add(mnFile);
		menuBar.add(mnGame);
		menuBar.add(mnConfig);

		mntmLoad = new JMenuItem("Load");
		mntmLoad.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				fileSelectAndLoad();
			}
		});
		mntmSave = new JMenuItem("Save");
		mntmSave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				fileSelectAndSave();
			}
		});
		mntmExit = new JMenuItem("Exit");
		mntmExit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				saveThisGame();
				frame.dispose();
			}
		});
		mnFile.add(mntmLoad);
		mnFile.add(mntmSave);
		mnFile.add(mntmExit);

		mntmGame8x8 = new JMenuItem("8x8");
		mntmGame16x16 = new JMenuItem("16x16");
		mntmGame24x24 = new JMenuItem("24x24");
		mnGame.add(mnNewGame);
		mnNewGame.add(mntmGame8x8);
		mnNewGame.add(mntmGame16x16);
		mnNewGame.add(mntmGame24x24);
		configNewGameMenu();

		mntmPlay = new JMenuItem("Play");
		mntmStop = new JMenuItem("Stop");
		mntmReset = new JMenuItem("Reset");
		mntmReset.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				game.reset();
			}
		});

		mnGame.add(mntmReset);
		mnGame.add(mntmPlay);
		mnGame.add(mntmStop);
		configGameMenu();

		mntmBackground = new JMenuItem("Background");
		
		mnSpeed = new JMenu("Speed");
		mnConfig.add(mnSpeed);
		
		rdbtnmntmSpeedX1 = new JRadioButtonMenuItem("x1");
		buttonGroup.add(rdbtnmntmSpeedX1);
		rdbtnmntmSpeedX1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				timer.setDelay(DELAY_X1);
			}
		});
		rdbtnmntmSpeedX1.setSelected(true);
		mnSpeed.add(rdbtnmntmSpeedX1);
		
		rdbtnmntmSpeedX2 = new JRadioButtonMenuItem("x2");
		buttonGroup.add(rdbtnmntmSpeedX2);
		rdbtnmntmSpeedX2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				timer.setDelay(DELAY_X2);
			}
		});
		mnSpeed.add(rdbtnmntmSpeedX2);
		
		rdbtnmntmSpeedX3 = new JRadioButtonMenuItem("x3");
		buttonGroup.add(rdbtnmntmSpeedX3);
		rdbtnmntmSpeedX3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				timer.setDelay(DELAY_X3);
			}
		});
		mnSpeed.add(rdbtnmntmSpeedX3);
		mntmForeground = new JMenuItem("Cell color");
		mnConfig.add(mntmForeground);
		mnConfig.add(mntmBackground);

		chckbxmntmGrid = new JCheckBoxMenuItem("Grid");
		chckbxmntmGrid.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				hasGrid = chckbxmntmGrid.isSelected();
			}
		});
		chckbxmntmGrid.setSelected(true);
		mnConfig.add(chckbxmntmGrid);
		configColorMenu();
	}

	public MainFrame() {
		frame = this;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 617, 435);
		setTitle("Game of life");
		contentPane = new JPanel();
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		game = new Game(16);
		state = State.STOP;

		configBoard();
		configMenuBar();

		timer = new Timer(DELAY_X1, _ -> {
			if (state == State.PLAY) {
				game.next();
			}
			pBoard.repaint();
		});
		timer.setInitialDelay(0);
		timer.setRepeats(true);
		timer.start();
	}

}
