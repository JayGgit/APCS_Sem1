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
		
		System.out.print("Width: ");
		int width = sc.nextInt();
		System.out.print("Height: ");
		int height = sc.nextInt();
		
		int [][] arr = new int[height][width];
		
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				arr[i][j] = (int)(Math.random() * 10 + 1);
			}
		}
		
		rowAvg(arr);
		avg(arr);
		printArr(arr);
	}
	
	public static void rowAvg(int[][] arr) {
		for (int i = 0; i < arr.length; i++) {
			System.out.print("Row " + i + " average: ");
			int avg = 0;
			for (int j = 0; j < arr[i].length; j++) {
				avg += arr[i][j];
			}
			avg /= arr[i].length;
			System.out.println(avg);
		}
	}
	
	public static void avg(int[][] arr) {
		int avg = 0;
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				avg += arr[i][j];
			}
		}
		System.out.println("Average values: " + avg);
	}
	
	public static void printArr(int[][] arr) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j] + "|");
			}
			System.out.println("");
		}
	}
}
