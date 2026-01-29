/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		System.out.print("Give the lower number in a random range - ");
		int lower = sc.nextInt();
		System.out.print("Give the higher number in a random range - ");
		int higher = sc.nextInt();
		
		if (lower < higher) {
			System.out.print("Here are numbers in the range: ");
			System.out.print((int)(Math.random() * (higher - lower)) + lower);
			System.out.print(", ");
			System.out.print((int)(Math.random() * (higher - lower)) + lower);
			System.out.print(", ");
			System.out.print((int)(Math.random() * (higher - lower)) + lower);
			System.out.print(", ");
			System.out.print((int)(Math.random() * (higher - lower)) + lower);
			System.out.print(", ");
			System.out.print((int)(Math.random() * (higher - lower)) + lower);
			System.out.println("");
		}
		else {
			System.out.println("The last number should be higher than the first number");
		}
	}
}
