package main;

public enum BookType {
	SCALE("Scale"),
	ETUDE("Etude");
	
	private final String book_type;
	
	BookType(String book_type){
		this.book_type = book_type + " Book";
	}
	
	public String toString() {
		return this.book_type;
	}
}
