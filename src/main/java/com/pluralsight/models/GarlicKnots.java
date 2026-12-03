package com.pluralsight.models;

public class GarlicKnots implements MenuItem {

    //getDescription() returns something like "Garlic Knots"

    private int quantity;
    double price;

    public GarlicKnots(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return 1.50 * quantity;
    }

    @Override
    public String getDescription() {

        return null;
    }
}
