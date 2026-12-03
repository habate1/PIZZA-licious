package com.pluralsight.models;

public class Drink implements MenuItem{
    private Size size;
    private String flavor;

    // constructor saves the size and flavor the customer picked
    public Drink(Size size, String flavor) {
        this.size = size;
        this.flavor = flavor;
    }

    // getters for private variables
    public Size getSize() {
        return size;
    }

    public String getFlavor() {
        return flavor;
    }

    // Price is calculated from the size, not stored.
    // The enum reuses PERSONAL/MEDIUM/LARGE to mean Small/Medium/Large for drinks.
    @Override
    public double getPrice() {
        return switch (size) {
            case PERSONAL -> 2.00;
            case MEDIUM -> 2.50;
            case LARGE -> 3.00;
            default -> 0.0;
        };
        }

    // Text shown on the order summary and receipt
    @Override
    public String getDescription() {
        String sizeName = switch (size) {
            case PERSONAL -> "Small";
            case MEDIUM -> "Medium";
            default -> "Large";
        };
        return sizeName + " " + flavor;
    }
}
