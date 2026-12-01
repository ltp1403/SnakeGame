package model;

public class GameBoard {
	private final int cols;
	private final int rows;
	
	public GameBoard(int cols, int rows) {
		this.cols=cols;
		this.rows=rows;
	}
	
	public int getCols() {
		return cols;
	}
	public int getRows() {
		return rows;
	}
	
	public boolean isInside(Position p) {
		return p.getX()>=0 && p.getX()<cols && p.getY()>=0 && p.getY()<rows;
	}
}

