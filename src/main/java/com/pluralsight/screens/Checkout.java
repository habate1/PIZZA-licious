package com.pluralsight.screens;

import com.pluralsight.models.Order;
import com.pluralsight.receipts.ReceiptWriter;
import com.pluralsight.toppings.*;

import java.util.Scanner;

public class Checkout {
    public static void show(Scanner myScanner, Order order) {

        if (order.isEmpty()) {
            System.out.println("Your order is empty. Try our Veggie Signature Pizza or create your own custom pizza!");
            return;
        }

        System.out.println("===CHECK OUT===");
        System.out.println(order.getSummary());
        //System.out.printf("Total: $%.2f%n", order.getTotal());
        while (true) {
            System.out.println("\n1 - Confirm\n" +
                    "0 - Cancel");
            int choice = myScanner.nextInt();

            if (choice == 1) {
                ReceiptWriter.save(order); // write to receipt
                System.out.println("Order confirmed! Receipt saved."); //
                return;
            } else if (choice == 0) {
                System.out.println("Order canceled."); // nothing is saved
                return;
            } else {
                System.out.println("Invalid option, please try again.");
            }
        }
    }
}
