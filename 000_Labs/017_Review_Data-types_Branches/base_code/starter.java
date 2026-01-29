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
		
		System.out.print("What is your name? : ");
		String name = sc.nextLine();
		
		System.out.print("What is your title? : ");
		String title = sc.nextLine();
		
		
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
		
		System.out.println("---");
		
		int points = 20;
		int strength = 0;
		int dexterity = 0;
		int intelligence = 0;
		int charisma = 0;
		boolean exitStats = false;
		
		while (exitStats != true) {
			
			System.out.println("You have " + points + " points.");
			System.out.println("1. Strength");
			System.out.println("2. Dexterity");
			System.out.println("3. Intelligence");
			System.out.println("4. Charisma");
			
			System.out.print("What would you like to spend points on? (Input a number) (Type 5 to exit) : ");
			int pointSpend = sc.nextInt();
			
			if (pointSpend == 1) {
				System.out.print("How many points do you want to spend? : ");
				int spentPoints = sc.nextInt();
				if (spentPoints <= points) {
					if ((spentPoints + strength) > 10) {
						System.out.print("You cannot do that");
					}
					else {
						strength += spentPoints;
						points -= spentPoints;
					}
				}
				else {
					System.out.println("You're too broke for this...");
				}
			}
			if (pointSpend == 2) {
				System.out.print("How many points do you want to spend? : ");
				int spentPoints = sc.nextInt();
				if (spentPoints <= points) {
					if ((spentPoints + dexterity) > 10) {
						System.out.println("You cannot do that");
					}
					else {
						dexterity += spentPoints;
						points -= spentPoints;
					}
				}
				else {
					System.out.println("You're too broke for this...");
				}
			}
			if (pointSpend == 3) {
				System.out.print("How many points do you want to spend? : ");
				int spentPoints = sc.nextInt();
				if (spentPoints <= points) {
					if ((spentPoints + intelligence) > 10) {
						System.out.println("You cannot do that");
					}
					else {
						intelligence += spentPoints;
						points -= spentPoints;
					}
				}
				else {
					System.out.println("You're too broke for this...");
				}
			}
			if (pointSpend == 4) {
				System.out.print("How many points do you want to spend? : ");
				int spentPoints = sc.nextInt();
				if (spentPoints <= points) {
					if ((spentPoints + charisma) > 10) {
						System.out.println("You cannot do that");
					}
					else {
						charisma += spentPoints;
						points -= spentPoints;
					}
				}
				else {
					System.out.println("You're too broke for this...");
				}
			}
			if (pointSpend == 5) {
				exitStats = true;
			}
			
		}
		
		System.out.println("---");
		System.out.println("Hello " + title + name + "!");
		System.out.println("You are a " + chosenRole);
		System.out.println("--- Stats ---");
		System.out.println("Strength: " + strength);
		System.out.println("Dexterity: " + dexterity);
		System.out.println("Intelligence: " + intelligence);
		System.out.println("Charisma: " + charisma);
		System.out.println("You have " + points + " leftover points.");
	}
}
