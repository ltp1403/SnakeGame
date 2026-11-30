package model;

public class PoisonFood extends Food {
	public PoisonFood(Position poisition) {
		super(poisition);
	}
	
	@Override 
	public int getScore() {
		return -20;
	}
	@Override
	public int getGrowth() {
		return -1;
	}
	@Override
	public String getName() {
		return "Moi doc";
	}
}
