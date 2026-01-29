/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Give me a number: ");
		int number = sc.nextInt();
		
		System.out.print("Next 5 numbers after " + number + ": ");
		for (int x = 0; x < 5; x++) {
			System.out.print(number + x + 1);
			System.out.print(", ");
		}
		
		System.out.print("\nNext 5 multiples after " + number + ": ");
		for (int x = 0; x < 5; x++) {
			System.out.print(number * (x + 2));
			System.out.print(", ");
		}
		
		System.out.print("\n" + number + " divided by 100: " + (number / 100.0));
		System.out.print("\n" + number + " divided by 10: " + (number / 10.0) + "\n");
	}
}
