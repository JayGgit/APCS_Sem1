/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Dog first = new Dog("Jacob");
		first.setAge(67);
		Dog second = new Dog("Poole", "Tech Dog");
		
		Boolean firstIsSleeping = first.isSleeping();
		if (firstIsSleeping) {
			System.out.println(first.getName() + " is sleeping right now.");
		}
		else {
			first.bark();
		}
		
		if (!firstIsSleeping) {
			second.bark();
		}
		else {
			// Do Nothing
			System.out.println(second.getName() + " did nothing.");
		}
	}
}
