/* 
    Lecture note example - Methods
*/

import java.util.Scanner;

class LectureMethod{
    public static void main(String args[]) {
        // Your Code Goes here!
        Scanner sc = new Scanner(System.in);
        System.out.print("First: ");
        int first = sc.nextInt();
        System.out.print("Second: ");
        int second = sc.nextInt();
        
        int num1Squared = squared(first);
        System.out.println(num1Squared);
        System.out.println(squared(second));
        
        System.out.println(absVal(first));
        System.out.println(absVal(second));
	}

    public static int squared(int a) {
        return a * a;
    }
    
    public static int absVal(int a) {
        if (a < 0) {
            return (a * -1);
        }
        return a;
    }
}