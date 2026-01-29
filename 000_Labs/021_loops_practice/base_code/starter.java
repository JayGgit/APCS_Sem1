/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Scanner sc = new Scanner(System.in);
		int randomNum = (int)(Math.random() * 1000);
		int guessedNum = 0;
		while (guessedNum != randomNum) {
			System.out.print("Give me a random number: ");
			guessedNum = sc.nextInt();
			if (guessedNum < randomNum) {
				System.out.println("The number is higher");
			}
			if (guessedNum > randomNum) {
				System.out.println("The number is lower");
			}
		}
		System.out.println("You got it!");
		
	}
}
