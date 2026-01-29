/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		Scanner sc = new Scanner(System.in);
		
		int randomNum = (int)(Math.random() * 1001);
		System.out.print("Guess a number: ");
		int inputtedNum = sc.nextInt();
		
		if (inputtedNum == randomNum) {
			System.out.println("You are right! The number was " + randomNum + ".");
		}
		else {
			System.out.println("Wrong. The number was " + randomNum + ".");
		}
	}
}
