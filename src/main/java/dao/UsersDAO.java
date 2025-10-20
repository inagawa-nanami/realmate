package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.User;

public class UsersDAO {
	
	//ログインロジック用
	public User findByLogin(User user) {
		
		try(Connection conn = DBManager.getConnection()) {
			String sql ="SELECT id,name,password FROM users WHERE name=? AND password=?";
			PreparedStatement pStmt = conn.prepareStatement(sql);
            pStmt.setString(1, user.getName());
            pStmt.setString(2, user.getPassword());

            ResultSet rs = pStmt.executeQuery();
            
            if (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String password = rs.getString("password");
                user = new User(id, name, password);
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
        return user;
    }
	
}
