package com.pluralsight;

import java.util.Arrays;
import java.util.Scanner;

public class TryCatch {
    public static void main(String[] args) {

        Scanner scanner = new Scanner (System.in);


        String [] quote = {
        "Discipline beats motivation." ,
        "You don’t have to be great to start, but you have to start to be great." ,
        "Small progress every day adds up to big results." ,
        "Nobody cares—work harder." ,
        "Consistency is what transforms average into excellence." ,
        "Do it even when you don’t feel like it." ,
        "Your future is created by what you do today, not tomorrow." ,
        "Stop waiting for the perfect moment—take the moment and make it perfect." ,
        "If it was easy, everyone would do it." ,
        "You either suffer the pain of discipline or the pain of regret." ,
        };

        boolean userAnswer;

        do {
            try {
                System.out.println("Please enter the number between 1 and 10 to display the quote: ");
                int number = scanner.nextInt();
                System.out.println(quote[number -1]);
            }
            catch (Exception error) {
                System.out.println("Invalid Number. Please try again");
            }
            System.out.println("Would you like to see another saying?");
            scanner.nextLine(); // clear leftover newline
            String input = scanner.nextLine();
            userAnswer = input.equalsIgnoreCase("yes");

        } while (userAnswer);
        // String result = myBoolean ? "yes" : "no";
}
}
