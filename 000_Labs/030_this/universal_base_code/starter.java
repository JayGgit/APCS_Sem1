/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static String randName(){
		int rand = (int)(Math.random()*7);
		switch(rand){
			case 0: return "Dopey"; 
			case 1: return "Bashful";
			case 2: return "Grumpy";
			case 3: return "Sleepy";
			case 4: return "Sneezy";
			case 5: return "Happy";
			case 6: return "Doc";
            default: return "Happy";
		}
	}

	public static void main(String args[]) {
		// Your code goes below here
		
		PooleDwarf first = new PooleDwarf(randName(), (int)(Math.random()*100));
		PooleDwarf second = new PooleDwarf(randName(), (int)(Math.random()*100));
		PooleDwarf third = new PooleDwarf(randName(), (int)(Math.random()*100));
		PooleDwarf fourth = new PooleDwarf(randName(), (int)(Math.random()*100));
		PooleDwarf fifth = new PooleDwarf(randName(), (int)(Math.random()*100));
		PooleDwarf sixth = new PooleDwarf(randName(), (int)(Math.random()*100));
		PooleDwarf seventh = new PooleDwarf(randName(), (int)(Math.random()*100));
		
		System.out.println("First dwarf's name: " + first.getName());
		int dups = 0;
		
		if (first.isSameName(second.getName())) {
			dups++;
		}
		if (first.isSameName(third.getName())) {
			dups++;
		}
		if (first.isSameName(fourth.getName())) {
			dups++;
		}
		if (first.isSameName(fifth.getName())) {
			dups++;
		}
		if (first.isSameName(sixth.getName())) {
			dups++;
		}
		if (first.isSameName(seventh.getName())) {
			dups++;
		}
		
		System.out.println("We have " + dups + " duplicates");
	}
}
