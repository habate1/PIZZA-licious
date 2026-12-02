package com.pluralsight.screens;

import com.pluralsight.PizzaApp;

import java.util.Scanner;

public class OrderScreen {
    public static void show(Scanner myScanner) {
        boolean running = true;
        while (running) {
            System.out.println("o 1) Add Pizza\n" +
                    "2) Add Drink\n" +
                    "3) Add Garlic Knots\n" +
                    "4) Checkout\n" +
                    "0) Cancel Order - delete the order and go back to the home page");
            int orderOption = myScanner.nextInt();
            switch (orderOption) {
                case 1 -> AddPizza.show(myScanner);
                case 2 -> AddDrink.addDrinks(myScanner);
                case 3 -> AddGarlicKnots.addGarlicKnots(myScanner);
                case 4 -> System.out.println("Checkout coming soon");
                case 0 -> {
                    System.out.println("Order Cancelled.");
                    running = false;
                }
                default -> System.out.println("Invalid option, please try again");
            }
        }
    }
}
