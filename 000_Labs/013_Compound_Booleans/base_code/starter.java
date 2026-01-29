/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int first = sc.nextInt();
		int second = sc.nextInt();
		int third = sc.nextInt();
		
		if (first > second && first > third) {
			System.out.println("First number is the largest");
			System.out.println("Largest number is " + first);
		}
		if (second > first && second > third) {
			System.out.println("Second number is the largest");
			System.out.println("Largest number is " + second);
		}
		if (third > second && third > first) {
			System.out.println("Third number is the largest");
			System.out.println("Largest number is " + third);
		}
		
		if (first < second && first < third) {
			System.out.println("First number is the smallest");
			System.out.println("Smallest number is " + first);
		}
		if (second < first && second < third) {
			System.out.println("Second number is the smallest");
			System.out.println("Smallest number is " + second);
		}
		if (third < second && third < first) {
			System.out.println("Third number is the smallest");
			System.out.println("Smallest number is " + third);
		}
	}
}
