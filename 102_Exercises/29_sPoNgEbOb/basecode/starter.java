/*
	Author:
	Date:
*/
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("What would you like to Spongebob-ify?: ");
		String input = sc.nextLine();
		
		String output = "";
		Boolean upper = false;
		
		for (int i = 0; i < input.length(); i++) {
			if (input.substring(i, i + 1).equals(" ")) {
				output += " ";
				upper = false;
			}
			else {
				if (!upper) {
					output += input.substring(i, i + 1).toLowerCase();
				}
				else {
					output += input.substring(i, i + 1).toUpperCase();
				}
				upper = !upper;
			}
		}
		
		System.out.println(output);
	}
}
