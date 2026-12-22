package main;

import java.util.regex.Pattern;
import java.util.regex.Matcher;

// Represents a piece of music
public class MusicPiece {
	private static int next_id = 1;

	private int id;
	private String title;
	private String composer;
	private int duration;
	
//	Looks for a pattern like "3:30" or "15:27"
	private static final Pattern DURATION_PATTERN = Pattern.compile("^\\d+:\\d+$");
	
//	When the pattern does not match duration pattern, the default of 3 minutes, 30 seconds will be used
	private static final int DEFAULT_DURATION = 210;
	
	public MusicPiece(String title, String author, String duration_str) {
		this.id = next_id;
		this.title = title;
		this.composer = author;
		
//		Duration should be time in seconds
		this.duration = findDuration(duration_str);
		
		next_id++;
	}
	
//	Get the title of this piece
	public String getTitle() {
		return this.title;
	}
	
//	Get the composer of this piece
	public String getComposer() {
		return this.composer;
	}
	
//	Get the duration of this piece in seconds
	public int getDuration() {
		return this.duration;
	}
	
//	Get the duration of this piece as a string
	public String getDurationTime() {
		return durationToString(this.duration);
	}
	
	public String toString() {
		return "MUSIC PIECE\nTitle: " + this.title + "\nComposer: " + this.composer + "\nDuration" + durationToString(this.duration);
	}
	
//	Determine whether the provided duration string matches the required pattern and figure out the duration of the piece. Assign a default value if it does not match the pattern
	private int findDuration(String duration_str) {
		Matcher matcher = DURATION_PATTERN.matcher(duration_str);
		int piece_duration;
		
		if (matcher.matches()) {
			piece_duration = stringToDuration(duration_str); 
		} else {
			piece_duration = DEFAULT_DURATION;
			System.err.println("Invalid duration format detected. A default duration value is being used");
		}
		
		return piece_duration;
	}
		
//	Assumes that the provided duration string is correctly formatted, then calculates the piece duration
	public static int stringToDuration(String duration_str) {
//		Determine how many minutes the piece is
		int colon_index = duration_str.indexOf(":");
		String minutes_text = duration_str.substring(0, colon_index);
		int minute_count = Integer.valueOf(minutes_text);
		
//		Determine how many seconds the piece is
		String seconds_text = duration_str.substring(colon_index + 1);
		int second_count = Integer.valueOf(seconds_text);

		int piece_duration = (60 * minute_count) + second_count;
		
		return piece_duration;
	}
	
//	Convert a duration of seconds into a string formatted as MM:SS. For example, 12:07, or 1:05
	public static String durationToString(int duration) {
		int seconds = duration % 60;
		int minutes = (duration - seconds) / 60;
		
		String duration_str = minutes + ":" + seconds;
		
		return duration_str;
	}
}
