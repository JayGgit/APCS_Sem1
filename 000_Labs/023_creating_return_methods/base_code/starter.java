/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc = new Scanner(System.in);
		System.out.print("First number: ");
		int first = sc.nextInt();
		System.out.print("Second number: ");
		int second = sc.nextInt();
		System.out.println(pow(first, second));
		
	}
	public static int pow(int num, int power) {
		int returnedValue = 1;
		int i = 0;
		
		while (i < power) {
			returnedValue *= num;
			i++;
		}
		return returnedValue;
	}
}
