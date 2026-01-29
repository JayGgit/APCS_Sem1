/*
 *	Author:  
 *  Date: 
*/

package pkg;
import java.util.*;

public class BankAccount {
	// -------GLOBAL VARIABLES-------
	private String owner;
	private int accNum;
	private int bal;
	private Boolean isActive;
	public static int nextAccountNumber = (int) (Math.random() * 950 + 50);
	
	// -------CONSTRUCTORS-------
	public BankAccount () {
		owner = "Unknown";
		accNum = nextAccountNumber;
		nextAccountNumber++;
		bal = 0;
		isActive = true;
	}
	public BankAccount(String givenOwner) {
		owner = givenOwner;
		accNum = nextAccountNumber;
		nextAccountNumber++;
		bal = 0;
		isActive = true;
	}
	public BankAccount(String givenOwner, int givenBal) {
		owner = givenOwner;
		accNum = nextAccountNumber;
		nextAccountNumber++;
		bal = givenBal;
		isActive = true;
	}

	// -------METHODS-------

}