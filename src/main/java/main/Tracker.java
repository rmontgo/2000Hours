package main;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.util.Hashtable;

public class Tracker {
	private Hashtable<String, ExerciseBook> scale_books;
	private Hashtable<String, ExerciseBook> etude_books;
	private Hashtable<String, MusicPiece> working_progress;
	private Hashtable<String, MusicPiece> finished_pieces;
	private Hashtable<LocalDate, PracticeSession> practice_sessions;
	
	public static void main(String[] args) {

	}

}
