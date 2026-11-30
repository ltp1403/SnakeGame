package controller;

import model.Direction;
import model.Position;
import model.Snake;

public class Main {
	public static void main(String[] args) {
		Snake s= new Snake(new Position(5, 5), 3);
		System.out.println(s.getBody());
		s.move();
		System.out.println(s.getBody());
		s.grow();
		s.changeDirection(Direction.DOWN);
		s.move();
		System.out.println(s.getBody());
		System.out.println("Tu can: "+ s.hitsItself());
	}

}
