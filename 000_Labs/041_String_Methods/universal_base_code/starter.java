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
		
		System.out.print("Input your name (first last): ");
		String input = sc.nextLine();

		System.out.println(input.substring(input.indexOf(" ") + 1));
	}
}
