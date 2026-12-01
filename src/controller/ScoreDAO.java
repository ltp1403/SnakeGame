package controller;

import java.io.*;
import java.sql.*;
import java.util.*;

import model.ScoreRecord;

public class ScoreDAO {
	private Connection connect() throws SQLException {
	    Properties props = new Properties();
	    try (FileInputStream fis = new FileInputStream("db.properties")) {
	        props.load(fis);
	    } catch (IOException e) {
	        throw new SQLException("Khong tim thay file db.properties", e);
	    }
	    String url = props.getProperty("url").trim();
	    String user = props.getProperty("user").trim();
	    String password = props.getProperty("password").trim();
	    return DriverManager.getConnection(url, user, password);
	}

	public ScoreDAO() {
		try (Connection c = connect(); Statement st = c.createStatement()) {
			st.execute("IF OBJECT_ID('scores','U') IS NULL " + "CREATE TABLE scores ("
					+ "id INT IDENTITY(1, 1) PRIMARY KEY," + "player NVARCHAR(100) NOT NULL," + "score INT NOT NULL,"
					+ "length INT NOT NULL," + "food_eaten INT NOT NULL," + "played_at DATETIME DEFAULT GETDATE())");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void insert(String player, int score, int length, int foodEaten) {
		String sql = "INSERT INTO scores(player, score, length, food_eaten) VALUES(?,?,?,?)";
		try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, player);
			ps.setInt(2, score);
			ps.setInt(3, length);
			ps.setInt(4, foodEaten);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void updatePlayer(int id, String newName) {
		String sql = "UPDATE scores SET player = ? WHERE id = ?";
		try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, newName);
			ps.setInt(2, id);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void delete(int id) {
		try (Connection c = connect(); PreparedStatement ps = c.prepareStatement("DELETE FROM scores WHERE id = ?")) {
			ps.setInt(1, id);
			ps.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public List<ScoreRecord> search(String keyword) {
		List<ScoreRecord> list = new ArrayList<>();
		String sql = "SELECT * FROM scores WHERE player LIKE ? ORDER BY score DESC, id DESC";
		try (Connection c = connect(); PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, "%" + keyword + "%");
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				list.add(new ScoreRecord(rs.getInt("id"), rs.getString("player"), rs.getInt("score"),
						rs.getInt("length"), rs.getInt("food_eaten"), rs.getString("played_at")));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return list;
	}

	public int getHighScore() {
		try (Connection c = connect();
				Statement st = c.createStatement();
				ResultSet rs = st.executeQuery("SELECT MAX(score) FROM scores")) {

			if (rs.next())
				return rs.getInt(1);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return 0;
	}
}
