/*
 *	Author:  James Yap
 *  Date: 8/27/25
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("First num: ");
		double first = sc.nextDouble();
		System.out.print("Second num: ");
		double second = sc.nextDouble();
		
		if (first == second) {
			System.out.println("These numbers are equal");
		}
		else {
			System.out.println("They aren't equal :(");
		}
	}
}
