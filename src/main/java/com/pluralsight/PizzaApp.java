package com.pluralsight;

import com.pluralsight.screens.OrderScreen;

import java.util.Scanner;

public class PizzaApp {
    public static void main(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            System.out.println("Would you like to create a new order?\n" +
                    "1 - New Order\n" +
                    "0 - Exit");
            int newOrder = myScanner.nextInt();
            if (newOrder == 0) {
                running = false;
            }
            else if (newOrder == 1) {
                OrderScreen.show(myScanner);
            }
            else {
                System.out.println("Invalid option");
            }
            System.out.println("Thanks for visiting PIZZA-licious!");

        }
    }

}
