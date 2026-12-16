import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.BorderLayout;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.WindowEvent;

public class MainFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JMenuBar menuBar;
	private JMenu mnFile, mnGame, mnConfig, mnNewGame;
	private JMenuItem mntmGame8x8, mntmGame16x16, mntmGame24x24, mntmPlay, mntmStop;
	private JMenuItem mntmLoad, mntmSave, mntmExit, mntmBackground, mntmForeground;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainFrame frame = new MainFrame();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	private void configMenuBar() {
		menuBar = new JMenuBar();
		menuBar.setFont(new Font("Segoe UI", Font.BOLD, 14));
		setJMenuBar(menuBar);

		mnFile = new JMenu("File");
		mnGame = new JMenu("Game");
		mnConfig = new JMenu("Config");
		mnNewGame = new JMenu("New");

		menuBar.add(mnFile);
		menuBar.add(mnGame);
		menuBar.add(mnConfig);

		mntmLoad = new JMenuItem("Load");
		mntmSave = new JMenuItem("Save");
		mntmExit = new JMenuItem("Exit");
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

		mntmPlay = new JMenuItem("Play");
		mntmStop = new JMenuItem("Stop");
		mnGame.add(mntmPlay);
		mnGame.add(mntmStop);

		mntmBackground = new JMenuItem("Background");
		mntmForeground = new JMenuItem("Foreground");
		mnConfig.add(mntmForeground);
		mnConfig.add(mntmBackground);
	}
	
	public MainFrame() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		setTitle("Game of life");
		
		contentPane = new JPanel();
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		configMenuBar();
	}

}
