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

		int[][] arr = new int[2][3];
		
		int avg = 0;
		
		arr[0][0] = 2;
		arr[0][1] = 5;
		arr[0][2] = 1;
		arr[1][0] = 4;
		arr[1][1] = 9;
		arr[1][2] = 8;
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				avg += arr[i][j];
			}
		}
		avg /= (arr.length * arr[0].length);
		System.out.println("Average: " + avg);
	}
}
