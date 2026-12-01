package com.pluralsight.pizza;

import java.util.Scanner;

public class AddPizza {
    public static void show(String[] args) {
        Scanner myScanner = new Scanner(System.in);
        System.out.println("===Welcome to Pizza-licious===");
        System.out.println("===MENU===");
        System.out.println("Personal 8\",\n" +
                "Medium 12\", \n" +
                "Large 16" +
                "");
        int pizzaSize = myScanner.nextInt();
        System.out.println("CRUST\n" +
                "1 - thin\n" +
                "2 - regular\n" +
                "3 - thick\n" +
                "4 - cauliflorwer\n" +
                "5 - stuffed\n" +
                "");
        int crustOption = myScanner.nextInt();
        System.out.println("TOPPINGS\n" +
                "Meats\n" +
                "1 - pepperoni\n" +
                "2 - sausage\n" +
                "3 - ham\n" +
                "4 - bacon\n" +
                "5 - chicken\n" +
                "6 - meatball\n" +
                "7 - Extra Meat\n" +
                "8 - No Meat/Skip");
        int meatOption = myScanner.nextInt();
        System.out.println("TOPPINGS" +
                "Cheese\n" +
                "1 - mozzarella\n" +
                "2 - parmesan\n" +
                "3 - ricotta\n" +
                "4 - goat cheese\n" +
                "5 - feta\n" +
                "6 - Extra Cheese");
        int cheeseOptions = myScanner.nextInt();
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
        System.out.println("Sauces\n" +
                "1 - marinara\n" +
                "2 - alfredo\n" +
                "3 - pesto\n" +
                "4 - bbq\n" +
                "5 - buffalo\n" +
                "6 - olive oil");
        int sauceOption = myScanner.nextInt();
        System.out.println("Sides\n" +
                "1 - red pepper" +
                "2 - parmesan");
        int sideOption = myScanner.nextInt();
        System.out.println("Other Products\n" +
                "1 - Drinks\n" +
                "2 - Garlic Knots");
        int otherOption = myScanner.nextInt();
    }

    public static void addDrinks() {
        Scanner myScanner = new Scanner(System.in);
        System.out.println("What Size Small Medium Large\n" +
                " 2.00 2.50 3.00");
        String sizeOption = myScanner.nextLine();
        System.out.println("DRINKS" +
                "1 - Water" +
                "2 - Coke" +
                "3 - Dr. Pepper" +
                "4 - Lemonade");
        int drinkOption = myScanner.nextInt();

    }

    public static void addGarlicKnots() {
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Would you like to add Garlic Knots? Y or N");
        String addOption = myScanner.nextLine();
    }
}
