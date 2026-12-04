package com.pluralsight.models;

public class GarlicKnots implements MenuItem {
    private int quantity;
    double price;

    // constructor saves the quantity from the AddGarlicKnots screen
    public GarlicKnots(int quantity) {
        this.quantity = quantity;
    }
    public GarlicKnots() {
        this(1);
    }

    // price = 1.50 per order of knots * the quantity
    @Override
    public double getPrice() {
        return 1.50 * quantity;
    }

    // text for the order summary and receipt
    @Override
    public String getDescription() {
        if (quantity == 1) {
            return "Garlic Knots";
        }
        return "Garlic Knots x" + quantity;
    }
}
