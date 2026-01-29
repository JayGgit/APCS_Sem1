/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		Wizard[] wiArr = new Wizard[100];
		Warrior[] waArr = new Warrior[100];
		
		for (int i = 0; i < 100; i++) {
			wiArr[i] = new Wizard();
		}
		for (int i = 0; i < 100; i++) {
			waArr[i] = new Warrior();
		}
		
		int wi = 0;
		int wa = 0;
		Boolean who = false;
			
		while (true) {
			
			if (who) {
				wiArr[wi].attack(waArr[wa]);
				if (wiArr[wi].isDead()) {
					wi++;
				}
				who = false;
			}
			else {
				waArr[wa].attack(wiArr[wi]);
				if (waArr[wa].isDead()) {
					wa++;
				}
				who = true;
			}
			
			if (wi >= 100) {
				System.out.println("Warriors win with " + (100 - wa) + " left");
				break;
			}
			if (wa >= 100) {
				System.out.println("Wizards win with " + (100 - wi) + " left");
				break;
			}
		}
		
	}
}
