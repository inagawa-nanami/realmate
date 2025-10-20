package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import model.Review;
import model.User;
import service.ReviewLogic;


@WebServlet("/Review")
public class ReviewServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    private ReviewLogic Logic = new ReviewLogic();
	
	
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
		
        if ("regist".equals(action)) {
            // 投稿ページへ
            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/review.jsp");
            dispatcher.forward(request, response);
        } else if ("list".equals(action)) {
            // 一覧ページへ
            List<Review> reviewList = Logic.getAllReviews();
            request.setAttribute("reviewList", reviewList);
            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/reviewList.jsp");
            dispatcher.forward(request, response);
        } else if ("detail".equals(action)) {
            // 詳細ページへ
            String idStr = request.getParameter("id");
            int id = Integer.parseInt(idStr);
            Review review = Logic.getReviewById(id); 
            request.setAttribute("review", review);

            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/reviewDetail.jsp");
            dispatcher.forward(request, response);
        } else {
            // デフォルト（例: TOPに戻す）
            response.sendRedirect(request.getContextPath() + "/top.jsp");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // セッションからログイン中ユーザーを取得
        HttpSession session = request.getSession(false);
        User user = (User) session.getAttribute("user"); 
        // ログインしていない場合の安全対策
        if (user == null) {
            response.sendRedirect(request.getContextPath() + "/Login");
            return;
        }

        int user_id = user.getId();
	    
        // 入力内容を取得
        request.setCharacterEncoding("UTF-8");
        String title = request.getParameter("title");
        String genre = request.getParameter("genre");
        String year = request.getParameter("year");
        String comment = request.getParameter("comment");
		
        // Reviewオブジェクトにまとめる
        Review review = new Review(user_id, title, genre, year, comment);
		
        try {
            boolean success = Logic.regist(review);
            if (success) {
                session.removeAttribute("review");
                // 登録完了ページへ
                RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/reviewResult.jsp");
                dispatcher.forward(request, response);
            } else {
                request.setAttribute("error", "登録できません。内容を確認してください。");
                // 登録ページへ戻す
                RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/jsp/regist.jsp");
                dispatcher.forward(request, response);
            }
        } catch (SQLException e) {
            throw new ServletException("登録中にエラーが発生しました", e);
        }
    }

}
