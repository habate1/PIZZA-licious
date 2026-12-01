package com.pluralsight.order;

import com.pluralsight.pizza.AddPizza;

import java.util.Scanner;

public class OrderScreen {
    public static void show(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        System.out.println("o 1) Add Pizza\n" +
                "o 2) Add Drink\n" +
                "o 3) Add Garlic Knots\n" +
                "o 4) Checkout\n" +
                "o 0) Cancel Order - delete the order and go back to the home page");
        int orderOption = myScanner.nextInt();
        switch (orderOption) {
            case 1 -> AddPizza.show(args);
            default -> System.out.println("Invalid option, please try again");
        }
    }


}
