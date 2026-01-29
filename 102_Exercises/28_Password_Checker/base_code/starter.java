import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int q = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[q] = line;
			q++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords
		
		int none = 0;
		int one = 0;
		int two = 0;
		int three = 0;
		
        for (int i = 0; i < passwords.length; i++) {
            if (passwords[i].length() >= 8) {
                for (int j = 0; j < passwords[i].length(); j++) {
                    if ("!@#$%^&*".indexOf(passwords[i].substring(j, j + 1)) != -1) {
                        three++;
                        break;
                    }
                    if (j == passwords[i].length() - 1) {
                        one++;
                    }
                }
            }
            
            else {
                for (int j = 0; j < passwords[i].length(); j++) {
                    if ("!@#$%^&*".indexOf(passwords[i].substring(j, j + 1)) != -1) {
                        two++;
                        break;
                    }
                    if (j == passwords[i].length() - 1) {
                        none++;
                    }
                }
            }
        }
        
        System.out.println("There are " + none + " unsecure passwords");
        System.out.println("There are " + one + " passwords of strength 1");
        System.out.println("There are " + two + " passwords of strength 2");
        System.out.println("There are " + three + " passwords of strength 3");
		
	}
}
