package com.pluralsight;

import com.pluralsight.order.OrderScreen;

import java.util.Scanner;

public class PizzaApp {
    public static void main(String[] args) {
        Scanner myscanner = new Scanner(System.in);
        boolean order = true;
        while (order) {
            System.out.println("Would you like to create a new order?" +
                    "1 - New Order" +
                    "0 - Exit" +
                    "");
            int newOrder = myscanner.nextInt();
            if (newOrder == 0) {
                order = false;
            }
            else if (newOrder == 1) {
                OrderScreen.show(args);
            }
            else {
                System.out.println("Invalid option");
            }

        }
    }

}
