package model;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Snake {
	private final LinkedList<Position> body= new LinkedList<>();
	private Direction direction= Direction.RIGHT;
	private Direction nextDirection= Direction.RIGHT;
	private boolean growPending= false;
	
	public Snake(Position start, int length) {
		for (int i=0; i<length; i++) {
			body.add(new Position(start.getX()-i, start.getY()));
		}
	}
	
	public void changeDirection(Direction d) {
		if (d!= direction.opposite()) 
			nextDirection= d;
	}
	
	public void move() {
		direction= nextDirection;
		body.addFirst(getHead().move(direction));
		if (growPending) 
			growPending= false;
		else
			body.removeLast();
	}
	
	public void grow() {
		growPending= true;
	}
	public Position getHead() {
		return body.getFirst();
	}
	public List<Position> getBody() {
		return Collections.unmodifiableList(body);
	}
	
	public boolean hitsItself() {
		Position head= getHead();
		for (int i=1; i<body.size(); i++) {
			if (body.get(i).equals(head))
				return true;
		}
		return false;
	}
	
	public boolean occupies(Position p) {
		return body.contains(p);
	}
	
	public void shrink() {
		if (body.size()>1) 
			body.removeLast();
	}

}
