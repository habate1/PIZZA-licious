package com.pluralsight.screens;

import com.pluralsight.models.Order;

import java.util.Scanner;

public class OrderScreen {
    public static void show(Scanner myScanner, Order order) {
        boolean running = true;
        while (running) {
            System.out.println("1) Add Pizza\n" +
                    "2) Add Drink\n" +
                    "3) Add Garlic Knots\n" +
                    "4) Checkout\n" +
                    "0) Cancel Order - delete the order and go back to the home page");
            int orderOption = myScanner.nextInt();
            switch (orderOption) {
                case 1 -> AddPizza.show(myScanner);
                case 2 -> AddDrink.addDrinks(myScanner);
                case 3 -> AddGarlicKnots.addGarlicKnots(myScanner);
                case 4 -> Checkout.show(myScanner, order);
                case 0 -> {
                    System.out.println("Order Cancelled.");
                    running = false;
                }
                default -> System.out.println("Invalid option, please try again");
            }
        }
    }
}
