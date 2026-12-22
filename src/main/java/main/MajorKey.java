package main;

public enum MajorKey {
	C_MAJOR("C"),
	C_SHARP_MAJOR("C#"),
	D_MAJOR("D"),
	D_SHARP_MAJOR("D#"),
	E_MAJOR("E"),
	F_MAJOR("F"),
	F_SHARP_MAJOR("F#"),
	G_MAJOR("G"),
	G_SHARP_MAJOR("G#"),
	A_MAJOR("A"),
	A_SHARP_MAJOR("A#"),
	B_MAJOR("B");
	
	private final String key;
	
	MajorKey(String key){
		this.key = key + " Major";
	}
	
	public String toString() {
		return this.key;
	}
}
