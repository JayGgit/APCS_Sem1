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
	public void checkBalance() {
		System.out.println("Balance: " + bal);
	}
	
	public void displayAccountInfo() {
		System.out.println("Owner: " + owner + "\nAccount Number: " + accNum + "\nBalance: " + bal + "\nActive: " + isActive);
	}
	public String getOwner() {
		return owner;
	}
	public void setOwner(String tempOwner) {
		owner = tempOwner;
		System.out.println("The new owner of this account is " + tempOwner);
	}
	public int getBalance() {
		return bal;
	}
	public void closeAccount() {
		isActive = false;
		System.out.println("This account is now closed.");
	}
	public void deposit(int tempMoney) {
		if (isActive) {
			bal += tempMoney;
			System.out.println("You deposited $" + tempMoney + ". You now have $" + bal + ".");
		}
		else {
			System.out.println("You cannot deposit into this account. It is closed");
		}
		
	}
	public void withdraw(int tempMoney) {
		if (isActive) {
			if (bal >= tempMoney) {
				bal -= tempMoney;
				System.out.println("You withdrew $" + tempMoney + " from your account. You now have $" + bal + ".");
			}
			else {
				System.out.println("You're too broke for this");
			}
		}
		else {
			System.out.println("You cannot withdraw from this account. It is closed");
		}
	}
}