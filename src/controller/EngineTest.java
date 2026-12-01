package controller;

import model.GameBoard;

public class EngineTest {
	public static void main(String[] args) {
		GameEngine g= new GameEngine(new GameBoard(10, 10));
		System.out.println("Dau ran: "+g.getSnake().getHead());
		System.out.println("Moi: "+g.getFood().getName()+" tai "+g.getFood().getPosition());
		
		//Cho rắn sang phải cho đến khi chạm tường
		int tick=0;
		while (!g.isGameOver() && tick<50) {
			g.update();
			tick++;
		}
		System.out.println("Sau "+tick+" tick, game over= "+g.isGameOver());
		System.out.println("Diem: "+g.getScore());
	}
}
