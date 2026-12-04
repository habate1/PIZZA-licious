package com.pluralsight.screens;

import com.pluralsight.models.*;
import com.pluralsight.toppings.*;

import java.util.Scanner;

public class AddPizza {
    public static void show(Scanner myScanner, Order order) {
        System.out.println("===Welcome to Pizza-licious===");
        System.out.println("===MENU===");
        // ask customer for size
        System.out.println("1 - Personal 8   8.50\",\n" +
                "2 - Medium 12   12.00\", \n" +
                "3 - Large 16   16.50");
        int pizzaSize = myScanner.nextInt();

        Size size;
        switch (pizzaSize) {
            case 1 -> size = Size.PERSONAL;
            case 2 -> size = Size.MEDIUM;
            case 3 -> size = Size.LARGE;
            default -> {
                System.out.println("Invalid size.");
                return;
            }
        }

        // ask customer for crust type
        System.out.println("CRUST\n" +
                "1 - thin\n" +
                "2 - regular\n" +
                "3 - thick\n" +
                "4 - cauliflower\n");
        int crustOption = myScanner.nextInt();
        String crust;
        switch (crustOption) {
            case 1 -> crust = "thin";
            case 2 -> crust = "reg";
            case 3 -> crust = "thick";
            case 4 -> crust = "cauliflower";
            default -> {
                System.out.println("Invalid size.");
                return;
            }
        }
        // ask user if they want stuffed crust
        System.out.println("Would you like stuffed crust?\n" +
                "1 - Yes\n" +
                "2 - No");
        int stuffedOption = myScanner.nextInt();
        boolean stuffed = (stuffedOption == 1);

        Crust crustType = new Crust(crust, stuffed);
        Pizza pizza = new Pizza(size, crustType);

        // add toppings

        addToppings(myScanner, pizza, "Select a meat:",
                new String[]{"pepperoni", "sausage", "ham", "bacon", "chicken", "meatball"}, "meat");

        addToppings(myScanner, pizza, "Select a cheese:",
                new String[]{"mozzarella", "parmesan", "ricotta", "goat cheese", "feta"}, "cheese");

        addToppings(myScanner, pizza, "Select a regular topping:",
                new String[]{"onions", "mushrooms", "bell peppers", "olives", "tomatoes",
                        "spinach", "basil", "pineapple", "anchovies"}, "regular");

        addToppings(myScanner, pizza, "Select a sauce:",
                new String[]{"marinara", "alfredo", "pesto", "bbq", "buffalo", "olive oil"}, "sauce");

        addToppings(myScanner, pizza, "Select a side:",
                new String[]{"red pepper", "parmesan"}, "side");

        order.add(pizza);
        System.out.println("Pizza added.");

        order.add(pizza);
        System.out.println("pizza added");
    }
    // The loop. Keeps asking for toppings in one category until the customer picks 0.
    private static void addToppings(Scanner myScanner, Pizza pizza,
                                    String title, String[] options, String type) {
        while (true) {
            // Print the menu from the array (1, 2, 3...)
            System.out.println(title);
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + " - " + options[i]);
            }
            System.out.println("0 - Done / Skip");

            int choice = myScanner.nextInt();

            if (choice == 0) {
                return;   // leaves the loop, moves on to the next category
            }
            if (choice < 1 || choice > options.length) {
                System.out.println("Invalid option, try again.");
                continue; // asks again
            }

            String name = options[choice - 1];

            // Only meat and cheese can be extra (they cost more)
            boolean extra = false;
            if (type.equals("meat") || type.equals("cheese")) {
                System.out.println("Extra " + name + "? 1 - Yes, 2 - No");
                extra = (myScanner.nextInt() == 1);
            }

            // Build the right kind of topping and add it
            switch (type) {
                case "meat" -> pizza.addTopping(new Meat(name, extra));
                case "cheese" -> pizza.addTopping(new Cheese(name, extra));
                case "regular" -> pizza.addTopping(new RegularTopping(name, extra));
                case "sauce" -> pizza.addTopping(new Sauce(name, extra));
                case "side" -> pizza.addTopping(new Side(name, extra));
            }
            System.out.println(name + " added.");
        }
    }
}
