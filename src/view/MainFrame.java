package view;

import java.awt.*;

import javax.swing.*;

import controller.*;
import model.GameBoard;

public class MainFrame extends JFrame {
	private final GameEngine engine;
	private final GamePanel gamePanel;
	private final JLabel lblInfo= new JLabel();
	private final ScoreDAO dao= new ScoreDAO();
	private int highScore;
	private boolean saved= false;
	
	public MainFrame() {
		super("Snake Game");
		engine= new GameEngine(new GameBoard(24, 20));
		gamePanel= new GamePanel(engine);
		
		//Thanh nút phía trên
		JButton btnStart= new JButton("Start");
		JButton btnPause= new JButton("Pause");
		JButton btnRestart= new JButton("Restart");
		JComboBox<String> cbLevel= new JComboBox<>(new String[] {"De", "Trung binh", "Kho"});
		
		btnStart.addActionListener(e -> gamePanel.start());
		btnPause.addActionListener(e -> { gamePanel.togglePause(); gamePanel.requestFocusInWindow(); });
		btnRestart.addActionListener(e -> gamePanel.restart());
		cbLevel.addActionListener(e -> {
			int[] delays= {200, 130, 70};
			gamePanel.setSpeed(delays[cbLevel.getSelectedIndex()]);
			gamePanel.requestFocusInWindow();
		});
		
		JPanel top= new JPanel(new FlowLayout(FlowLayout.LEFT));
		top.add(btnStart);
		top.add(btnPause);
		top.add(btnRestart);
		top.add(new JLabel("Do kho:"));
		top.add(cbLevel);
		JButton btnRank= new JButton("Bang xep hang");
		btnRank.addActionListener(e -> new RankingDialog(this, dao).setVisible(true));
		top.add(btnRank);
		
		//Thanh thông tin phía dưới
		JPanel bottom= new JPanel(new FlowLayout(FlowLayout.LEFT));
		bottom.add(lblInfo);
		setLayout(new BorderLayout());
		add(top, BorderLayout.NORTH);
		add(gamePanel, BorderLayout.CENTER);
		add(bottom, BorderLayout.SOUTH);
		
		//Cập nhật thông tin 10lần/s
		highScore= dao.getHighScore();
		new javax.swing.Timer(100, e -> updateInfo()).start();
		
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		pack();
		setLocationRelativeTo(null);
		setResizable(false);
		}
		
	private void updateInfo() {
		lblInfo.setText("Diem: "+engine.getScore()
				+"	|	Do dai: "+engine.getSnake().getBody().size()
				+"	|	Da an: "+engine.getFoodEaten()+" moi");
		
		if (engine.isGameOver() && !saved) {
			saved= true;
			String name= JOptionPane.showInputDialog(this,
					"Game over! Diem: "+engine.getScore()+"\nNhap ten de luu");
			if (name!= null && !name.trim().isEmpty()) {
				dao.insert(name.trim(), engine.getScore(), engine.getSnake().getBody().size(), engine.getFoodEaten());
				highScore= dao.getHighScore();
			}
		}
		if (!engine.isGameOver())
			saved= false;
	}
}
