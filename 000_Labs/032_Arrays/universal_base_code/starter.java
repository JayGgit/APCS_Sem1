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

		int [] arr = new int[10];
		
		arr[0] = 9;
		arr[1] = 8;
		arr[2] = 7;
		arr[3] = 6;
		arr[4] = 5;
		arr[5] = 4;
		arr[6] = 3;
		arr[7] = 2;
		arr[8] = 1;
		arr[9] = 0;
		
		int x = 0;
		while (x < 10) {
			System.out.println(arr[x]);
			x++;
		}
	}
}
