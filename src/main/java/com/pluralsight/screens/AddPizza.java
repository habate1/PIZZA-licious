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
        System.out.println("Would you like stuffed crust?\n" +
                "1 - Yes\n" +
                "2 - No");
        int stuffedOption = myScanner.nextInt();
        boolean stuffed = (stuffedOption == 1);

        Crust crustType = new Crust(crust, stuffed);
        Pizza pizza = new Pizza(size, crustType);

        System.out.println("TOPPINGS\n" +
                "Meats\n" +
                "1 - pepperoni\n" +
                "2 - sausage\n" +
                "3 - ham\n" +
                "4 - bacon\n" +
                "5 - chicken\n" +
                "6 - meatball\n" +
                "7 - No Meat/Skip");
        int meatOption = myScanner.nextInt();
        String meat = "";
        switch (meatOption) {
            case 1 -> meat = "pepperoni";
            case 2 -> meat = "sausage";
            case 3 -> meat = "ham";
            case 4 -> meat = "bacon";
            case 5 -> meat = "chicken";
            case 6 -> meat = "meatball";
            case 7 -> { }   // skip
            default -> System.out.println("Invalid meat, skipping.");
        }
        pizza.addTopping(new Meat(meat, false));
        System.out.println("TOPPINGS" +
                "Cheese\n" +
                "1 - mozzarella\n" +
                "2 - parmesan\n" +
                "3 - ricotta\n" +
                "4 - goat cheese\n" +
                "5 - feta\n");
        int cheeseOptions = myScanner.nextInt();
        String cheese = "";
        switch (cheeseOptions) {
            case 1 -> cheese = "mozzarella";
            case 2 -> cheese = "parmesan";
            case 3 -> cheese = "ricotta";
            case 4 -> cheese = "goat cheese";
            case 5 -> cheese = "feta";
            case 0 -> { }
            default -> {
                System.out.println("Invalid size.");
                return;
            }
        }
        pizza.addTopping(new Cheese(cheese, false));

        System.out.println("TOPPINGS" +
                "Regular Toppings\n" +
                "1 - onions\n" +
                "2 - mushrooms\n" +
                "3 - bell peppers\n" +
                "4 - olives\n" +
                "5 - tomatoes\n" +
                "6 - spinach\n" +
                "7 - basil\n" +
                "8 - pineapple\n" +
                "9 - anchovies");
        int toppingOption = myScanner.nextInt();
        String topping = "";
        switch (toppingOption) {
            case 1 -> topping = "onion";
            case 2 -> topping = "mushroom";
            case 3 -> topping = "bell peppers";
            case 4 -> topping = "olives";
            case 5 -> topping = "tomatoes";
            case 6 -> topping = "spinach";
            case 7 -> topping = "basil";
            case 8 -> topping = "pineapple";
            case 9 -> topping = "anchovies";
            case 0 -> { }
            default -> {
                System.out.println("Invalid size.");
                return;
            }
        }
        pizza.addTopping(new RegularTopping(topping, false));


        System.out.println("Sauces\n" +
                "1 - marinara\n" +
                "2 - alfredo\n" +
                "3 - pesto\n" +
                "4 - bbq\n" +
                "5 - buffalo\n" +
                "6 - olive oil");
        int sauceOption = myScanner.nextInt();
        String sauce = "";
        switch (sauceOption) {
            case 1 -> sauce = "marinara";
            case 2 -> sauce = "alfredo";
            case 3 -> sauce = "pesto";
            case 4 -> sauce = "bbq";
            case 5 -> sauce = "buffalo";
            case 6 -> sauce = "olive oil";
            case 0 -> { }
            default -> System.out.println("Invalid sauce, skipping.");
        }
        if (sauce != null) {
            pizza.addTopping(new Sauce(sauce, false));
        }
        System.out.println("Sides\n" +
                "1 - red pepper\n" +
                "2 - parmesan\n" +
                "3 - Skip\n");
        int sideOption = myScanner.nextInt();
        String side = null;
        switch (sideOption) {
            case 1 -> side = "red pepper";
            case 2 -> side = "parmesan";
            case 3 -> { }
            default -> {
                System.out.println("Invalid size.");
                return;
            }
        }
        pizza.addTopping(new Side(side, false));
        order.add(pizza);
        System.out.println("pizza added");
    }
}
