package model;

public class NormalFood extends Food {
	public NormalFood(Position position) {
		super(position);
	}
	
	@Override 
	public int getScore() {
		return 10;
	}
	@Override 
	public int getGrowth() {
		return 1;
	}
	@Override 
	public String getName() {
		return "Moi thuong";
	}
}
