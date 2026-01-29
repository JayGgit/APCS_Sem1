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
		
		System.out.print("What width?: ");
		int width = sc.nextInt();
		
		System.out.print("What height?: ");
		int height = sc.nextInt();
		
		sc.nextLine();
		System.out.print("What should I print out?: ");
		String print = sc.nextLine();
		
		for (int i = 0; i < height; i++) {
			for (int j = 0; j < width; j++) {
				System.out.print(print);
			}
			System.out.println();
		}
	}
}
