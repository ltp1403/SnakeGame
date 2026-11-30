package model;

public class BonusFood extends Food {
	public BonusFood(Position position) {
		super(position);
	}
	
	@Override
	public int getScore() {
		return 30;
	}
	@Override
	public int getGrowth() {
		return 2;
	}
	@Override
	public String getName() {
		return "Moi vang";
	}
}
