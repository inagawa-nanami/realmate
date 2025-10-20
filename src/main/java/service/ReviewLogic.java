package service;

import java.sql.SQLException;
import java.util.List;

import dao.ReviewsDAO;
import model.Review;

public class ReviewLogic {
	private ReviewsDAO DAO = new ReviewsDAO();
	
	//登録
    public boolean regist(Review review) throws SQLException {
        return DAO.insert(review);
    }
    
    //全件取得
   public List<Review> getAllReviews() {
       return DAO.findAll();
   }
   
   public Review getReviewById(int id) {
	    return DAO.findById(id);
	}

    
}
