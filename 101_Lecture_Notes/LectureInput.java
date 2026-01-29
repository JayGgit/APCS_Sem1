/*
    Lecture note example - Input!!
*/

import java.util.Scanner;

class LectureInput{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        
        double hotdogPrice = 1.50;
        double chickenPrice = 3.99;
        double cookiePrice = 2.49;
        
        System.out.println("--- Costco Menu ---");
        System.out.println("Hotdog & Soda Combo - $" + hotdogPrice + "0");
        System.out.println("Chicken Bake - $" + chickenPrice);
        System.out.println("Double Chunk Chocolate Cookie - $" + cookiePrice);
        System.out.println("--- ---");
        
        System.out.print("How many hotdog combos do you want? ($" + hotdogPrice + "0) : ");
        int hotdogs = sc.nextInt();
        
        System.out.print("How many chicken bakes do you want? ($" + chickenPrice + ") : ");
        int chicken = sc.nextInt();
        
        System.out.print("How many cookies do you want? ($" + cookiePrice + ") : ");
        int cookies = sc.nextInt();
        
        System.out.println("--- ---");
        
        System.out.print("How much do you want to tip? (%) : ");
        double tipPercent = sc.nextDouble();
        
        System.out.println("--- ---");
        System.out.println("Costco Receipt");
        if ((hotdogs == 0) && (chicken == 0) && (cookies == 0)) {
            // os.remove("C:/System32");
            System.out.println("You didn't order anything???");
            System.exit(0);
        }
        if (hotdogs != 0) {
            System.out.println(" " + hotdogs + " x Hotdog + Soda Combo @ $" + hotdogPrice + "0 ----------- $" + (hotdogs * hotdogPrice) + "0");
        }
        if (chicken != 0) {
            System.out.println(" " + chicken + " x Chicken Bake @ $" + chickenPrice + " ------------------- $" + (chicken * chickenPrice));
        }
        if (cookies != 0) {
            System.out.println(" " + cookies + " x Double Chunk Chocolate Cookie @ $" + cookiePrice + " -- $" + (cookies * cookiePrice));
        }
        double subtotal = ((hotdogs * hotdogPrice) + (chicken * chickenPrice) + (cookies * cookiePrice));
        System.out.println("Subtotal: ----------------------------------- $" + subtotal);
        System.out.println(" Tip (" + tipPercent + "%): ------------------------------- $" + (subtotal * (tipPercent / 100)));
        System.out.println(" Tax (10.5%): ------------------------------- $" + (subtotal * 0.105));
        double total = subtotal + (subtotal * (tipPercent / 100)) + (subtotal * 0.105);
        System.out.println("Total: -------------------------------------- \033[1m$" + total + "\033[0m");
	}
}
