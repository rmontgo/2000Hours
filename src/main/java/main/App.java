package main;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Scanner;

public class App {
	public static void main(String[] args) {
		ExerciseBook book = new ExerciseBook("a", "b", BookType.ETUDE);
		MusicPiece piece = new MusicPiece("a", "b", "7:50");
		inputInt();
		
		
		
	}
	
//	Return a positive integer value
	public static int inputInt() {
		int result = 0;
		String input = "";
		Scanner scanner = new Scanner(System.in);

		do {
			System.out.println("Enter an input: ");
			input = scanner.nextLine();
		} while(!isDigit(input));
		
		if (input.length() > 9) {
			input = input.substring(0, 9);
		}
		
		result = Integer.valueOf(input);
		scanner.close();
		
		return result;
	}
	
//	Check if a string contains only digits. Will return false if it sees a negative number or a decimal
	public static boolean isDigit(String value) {
		if (value.matches("\\d+")) {
			return true;
		} else {
			System.out.println("Invalid input integer. Try again!");
			return false;
		}
	}
	
//	Get a hash table of all an object's instance variables
	public static Hashtable<String, Field> objectFields(Object data_object) {
		Hashtable<String, Field> instance_vars = new Hashtable<String, Field>();
		Field[] fields = data_object.getClass().getDeclaredFields();

		for (Field field: fields ) {
			int modifier = field.getModifiers();
			if (!Modifier.isStatic(modifier) && field.getName() != "id") {
				String key = properCase(field.getName());
				instance_vars.put(key, (Field) field);
			}
		}
		
		return instance_vars;
	}
	
	public static Field selectField(Hashtable<String, Field> fields) {
		int count = 0;
		Scanner scanner = new Scanner(System.in);
		ArrayList<Field> field_list = new ArrayList<Field>();
		
		System.out.println("Select a field: ");
		
		for (String field_name: fields.keySet()) {			
			System.out.println((++count) + ") " + field_name);
			field_list.add(fields.get(field_name ));
		}
		
		int input = scanner.nextInt();
		scanner.close();
		
		Field selected_field = field_list.get(input - 1);
		System.out.println("Selected field: " + properCase(selected_field.getName())); 
		
		return selected_field;
	}
	
//	Convert a snake case string to proper case (AKA title case)
	public static String properCase(String field_name) {
		String[] tokens = field_name.split("_");
		String result = "";
		for (String token: tokens) {
			String fixed = token.substring(0, 1).toUpperCase() + token.substring(1);
			result += fixed + " ";
		}
		
		result = result.strip();
		
		return result;
	}
}
