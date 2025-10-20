package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Review;

public class ReviewsDAO {
	
  	//レビュー登録
	public boolean insert(Review review) throws SQLException {
	    Connection conn = null;
	    PreparedStatement ps = null;
	    try {
	        conn = DBManager.getConnection();
	        // id は自動採番なので入れない
	        String sql = "INSERT INTO reviews(user_id,title,genre,year,comment,created_at) VALUES(?,?,?,?,?,NOW())";
	        ps = conn.prepareStatement(sql);
	        ps.setInt(1, review.getUser_id());
	        ps.setString(2, review.getTitle());
	        ps.setString(3, review.getGenre());
	        ps.setString(4, review.getYear());
	        ps.setString(5, review.getComment());
	        // created_at は DB 側の NOW() に任せるから不要
	        int r = ps.executeUpdate();
	        return (r == 1);
	    } finally {
	        if (ps != null) try { ps.close(); } catch(Exception e){}
	        if (conn != null) try { conn.close(); } catch(Exception e){}
	    }
	}
  	
  	//レビューをすべて取得
  	public List<Review>findAll(){
  		List<Review> reviewList = new ArrayList<>();
  		String sql = "SELECT id,user_id,title,genre,year,comment,created_at FROM reviews";
  		
  		try (Connection conn = DBManager.getConnection();   // DBに接続
  	             PreparedStatement pStmt = conn.prepareStatement(sql); // SQLを準備
  	             ResultSet rs = pStmt.executeQuery()) { // SQLを実行し、結果を取得

  	            // 結果セットから1件ずつ取り出す
  	            while (rs.next()) {           	
  	            	Review review = new Review(
  	            			rs.getInt("id"),
  	            		    rs.getInt("user_id"),
  	            		    rs.getString("title"),
  	            		    rs.getString("genre"),
  	            		    rs.getString("year"),
  	            		    rs.getString("comment"),
  	            		    rs.getString("created_at")
  	                    );
  	                    reviewList.add(review);
  	                }
        } catch (SQLException e) {
            e.printStackTrace();
            return null; // 例外発生時は null を返す
        }

        return reviewList;
    }
  	
  	//一件取得
  	public Review findById(int id) {
  	    String sql = "SELECT id, user_id, title, genre, year, comment, created_at FROM reviews WHERE id = ?";
  	    try (Connection conn = DBManager.getConnection();
  	         PreparedStatement ps = conn.prepareStatement(sql)) {
  	        ps.setInt(1, id);
  	        try (ResultSet rs = ps.executeQuery()) {
  	            if (rs.next()) {
  	                return new Review(
  	                    rs.getInt("id"),
  	                    rs.getInt("user_id"),
  	                    rs.getString("title"),
  	                    rs.getString("genre"),
  	                    rs.getString("year"),
  	                    rs.getString("comment"),
  	                    rs.getString("created_at")
  	                );
  	            }
  	        }
  	    } catch (SQLException e) {
  	        e.printStackTrace();
  	    }
  	    return null;
  	}
}
