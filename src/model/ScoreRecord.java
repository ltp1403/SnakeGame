package model;

public class ScoreRecord {
	private final int id;
	private final String playerName;
	private final int score;
	private final int length;
	private final int foodEaten;
	private final String playedAt;
	
	public ScoreRecord(int id, String playerName, int score, int length, int foodEaten, String playedAt) {
		this.id=id;
		this.playerName=playerName;
		this.score=score;
		this.length=length;
		this.foodEaten=foodEaten;
		this.playedAt=playedAt;
	}
	public int getId() {
		return id;
	}
	public String getPlayerName() {
		return playerName;
	}
	public int getScore() {
		return score;
	}
	public int getLength() {
		return length;
	}
	public int getFoodEaten() {
		return foodEaten;
	}
	public String getPlayedAt() {
		return playedAt;
	}
}
