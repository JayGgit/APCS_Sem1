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
		
		System.out.print("Do you want to be a Wizard, Warrior, or a Rogue? : ");
		String chosenRole = sc.nextLine();
		chosenRole = chosenRole.toLowerCase();
		
		if (chosenRole.equals("wizard")) {
			System.out.println("You are now a Wizard");
		}
		else if (chosenRole.equals("warrior")) {
			System.out.println("You are now a warrior");
		}
		else if (chosenRole.equals("rogue")) {
			System.out.println("You are now a Rogue");
		}
		else {
			System.out.println("You didn't select anything...");
		}
	}
}
