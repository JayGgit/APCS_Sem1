/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		// Your code goes below here
		BaseClass test = new BaseClass();

		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a pet peeve: ");
		String in = sc.nextLine();
		
		System.out.println("\rWhoa... \"" + in + "\"???");
		System.out.print("\n\t:((. Your opinion doesn\'t matter.\n");
	}
}
