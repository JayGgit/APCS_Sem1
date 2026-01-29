/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BankAccount ba = new BankAccount(); // Default
		
		Scanner sc = new Scanner(System.in);
		
		while (true){ 
			System.out.println("What do you want to do? \n1. Create a bank account\n2. Check balance\n3. Display account info\nInput: ");
			int input = sc.nextInt();
			sc.nextLine(); // Clear the weird thingy
			
			if (input == 1) {
				System.out.println("Which account fields do you want to fill out?\n1. No info\n2. Name\n3. Name and Initial Balance\nInput: ");
				int fillInput = sc.nextInt();
				sc.nextLine(); // Clear it again :(
				
				if (fillInput == 1) {
					ba = new BankAccount();
				}
				if (fillInput == 2) {
					System.out.print("Name: ");
					ba = new BankAccount(sc.nextLine());
				}
				if (fillInput == 3) {
					System.out.print("Name:");
					String name = sc.nextLine();
					System.out.print("Initial Balance: $");
					ba = new BankAccount(name, sc.nextInt());
					sc.nextLine(); // Clearrrr
				}
			}
			if (input == 2) {
				ba.checkBalance();
				
			}
			if (input == 3) {
				ba.displayAccountInfo();
			}
		}
	}
}
