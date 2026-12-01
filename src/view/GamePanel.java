package view;

import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.Timer;
import javax.swing.JPanel;

import controller.GameEngine;
import model.*;

public class GamePanel extends JPanel {
	public static final int CELL= 25;
	
	private final GameEngine engine;
	private Timer timer;
	private boolean paused= false;
	private boolean started= false;
	
	public GamePanel(GameEngine engine) {
		this.engine=engine;
		GameBoard b= engine.getBoard();
		setPreferredSize(new Dimension(b.getCols()*CELL, b.getRows()*CELL));
		setBackground(new Color(30, 30, 30));
		setFocusable(true);
		
		timer= new Timer(150, e-> {
			engine.update();
			repaint();
			if (engine.isGameOver()) 
				timer.stop();
		});
		
		addKeyListener(new KeyAdapter() {
			@Override 
			public void keyPressed(KeyEvent e) {
				switch (e.getKeyCode()) {
				case KeyEvent.VK_UP: case KeyEvent.VK_W: engine.turn(Direction.UP); break;
				case KeyEvent.VK_DOWN: case KeyEvent.VK_S: engine.turn(Direction.DOWN); break;
				case KeyEvent.VK_LEFT: case KeyEvent.VK_A: engine.turn(Direction.LEFT); break;
				case KeyEvent.VK_RIGHT: case KeyEvent.VK_D: engine.turn(Direction.RIGHT); break;
				case KeyEvent.VK_SPACE: togglePause(); break;
				}
			}
		});
	}
	public void start() {
		started= true;
		paused= false;
		timer.start();
		requestFocusInWindow();
	}
	public void togglePause() {
		if (!started || engine.isGameOver())
			return;
		paused= !paused;
		if (paused)
			timer.stop();
		else
			timer.start();
		repaint();
	}
	public void restart() {
		engine.reset();
		start();
		repaint();
	}
	public void setSpeed(int deLayMs) {
		timer.setDelay(deLayMs);
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2= (Graphics2D) g;
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
		//Màu mồi theo loại
		Food f= engine.getFood();
		if (f instanceof BonusFood)
			g2.setColor(Color.YELLOW);
		else if (f instanceof PoisonFood)
			g2.setColor(Color.MAGENTA);
		else 
			g2.setColor(Color.RED);
		g2.fillOval(f.getPosition().getX()*CELL+3, f.getPosition().getY()*CELL+3, CELL-6, CELL-6);
		
		//Rắn sáng hơn đầu
		boolean head= true;
		for (Position p: engine.getSnake().getBody()) {
			g2.setColor(head ? new Color(120, 255, 120): new Color(40, 180, 60));
			g2.fillRoundRect(p.getX()*CELL+1, p.getY()*CELL+1, CELL-2, CELL-2, 8, 8);
			head= false;
		}
		//Thông báo
		g2.setFont(new Font("Arial", Font.BOLD, 24));
		g2.setColor(Color.WHITE);
		if (!started) 
			drawCentered(g2, "Bam Start de choi");
		else if (engine.isGameOver())
			drawCentered(g2, "GAME OVER");
		else if (paused)
			drawCentered(g2, "TAM DUNG");	
	}
	private void drawCentered(Graphics2D g2, String text) {
		FontMetrics fm= g2.getFontMetrics();
		int x= (getWidth()-fm.stringWidth(text))/2;
		int y= getHeight()/2;
		g2.drawString(text, x, y);
	}
	
}
