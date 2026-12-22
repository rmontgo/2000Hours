package main;

import java.time.LocalDate;
import java.util.ArrayList;

public class PracticeSession {
	private static int next_id = 1;

	private int id;
	private LocalDate practice_date;
	private ArrayList<PracticedScale> scales;
	private ArrayList<PracticedEtude> etudes;
	private ArrayList<String> pieces;
	private double time_practiced;
	
	public PracticeSession() {
		this.id = next_id;
		this.scales = new ArrayList<PracticedScale>();
		this.etudes = new ArrayList<PracticedEtude>();
		this.pieces = new ArrayList<String>();
		
		next_id++;
	}
	
//	Add a PracticedScale to this PracticeSession with a given title and key
	public void addScale(String book_title, MajorKey scale_key) {
		PracticedScale scale = new PracticedScale(book_title, scale_key);
		this.scales.add(scale);
	}
	
//	Add a PracticedEtude to this PracticeSession with a given title and etude name
	public void addEtude(String book_title, String etude_title) {
		PracticedEtude etude = new PracticedEtude(book_title, etude_title);
		this.etudes.add(etude);
	}
	
//	Add a piece to this PracticeSession given its title
	public void addPiece(String piece_title) {
		this.pieces.add(piece_title);
	}
	
//	Set the total time practiced during this PracticeSession
	public void setTimePracticed(double time) {
		this.time_practiced = time;
	}
	
//	Set the date that some practice occurred
	public void setDate(LocalDate date) {
		this.practice_date = date;
	}
	
//	Return this PracticeSession's date
	public LocalDate getDate() {
		return this.practice_date;
	}
}
