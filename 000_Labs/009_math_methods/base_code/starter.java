/*
 *	Author:  James Yap
 *  Date: 8/27/25
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner scanner = new Scanner(System.in);
		System.out.print("First number: ");
		double first = scanner.nextDouble();
		System.out.print("Second number: ");
		double second = scanner.nextDouble();
		
		System.out.println("Max: " + Math.max(first, second));
		System.out.println("Square root of second number: " + Math.sqrt(second));
		System.out.println("First number to the power of the second number: " + Math.pow(first, second));
		
		scanner.close();
	}
}
