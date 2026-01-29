/*
 *	Author:  
 *  Date: 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
		/*
			Create a program that creates a crossword puzzle hiding 1 word given by the user!

			1. Take a word from the user
			2. Create a 2D String array with a size of 5 larger than the word size in both directions
			3. Choose what direction the word should hide in
				- Vertical, Horizontal, Diagonal
				- EXTRA: Choose if the word should hide forward or backwards
			4. For each letter in the word, hide it into a spot in the 2D array
				- This spot should be chosen randomly within the bounds of the 2D array
			5. Once the word is stored in the array, fill up the rest of the array
				- Note what value is stored in the String array and replacing non-filled values with random letters
				- Given the letters array, choose a random letter to populate it with
			6. Print out the crossword puzzle!
			7. Ask a friend to find the word!
		*/
		
		Scanner sc = new Scanner(System.in);

		String[] letters = {
            "a","b","c","d","e","f","g","h","i","j",
            "k","l","m","n","o","p","q","r","s","t",
            "u","v","w","x","y","z"
        };
		System.out.print("What word would you like to hide?: ");
		String word = sc.nextLine();
		
		String [][] crossword = new String[word.length() + 5][word.length() + 5];
		
		System.out.print("What direction should it be in? Vertical (1), Horizontal (2), Diagonal (3): ");
		int direction = sc.nextInt();
		
		System.out.print("Should it be backwards? Yes (1), No (2): ");
		if (sc.nextInt() == 1) {
			String tempWord = "";
			for (int i = 0; i < word.length(); i++) {
				tempWord = tempWord + word.substring(word.length() - 1 - i, word.length() - i);
			}
			word = tempWord;
		}
		
		if (direction == 1) {
			int row = (int)(Math.random() * (crossword.length - word.length()));
			int col = (int)(Math.random() * crossword[0].length);
			
			for (int i = 0; i < word.length(); i++) {
				crossword[row + i][col] = word.substring(i, i + 1);
			}
		}
		
		if (direction == 2) {
			int row = (int)(Math.random() * crossword.length);
			int col = (int)(Math.random() * (crossword[0].length - word.length()));
			
			for (int i = 0; i < word.length(); i++) {
				crossword[row][col + i] = word.substring(i, i + 1);
			}
		}
		
		if (direction == 3) {
			int row = (int)(Math.random() * (crossword.length - word.length()));
			int col = (int)(Math.random() * (crossword[0].length - word.length()));

			
			for (int i = 0; i < word.length(); i++) {
				crossword[row + i][col + i] = word.substring(i, i + 1);
			}
		}
		
		for (int i = 0; i < crossword.length; i++) {
			for (int j = 0; j < crossword[0].length; j++) {
				if (crossword[i][j] == null) {
					int random = (int)(Math.random() * 26);
					System.out.print(letters[random] + " ");
				}
				else {
					System.out.print(crossword[i][j] + " ");
				}
			}
			System.out.println("");
		}
	}
}
