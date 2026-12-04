package com.pluralsight.models;

public class Crust implements MenuItem{

    private String type; // thin, regular, thick, or cauliflower
    private boolean stuffed;

    // constructor saves the crust type and stuffed choice from AddPizza screen
    public Crust(String type, boolean stuffed) {
        this.type = type;
        this.stuffed = stuffed;
    }

    public boolean isStuffed() {
        return stuffed;
    }

    // getters
    public String getType() {
        return type;
    }
    @Override
    public double getPrice() {
        return 0;
    }

    @Override
    public String getDescription() {
        if (stuffed) {
            return type + " stuffed crust";
        }
        return type + " crust";
    }
}
