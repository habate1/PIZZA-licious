package com.pluralsight.models;

public class Drink implements MenuItem{
    /*
    Fields: Size size, String flavor
    Constructor: Drink(Size size, String flavor)
    getPrice(): a switch on size, returning 2.00, 2.50, or 3.00
    getDescription(): something like "Medium Coke"

     */
    Size size;
    String flavor;

    @Override
    public double getPrice() {
        return 0;
    }

    @Override
    public String getDescription() {

        return null;
    }
}
