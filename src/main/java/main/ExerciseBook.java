package main;

// Represents a scale or etude book
public class ExerciseBook {
	private static int next_id = 1;

	private int id;
	private String title;
	private String author;	
	private BookType book_type;
	
	public ExerciseBook(String title, String author, BookType book_type) {
		this.id = next_id;
		this.author = author;
		this.book_type = book_type;
		
		next_id++;
	}
	
//	Get the title of this book
	public String getTitle() {
		return this.title;
	}
	
//	Get the author of this book
	public String getAuthor() {
		return this.author;
	}
	
	// Returns the string value of the book_type attribute
	public String getBookType() {
		return this.book_type.toString();
	}
	
	// Returns a multiline string containing all the content of this ExerciseBook
	public String toString() {
		return this.book_type.toString() + "\n" + "Title: " + this.title + "\n" + "Author: " + this.author;
	}
	
	
}
