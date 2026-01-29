/*
 *	Author:
 *  Date:
 *	Collaborator(s):
*/

import java.util.Scanner;

class starter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Do you want to play? (yes, no, done): ");
            String selected = sc.nextLine();
            if (selected.equals("yes")) {
                System.out.print("What do you want to play? (rock, paper, scissors): ");
                String userOption = sc.nextLine();
                
                int conclusion = compare2(userOption, getObject());
                
                if (conclusion == 0) {
                    System.out.println("You tied");
                }
                if (conclusion == 1) {
                    System.out.println("You won");
                }
                if (conclusion == 2) {
                    System.out.println("You lost :(");
                }
            }
            if (selected.equals("no")) {
                System.out.print("How many times should the computer play itself?: ");
                int timesDone = sc.nextInt();
                int timesPlayed = 0;
                
                int ties = 0;
                int firstWins = 0;
                int secondWins = 0;
                
                while (timesPlayed < timesDone) {
                    timesPlayed++;
                    int conclusion = compare2(getObject(), getObject());
                    if (conclusion == 0) {
                        ties++;
                    }
                    if (conclusion == 1) {
                        firstWins++;
                    }
                    if (conclusion == 2) {
                        secondWins++;
                    }
                }
                
                System.out.println("Ties: " + ties + "\nFirst Computer Wins: " + firstWins + "\nSecond Computer Wins: " + secondWins);
                sc.nextLine();
            }
            if (selected.equals("done")) {
                break;
            }
        }
    }
    public static String getObject() {
        int random = (int)(Math.random() * 3.0);
        if (random == 0) {
            return "rock";
        }
        if (random == 1) {
            return "paper";
        }
        if (random == 2) {
            return "scissors";
        }
        return "err";
    }
    public static int compare2(String first, String second) {
        if (first.equals("scissors")) {
            if (second.equals("rock")) {
                return 2;
            }
            if (second.equals("paper")) {
                return 1;
            }
            if (second.equals("scissors")) {
                return 0;
            }
        }
        if (first.equals("paper")) {
            if (second.equals("rock")) {
                return 1;
            }
            if (second.equals("paper")) {
                return 0;
            }
            if (second.equals("scissors")) {
                return 2;
            }
        }
        if (first.equals("rock")) {
            if (second.equals("rock")) {
                return 0;
            }
            if (second.equals("paper")) {
                return 2;
            }
            if (second.equals("scissors")) {
                return 1;
            }
        }
        return 3; // Gonna make this for invalid response
    }
}
