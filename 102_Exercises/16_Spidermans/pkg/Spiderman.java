package pkg;
import java.util.Scanner;
import java.util.Random;


public class Spiderman {
	String actor;		// What's the actors name?
	int age;			// What's the age of the actor?
	String villain;		// Who's the arch nemesis of this Spiderman?

	// Create constructors for each combination of actor/age/villain. Use the defaults above if not an input parameter.
	// Default constructor! 				Actor - Unknown, Age - 0, Villain - Unknown
	// String Actor constructor! 			Age - 0, Villain Unknown 
	// int Age constructor! 				Actor - Unknown, Villain Unknown
	// String Actor, int Age constructor! 	Villain Unknown
	// String Actor, int Age, String Villain constructor!		
	
	// ---------------------------------------
	// Create accessor and mutator methods for actor, age, and villain (6 total methods)
	// Ex: getAge and setAge
	
	public Spiderman() {
		this.actor = "Unknown";
		this.age = 0;
		this.villain = "Unknown";
	}
	
	public Spiderman(String inActor) {
		this.actor = inActor;
		this.age = 0;
		this.villain = "Unknown";
	}
	
	public Spiderman(int inAge) {
		this.age = inAge;
		this.actor = "Unknown";
		this.villain = "Unknown";
	}
	
	public Spiderman(String inActor, int inAge) {
		this.actor = inActor;
		this.age = inAge;
		this.villain = "Unknown";
	}
	
	public Spiderman(String inActor, int inAge, String inVillain) {
		this.actor = inActor;
		this.age = inAge;
		this.villain = inVillain;
	}
	
	public void setActor(String inActor) {
		this.actor = inActor;
	}
	
	public void setAge(int inAge) {
		this.age = inAge;
	}
	
	public void setVillain(String inVillain) {
		this.villain = inVillain;
	}
	

	// ---------------------------------------
	public void fight(){
		System.out.println("Spidey shoots his web at " + villain);
	}

	public void printArt(){				// Prints out Spidey!
	System.out.println("           :              ");  
    System.out.println("           ;              ");   
    System.out.println("          :               ");   
    System.out.println("          ;               ");   
    System.out.println("         /                ");   
    System.out.println("       o/                 ");   
    System.out.println("     ._/\\___,             ");    
    System.out.println("         \\                ");   
    System.out.println("         /    			  "); 
	}
}
