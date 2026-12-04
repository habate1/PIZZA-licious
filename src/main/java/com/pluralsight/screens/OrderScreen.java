package com.pluralsight.screens;

import com.pluralsight.models.Order;

import java.util.Scanner;

public  class OrderScreen {
    public static void show(Scanner myScanner, Order order) {
        boolean running = true;
        while (running) {
            System.out.println("1) Add Pizza\n" +
                    "2) Add Drink\n" +
                    "3) Add Garlic Knots\n" +
                    "4) Checkout\n" +
                    "5) Add Signature Pizza\n" +
                    "0) Cancel Order - delete the order and go back to the home page");
            int orderOption = myScanner.nextInt();
            switch (orderOption) {
                case 1 -> AddPizza.show(myScanner, order);
                case 2 -> AddDrink.show(myScanner, order);
                case 3 -> AddGarlicKnots.show(myScanner, order);
                case 4 -> {
                    Checkout.show(myScanner, order);
                    return;
                }
                case 5 -> AddSignaturePizza.show(myScanner, order);
                case 0 -> {
                    System.out.println("Order Cancelled.");
                    running = false;
                }
                default -> System.out.println("Invalid option, please try again");
            }
        }
    }
}
