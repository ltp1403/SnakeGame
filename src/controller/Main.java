package controller;

import model.*;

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
		
		//
		Food f= new BonusFood(new Position(7, 6));
		System.out.println(f.getName()+": +"+f.getScore()+" diem");
	}

}
