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
		System.out.println("A number between 0 - 9: " + (int)(Math.random() * 11));
		System.out.println("A number between 1 - 100: " + (int)(Math.random() * 100) + 1);
		System.out.println("A number between 2.5 - 3.5: " + (double)((int)((Math.random() * 10) + 25)) / 10);
		System.out.println("A number between 14 and 589: " + (int)((Math.random() * 575) + 14));
	}
}
