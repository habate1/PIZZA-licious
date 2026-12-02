package com.pluralsight.screens;

import java.util.Scanner;

public class AddDrink {
    public static void addDrinks(Scanner myScanner) {
        System.out.println("What Size Small Medium Large\n" +
                " 2.00 2.50 3.00");
        String sizeOption = myScanner.nextLine();
        System.out.println("DRINKS" +
                "1 - Water" +
                "2 - Coke" +
                "3 - Dr. Pepper" +
                "4 - Lemonade");
        int drinkOption = myScanner.nextInt();

    }
}
