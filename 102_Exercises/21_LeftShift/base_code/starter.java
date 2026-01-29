/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		String[] tvChars = {
			"Walter White", "Jesse Pinkman", "Saul Goodman", "Rick Grimes",
			"Eleven", "Michael Scott", "Dwight Schrute", "Jim Halpert",
			"Leslie Knope", "Ron Swanson", "Ted Lasso", "BoJack Horseman",
			"Homer Simpson", "Bart Simpson", "Peter Griffin", "Stewie Griffin",
			"Sheldon Cooper", "Geralt (Netflix)", "Wednesday Addams", "Joe Goldberg"
		};

		System.out.println("---------------------------------------------");
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		leftShift(tvChars);
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		
		
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		leftShift(tvChars, 5);
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		
	}

	public static void printArray(String[] arr){
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + ", ");
		}
		System.out.println("");
	}

	public static void leftShift(String [] arr){
		String first = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (i + 1 >= arr.length) {
				arr[i] = first;
			}
			else {
				arr[i] = arr[i + 1];
			}
		}
	}

	public static void leftShift(String [] arr, int num){
		String [] overflow = new String[num];
		for (int i = 0; i < num; i++) {
			overflow[i] = arr[i];
		}
		
		for (int i = 0; i < arr.length; i++) {
			if (i + num >= arr.length) {
				arr[i] = overflow[num - (arr.length - i)];
			}
			else {
				arr[i] = arr[i + num];
			}
		}
	}
}
