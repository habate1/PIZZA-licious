package com.pluralsight.screens;

import com.pluralsight.models.GarlicKnots;
import com.pluralsight.models.Order;

import java.util.Scanner;

public class AddGarlicKnots {
    public static void show(Scanner myScanner, Order order) {
        System.out.println("Would you like to add Garlic Knots? Y or N");
        myScanner.nextLine();
        String addOption = myScanner.nextLine();

        if (addOption.equalsIgnoreCase("Y")) {
            order.add(new GarlicKnots());   // empty constructor = one order
            System.out.println("Garlic Knots added.");
        } else {
            System.out.println("No garlic knots added.");
        }

    }
}
