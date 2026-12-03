package com.pluralsight.screens;

import java.util.Scanner;

public class AddDrink {
    public static void addDrinks(Scanner myScanner) {
        System.out.println("What Size Small Medium Large\n" +
                " 2.00 2.50 3.00");
        myScanner.nextLine();
        String sizeOption = myScanner.nextLine();
        System.out.println("DRINKS\n" +
                "1 - Water\n" +
                "2 - Coke\n" +
                "3 - Dr. Pepper\n" +
                "4 - Lemonade\n");
        int drinkOption = myScanner.nextInt();

    }
}
