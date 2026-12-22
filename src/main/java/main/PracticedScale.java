package main;

public class PracticedScale {
	private String scale_book_title;
	private MajorKey major_key_practiced;
	
	public PracticedScale(String title, MajorKey key) {
		this.scale_book_title = title;
		this.major_key_practiced = key;
	}
	
//	Get the title of the scale book
	public String getScaleBookTitle() {
		return this.scale_book_title;
	}
	
//	Get the major key that was practiced
	public String getKeyPracticed() {
		return this.major_key_practiced.toString();
	}
	
}
