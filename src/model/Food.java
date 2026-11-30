package model;

public abstract class Food {
	private final Position position;
	
	public Food(Position position) {
		this.position=position;
	}
	
	public Position getPosition() {
		return position;
	}
	
	//Điểm cộng khi ăn 
	public abstract int getScore();
	//Đốt rắn khi ăn
	public abstract int getGrowth();
	//Tên mồi, dùng hiển thị và thống kê
	public abstract String getName();
}
