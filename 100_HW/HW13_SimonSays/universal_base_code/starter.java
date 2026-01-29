/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;
import pkg.*;

class starter {
	public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a difficulty level: 1, 2, or 3");
        int diff = sc.nextInt();
        sc.nextLine();
        

        /* 
            Basics of the game:
            - Given a set of words, the player must memorize the colors
            - After a 5 second delay, the player must type in each color one at a time on separate lines
            - At any point, if they type in an incorrect color, the game ends. The game will print out the correct colors.
            - If they get them all right, the game will continue and add one more word to the series.
            - The series changes every round.
        */

        //  Given the Colors class, use the following method calls to help this program.
        // Notice: for the colors, you must concatenate "BRIGHT_" or "BG_" to the input parameter to get the bright or background versions of the colors.

        // Feel free to comment out the test code above when you start your assignment

        if(diff == 1){
            /*
                Difficulty level 1:
                    The user will receive a series of colors as words (ex. "Red", "Blue", "Green", etc.)
                    The user must type in the colors in the correct order

                1. The game should repeat until the player loses
                2. Each round, a new set of words is generated. The game starts at 1 word and adds one more word each round.
                    - All words should be randomly chosen and stored to be checked later
                    - Print each word when generated for the user to start to memorize
                3. Tell the user to memorize the phrase then start the count down of 5 seconds
                4. After the delay, print a bunch of new lines to clear the screen
                5. Prompt the user to type in each color one at a time
                    - Take in as many inputs as there words generated
                    - Check all words against the generated list of words
                    - ALL words should be taken in, THEN you can tell the user if they lost
                    - This means checking and keeping track of if they lost or not
                6. Once all inputs are taken in 
                    - Tell the user if they lost or won
                    - If they lost, print out the correct series of colors and end the game
                    - If they won, start a new round with one more word (start back at step 1)
            */
            String[] seq = new String[1];
            Boolean going = true;
            while (going) {
                seq = new String[seq.length + 1];
                for (int i = 0; i < seq.length; i++) {
                    seq[i] = getColorWord();
                }
                
                System.out.println("Memorize this sequence: ");
                for (int i = 0; i < seq.length; i++) {
                    System.out.println(seq[i]);
                }
                delay(3);
                System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
                System.out.println("Type in the sequence. Press ENTER for every color you type in");
                for (int i = 0; i < seq.length; i++) {
                    if (!sc.nextLine().equals(seq[i])) {
                        going = false;
                        break;
                    }
                }
                System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
            }
            System.out.println("WRONG. The sequence was...");
            for (int j = 0; j < seq.length; j++) {
                System.out.println(seq[j]);
            }
            
        }
        else if(diff == 2){
            /*
                Difficulty level 2:
                    This should act the same as difficulty level 1 with the following changes:
                    The user will receive a series of colors as words AND as text color (ex. "Red", "Blue", "Green", etc.)
                    The computer will randomly choose either to check the word as text or as a color
                    The user must type in the colors in the correct order by either text or text color
                    Both the text words and the text colors should be stored to be checked later
            */
            String[] text = new String[1];
            String[] color = new String[1];
            Boolean going = true;
            int mode = 0;
            while (going) {
                text = new String[text.length + 1];
                color = new String[color.length + 1];
                for (int i = 0; i < text.length; i++) {
                    text[i] = getColorWord();
                }
                for (int i = 0; i < color.length; i++) {
                    color[i] = getColorWord();
                }
                
                System.out.println("Memorize these colors and words: ");
                for (int i = 0; i < text.length; i++) {
                    Colors.println(text[i], color[i]);
                }
                delay(3);
                System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
                mode = (int)(Math.random() * 2);
                System.out.print("Type in the ");
                if (mode == 0) {
                    System.out.print("word sequence. ");
                }
                if (mode == 1) {
                    System.out.print("color sequence. ");
                }
                System.out.println("Press ENTER for every color you type in");
                for (int i = 0; i < text.length; i++) {
                    String current = "";
                    if (mode == 0) {
                        current = text[i];
                    }
                    if (mode == 1) {
                        current = color[i];
                    }
                    if (!sc.nextLine().equals(current)) {
                        going = false;
                        break;
                    }
                }
                System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
            }
            System.out.println("WRONG. The sequence was...");
            for (int j = 0; j < text.length; j++) {
                String current = "";
                if (mode == 0) {
                    current = text[j];
                }
                if (mode == 1) {
                    current = color[j];
                }
                System.out.println(current);
            }
        }
        else if(diff == 3){
            /*
                Difficulty level 3:
                    This should act the same as difficulty level 2 with the following changes:
                    The user will receive a series of colors as words, as text color, and as background color (ex. "Red", "Blue", "Green", etc.)
                    The computer will randomly choose either to check the word as text, as a color, or as background color
                    The user must type in the colors in the correct order
                    All of the text words, the text colors and the background colors should be stored to be checked later
            */
            String[] text = new String[1];
            String[] color = new String[1];
            String[] textColor = new String[1]; // VERY BADLY NAMED. THIS IS THE BACKGROUND
            Boolean going = true;
            int mode = 0;
            while (going) {
                text = new String[text.length + 1];
                color = new String[color.length + 1];
                textColor = new String[color.length + 1];
                for (int i = 0; i < text.length; i++) {
                    text[i] = getColorWord();
                }
                for (int i = 0; i < color.length; i++) {
                    color[i] = getColorWord();
                }
                for (int i = 0; i < textColor.length; i++) {
                    textColor[i] = getColorWord();
                }
                
                System.out.println("Memorize these text colors, background colors, and words: ");
                for (int i = 0; i < text.length; i++) {
                    Colors.println(text[i], color[i], "BG_" + textColor[i]);
                }
                delay(3);
                System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
                mode = (int)(Math.random() * 3);
                System.out.print("Type in the ");
                if (mode == 0) {
                    System.out.print("word sequence. ");
                }
                if (mode == 1) {
                    System.out.print("text color sequence. ");
                }
                if (mode == 2) {
                    System.out.print("background color sequence. ");
                }
                System.out.println("Press ENTER for every color you type in");
                for (int i = 0; i < text.length; i++) {
                    String current = "";
                    if (mode == 0) {
                        current = text[i];
                    }
                    if (mode == 1) {
                        current = color[i];
                    }
                    if (mode == 2) {
                        current = textColor[i];
                    }
                    if (!sc.nextLine().equals(current)) {
                        going = false;
                        break;
                    }
                }
                System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
            }
            System.out.println("WRONG. The sequence was...");
            for (int j = 0; j < text.length; j++) {
                String current = "";
                if (mode == 0) {
                    current = text[j];
                }
                if (mode == 1) {
                    current = color[j];
                }
                if (mode == 2) {
                    current = textColor[j];
                }
                System.out.println(current);
            }
        }
        else {
            System.out.println("Wrong number, try again.");
        }
    }

    // This method should take in a String array as a parameter and print out each element in the array.
    public static void printArray(String[] arr){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
	}


    // This method can be called to return a random color. This syntax is the correct syntax for the Colors class. 
    public static String getColorWord(){
        int rand = (int)(Math.random()*5);
        switch (rand){
            case 0: return "Purple";
            case 1: return "Red";
            case 2: return "Green";
            case 3: return "Yellow";
            case 4: return "Blue";
            default: return "White";
        }
    }

    // This method can be called to delay for a certain number of seconds.
    // The parameter count represents the number of seconds to delay.
    public static void delay(int count){
        for (int i = 0; i < count; i++) {
			System.out.print(count-i);
			try{
				Thread.sleep(1000);
			}
			catch(InterruptedException e){
				e.printStackTrace();
			}
        }
    }
}
