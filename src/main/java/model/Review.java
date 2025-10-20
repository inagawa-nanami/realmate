package model;

public class Review {
	private int id;
	private int user_id;
	private String title;
	private String genre;
	private String year;
	private String comment;
	private String created_at;
	
	public Review() {}
	public Review(int id,int user_id,String title,String genre,String year,String comment,String created_at) {
		this.id = id;
		this.user_id = user_id;
		this.title = title;
		this.genre = genre;
		this.year = year;
		this.comment = comment;
		this.created_at = created_at;
	}
	
	public Review(int user_id,String title,String genre,String year,String comment) {
		this.user_id = user_id;
		this.title = title;
		this.genre = genre;
		this.year = year;
		this.comment = comment;
	}
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getGenre() {
		return genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getComment() {
		return comment;
	}
	public void setComment(String comment) {
		this.comment = comment;
	}
	public String getCreated_at() {
		return created_at;
	}
	public void setCreated_at(String created_at) {
		this.created_at = created_at;
	}
	
	
	
}
