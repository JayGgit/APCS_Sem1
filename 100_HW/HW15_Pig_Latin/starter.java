/*
   * Author:
   * Date:
   * Collaborator(s):
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the phrase you want to translate: ");
		String phrase = sc.nextLine() + " ";
		System.out.println("You're translating " + phrase);
		
		String outPhrase = "";
		
		while (phrase.indexOf(" ") != -1) {
			int spaceIndex = phrase.indexOf(" ");
			String currentWord = phrase.substring(0, spaceIndex);
			
			if ("aeiouAEIOU".indexOf(currentWord.substring(0, 1)) == -1) { // Consonant
				if ("aeiouAEIOU".indexOf(currentWord.substring(1, 2)) == -1) { // Double consonant
					currentWord = currentWord.substring(2) + currentWord.substring(0, 2) + "ay ";
				}
				else { // Consonant & Vowel
					currentWord = currentWord.substring(1) + currentWord.substring(0, 1) + "ay ";
				}
			}
			else { // Vowel
				currentWord = currentWord + "way ";
			}
			
			phrase = phrase.substring(spaceIndex + 1);
			System.out.print(currentWord);
		}
		System.out.println();
	}
}
