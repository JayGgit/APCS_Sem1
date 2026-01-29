/*
 *	Author:
 *  Date:
 * 	Collaborator(s):
*/
import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Employee dwight = new Employee(1987, "Dwight", "Schrute", 4416.66);
		Employee jim = new Employee(2474, "Jim", "Halpert", 4416.66);
		Employee pam = new Employee(2011, "Pam", "Beesly", 2250);
		Employee michael = new Employee(1990, "Michael", "Scott", 4590.67);
		
		dwight.raiseSalary(-10);
		jim.raiseSalary(10);
		pam.raiseSalary(25);
		michael.raiseSalary(15);
		
		dwight.employeeToString();
		System.out.println("Dwight's Yearly Salary: $" + dwight.getSalary() * 12);
		jim.employeeToString();
		System.out.println("Jim's Yearly Salary: $" + jim.getSalary() * 12);
		pam.employeeToString();
		System.out.println("Dwight's Yearly Salary: $" + pam.getSalary() * 12);
		michael.employeeToString();
		System.out.println("Dwight's Yearly Salary: $" + michael.getSalary() * 12);
	}
}
