package com.pluralsight.screens;

import com.pluralsight.models.Drink;
import com.pluralsight.models.Order;
import com.pluralsight.models.Size;

import java.util.Scanner;

public class AddDrink {
    public static void show(Scanner myScanner, Order order) {
        // ask customer what size drink they want with pricing
        System.out.println("What Size\n" +
                "1 - Small 2.00\n" +
                "2 - Medium 2.50\n" +
                "3 - Large 3.00\n");
        myScanner.nextLine();
        int sizeOption = myScanner.nextInt();
        Size size;
        switch (sizeOption) {
            case 1 -> size = Size.PERSONAL;
            case 2 -> size = Size.MEDIUM;
            case 3 -> size = Size.LARGE;
            default -> {
                System.out.println("Invalid size.");
                return;
            }
        }
        // ask flavor
        System.out.println("DRINKS\n" +
                "1 - Water\n" +
                "2 - Coke\n" +
                "3 - Diet Coke\n" +
                "4 - Dr. Pepper\n");
        int drinkOption = myScanner.nextInt();
        String flavor;
        switch (drinkOption) {
            case 1 -> flavor = "water";
            case 2 -> flavor = "coke";
            case 3 -> flavor = "diet coke";
            case 4 -> flavor = "dr. pepper";
            default -> {
                System.out.println("Invalid size.");
                return;
            }
        }
        //Order order = new Order();
        order.add(new Drink(size, flavor));
        System.out.println(flavor + " added.");

    }

}
