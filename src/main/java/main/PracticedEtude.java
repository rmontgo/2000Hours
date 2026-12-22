package main;

public class PracticedEtude {
	private String book_title;
	private String etude_title;
	
	public PracticedEtude(String book_title, String etude_title) {
		this.book_title = book_title;
		this.etude_title = etude_title;
	}
	
//	Get the title of the etude book
	public String getEtudeBookTitle() {
		return this.book_title;
	}
	
//	Get the name of the etude that was practiced
	public String getEtudeTitle() {
		return this.etude_title;
	}
}
