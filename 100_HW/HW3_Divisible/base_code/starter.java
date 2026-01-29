/*
 *	Author:
 *  Date:
 * 	Collaborator: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Give one number: ");
		int first = sc.nextInt();
		
		System.out.print("Give me another number: ");
		int second = sc.nextInt();
		
		if ((first % 2.0) == 0) {
			System.out.println(first + " is even");
		}
		else {
			System.out.println(first + " is odd");
		}
		
		if ((second % 2.0) == 0) {
			System.out.println(second + " is even");
		}
		else {
			System.out.println(second + " is odd");
		}
		
		boolean firstIsDivisible = false;
		if ((first % 3) == 0) {
			System.out.println(first + " is divisible by 3");
			firstIsDivisible = true;
		}
		if ((first % 4) == 0) {
			System.out.println(first + " is divisible by 4");
			firstIsDivisible = true;
		}
		if ((first % 5) == 0) {
			System.out.println(first + " is divisible by 5");
			firstIsDivisible = true;
		}
		if (!firstIsDivisible) {
			System.out.println(first + " is not divisible by 3, 4, or 5 :(");
		}
		
		boolean secondIsDivisible = false;
		if ((second % 3) == 0) {
			System.out.println(second + " is divisible by 3");
			secondIsDivisible = true;
		}
		if ((second % 4) == 0) {
			System.out.println(second + " is divisible by 4");
			secondIsDivisible = true;
		}
		if ((second % 5) == 0) {
			System.out.println(second + " is divisible by 5");
			secondIsDivisible = true;
		}
		if (!secondIsDivisible) {
			System.out.println(second + " is not divisible by 3, 4, or 5 :(");
		}
	}
}
