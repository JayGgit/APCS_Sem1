/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/
import java.util.Scanner;
import java.util.Random;


class starter {
	// The goal of the first method is to give back whether the year given is a leap year or not. 2004 is a leap year.

	// The goal of the second method is to add all the digits of a number up. Ex: 12345 has a total of 15.

	// The goal of the third method is to check if 3 numbers are consecutive. 15 16 17 are consecutive. It will print if they are or not.
	// Assume that the first number is always the smallest and the third number is always the largest.

	public static void main(String args[]) {
		System.out.println("----------------------------------------");
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a year: ");
		int year = sc.nextInt();
		System.out.println();
		if(isLeapYear(year))
			System.out.println(year + " is a leap year!");
		else
			System.out.println(year + " is not a leap year!");

		System.out.println();
		System.out.println("----------------------------------------");
		System.out.println("Enter a 5 digit number");
		int number = sc.nextInt();
		int sum = getDigitSum(number);
		System.out.println();
		System.out.println("The sum of the digits of " + number + " is " + sum);

		System.out.println();
		System.out.println("----------------------------------------");
		System.out.println("Enter a number");
		int num1 = sc.nextInt();
		System.out.println("Enter a number");
		int num2 = sc.nextInt();
		System.out.println("Enter a number");
		int num3 = sc.nextInt();
		System.out.println();
		printIfConsecutive(num1, num2, num3);
		System.out.println();
		System.out.println("----------------------------------------");
	}
	
	public static Boolean isLeapYear(int year) {
		if ((year % 4) == 0) {
			if ((year % 100) == 0) {
				if ((year % 400) == 0) {
					return true;
				}
				return false;
			}
			return true;
		}
		return false;
	}
	
	public static int getDigitSum(int num) {
		int addedAmount = 0;
		int currentDigit = 1;
		
		while (num != 0) {
			if ((num % (currentDigit * 10)) == 0) {
				currentDigit *= 10;
			}
			else {
				addedAmount++;
				num -= currentDigit;
			}
		}
		return addedAmount;
	}
	public static Boolean printIfConsecutive(int num1, int num2, int num3) {
		if (num1 == (num2 -= 1) && (num1 == (num3 -= 2))) {
			System.out.println("They are consecutive!");
			return true;
		}
		System.out.println("They aren't consecutive :(");
		return false;
	}
}
