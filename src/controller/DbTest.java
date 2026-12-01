package controller;

import model.ScoreRecord;

public class DbTest {

	public static void main(String[] args) {
		ScoreDAO dao= new ScoreDAO();
		dao.insert("Phuong", 120, 8, 12);
		dao.insert("An", 80, 6, 8);
		for (ScoreRecord r : dao.search("")) {
			System.out.println(r.getId()+" | "+r.getPlayerName()
					+" | "+r.getScore()+" | "+r.getPlayedAt());
		}
		System.out.println("Diem cao nhat: "+dao.getHighScore());
	}

}
