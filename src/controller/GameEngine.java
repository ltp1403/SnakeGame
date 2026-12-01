package controller;

import java.util.Random;

import model.*;

public class GameEngine {
	private final GameBoard board;
	private final Random random= new Random();
	
	private Snake snake;
	private Food food;
	private int score;
	private int foodEaten;
	private boolean gameOver;
	
	public GameEngine(GameBoard board) {
		this.board=board;
		reset();
	}
	
	public void reset() {
		Position start= new Position(board.getCols()/2, board.getRows()/2);
		snake= new Snake(start, 3);
		score= 0;
		foodEaten= 0;
		gameOver= false;
		spawnFood();
	}
	
	//Mỗi tick gọi hàm này
	public void update() {
		if (gameOver)
			return;
		snake.move();
		Position head= snake.getHead();
	//Chạm tường hoặc tự cắn
		if (!board.isInside(head) || snake.hitsItself()) {
			gameOver= true;
			return;
		}
	//Ăn mồi
		if (head.equals(food.getPosition())) {
			eat(food);
			spawnFood();
		}
	}
	
	private void eat(Food f) {
		score= Math.max(0, score+ f.getScore());
		foodEaten++;
		if (f.getGrowth()>0) {
			for (int i=0; i<f.getGrowth(); i++) {
				snake.grow();
			}
		}
		else {
			for (int i=0; i<-f.getGrowth(); i++) {
				snake.shrink();
			}
		}
	}
	
	//Sinh mồi ngẫu nhiên, loại mồi chọn theo xác suất
	private void spawnFood() {
		Position p;
		do {
			p= new Position(random.nextInt(board.getCols()), random.nextInt(board.getRows()));
		}
		while (snake.occupies(p));
		
		int r= random.nextInt(100);
		if (r<70) 
			food= new NormalFood(p);
		else if (r<90)
			food= new BonusFood(p);
		else
			food= new PoisonFood(p);
	}
	
	public void turn(Direction d) {
		snake.changeDirection(d);
	}
	
	public Snake getSnake() {
		return snake;
	}
	public Food getFood() {
		return food;
	}
	public GameBoard getBoard() {
		return board;
	}
	public int getScore() {
		return score;
	}
	public int getFoodEaten() {
		return foodEaten;
	}
	public boolean isGameOver() {
		return gameOver;
	}
}
