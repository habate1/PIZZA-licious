package com.pluralsight.screens;

import com.pluralsight.models.Order;
import com.pluralsight.receipts.ReceiptWriter;
import java.util.Scanner;

public class Checkout {
    public static boolean show(Scanner myScanner, Order order) {

        if (order.isEmpty()) {
            System.out.println("No order.");
            return false;
        }

        System.out.println("===CHECK OUT===");
        System.out.println(order.getSummary());
        //System.out.printf("Total: $%.2f%n", order.getTotal());
        ReceiptWriter.save(order);
        System.out.println("Order confirmed! Receipt saved.");

        return true;
    }
}
