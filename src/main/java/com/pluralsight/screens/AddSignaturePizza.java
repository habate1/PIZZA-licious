package com.pluralsight.screens;

import com.pluralsight.models.Order;
import com.pluralsight.models.Pizza;
import com.pluralsight.signature.Margherita;
import com.pluralsight.signature.Supreme;
import com.pluralsight.signature.Veggie;
import com.pluralsight.toppings.Topping;

import java.util.Scanner;

// Signature pizza screen: pick a template, customize it, add it to the order.
public class AddSignaturePizza {

    public static void show(Scanner myScanner, Order order) {
        System.out.println("===Signature Pizzas===\n" +
                "1 - Margherita (Medium)\n" +
                "2 - Veggie (Personal)\n" +
                "3 - The Works (Large, everything)\n" +
                "0 - Back");
        int choice = myScanner.nextInt();

        Pizza pizza;
        switch (choice) {
            case 1 -> pizza = new Margherita();
            case 2 -> pizza = new Veggie();
            case 3 -> pizza = new Supreme();
            default -> {
                return;   // 0 or invalid: go back
            }
        }

        // Let the customer customize until they're done
        boolean customizing = true;
        while (customizing) {
            System.out.println("\n" + pizza.getDescription());
            System.out.println("\n1 - Remove a topping\n" +
                    "2 - Add toppings\n" +
                    "0 - Done");
            int option = myScanner.nextInt();

            switch (option) {
                case 1 -> removeTopping(myScanner, pizza);
                case 2 -> AddPizza.askToppings(myScanner, pizza);
                case 0 -> customizing = false;
                default -> System.out.println("Invalid option.");
            }
        }

        order.add(pizza);
        System.out.println("Pizza added.");
    }

    // Shows the toppings as a numbered list and removes the one picked
    private static void removeTopping(Scanner myScanner, Pizza pizza) {
        if (pizza.getToppings().isEmpty()) {
            System.out.println("No toppings to remove.");
            return;
        }
        for (int i = 0; i < pizza.getToppings().size(); i++) {
            System.out.println((i + 1) + " - " + pizza.getToppings().get(i).getName());
        }
        System.out.println("0 - Cancel");

        int pick = myScanner.nextInt();
        if (pick >= 1 && pick <= pizza.getToppings().size()) {
            Topping removed = pizza.getToppings().get(pick - 1);
            pizza.removeTopping(removed);
            System.out.println(removed.getName() + " removed.");
        }
    }
}
